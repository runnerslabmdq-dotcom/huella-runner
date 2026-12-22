// Última actualización: 22/12/2026 10:24 (hora Argentina)
package com.huellarunner.pasos;

import android.Manifest;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.fitness.FitnessLocal;
import com.google.android.gms.fitness.LocalRecordingClient;
import com.google.android.gms.fitness.data.LocalBucket;
import com.google.android.gms.fitness.data.LocalDataPoint;
import com.google.android.gms.fitness.data.LocalDataSet;
import com.google.android.gms.fitness.data.LocalDataType;
import com.google.android.gms.fitness.data.LocalField;
import com.google.android.gms.fitness.request.LocalDataReadRequest;
import com.google.android.gms.fitness.result.LocalDataReadResponse;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * Los pasos de hoy. Los cuenta Google Play Services con el sensor del celu
 * (sin cuenta ni Google Fit) y acá solo se pide el total desde la medianoche.
 */
final class Pasos {
    static final int META = 8000;

    private Pasos() {}

    static boolean hayPermiso(Context ctx) {
        return ctx.checkSelfPermission(Manifest.permission.ACTIVITY_RECOGNITION)
                == PackageManager.PERMISSION_GRANTED;
    }

    /** Último total leído. Si es de otro día, hoy arranca en cero. */
    static int deHoy(Context ctx) {
        SharedPreferences p = prefs(ctx);
        return LocalDate.now().toString().equals(p.getString("dia", "")) ? p.getInt("pasos", 0) : 0;
    }

    static void guardar(Context ctx, LocalDate dia, int pasos) {
        prefs(ctx).edit().putString("dia", dia.toString()).putInt("pasos", pasos).apply();
    }

    static String formato(int n) {
        return NumberFormat.getIntegerInstance(new Locale("es", "AR")).format(n);
    }

    /** Lee el total de hoy y lo guarda. Avisa siempre al terminar: true si pudo. */
    static void actualizar(Context ctx, Consumer<Boolean> fin) {
        int play = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(
                ctx, LocalRecordingClient.LOCAL_RECORDING_CLIENT_MIN_VERSION_CODE);
        if (!hayPermiso(ctx) || play != ConnectionResult.SUCCESS) {
            fin.accept(false);
            return;
        }
        LocalDate dia = LocalDate.now();
        long desde = dia.atStartOfDay(ZoneId.systemDefault()).toEpochSecond();
        long hasta = Math.max(desde + 1, System.currentTimeMillis() / 1000);
        LocalDataReadRequest pedido = new LocalDataReadRequest.Builder()
                .aggregate(LocalDataType.TYPE_STEP_COUNT_DELTA)
                .bucketByTime(1, TimeUnit.DAYS)
                .setTimeRange(desde, hasta, TimeUnit.SECONDS)
                .build();

        LocalRecordingClient cliente = FitnessLocal.getLocalRecordingClient(ctx);
        // Suscribirse de nuevo no duplica nada: asegura que el conteo siga activo.
        cliente.subscribe(LocalDataType.TYPE_STEP_COUNT_DELTA)
                .onSuccessTask(nada -> cliente.readData(pedido))
                .addOnCompleteListener(tarea -> {
                    if (tarea.isSuccessful()) guardar(ctx, dia, sumar(tarea.getResult()));
                    fin.accept(tarea.isSuccessful());
                });
    }

    private static int sumar(LocalDataReadResponse respuesta) {
        int total = 0;
        for (LocalBucket bloque : respuesta.getBuckets())
            for (LocalDataSet datos : bloque.getDataSets())
                for (LocalDataPoint punto : datos.getDataPoints())
                    total += punto.getValue(LocalField.FIELD_STEPS).asInt();
        return total;
    }

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences("pasos", Context.MODE_PRIVATE);
    }
}
