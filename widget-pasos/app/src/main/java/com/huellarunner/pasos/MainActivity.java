// Última actualización: 22/12/2026 10:24 (hora Argentina)
package com.huellarunner.pasos;

import android.Manifest;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

/** Única pantalla: pide el permiso, muestra los pasos y ofrece agregar el widget. */
public class MainActivity extends Activity {
    private static final long CADA_5_SEGUNDOS = 5000;

    private final Handler reloj = new Handler(Looper.getMainLooper());
    private final Runnable leer = this::leer;
    private boolean fallo;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        setContentView(R.layout.principal);
        findViewById(R.id.boton).setOnClickListener(v -> {
            if (Pasos.hayPermiso(this)) {
                getSystemService(AppWidgetManager.class)
                        .requestPinAppWidget(PasosWidget.componente(this), null, null);
            } else {
                requestPermissions(new String[]{Manifest.permission.ACTIVITY_RECOGNITION}, 1);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        leer();
    }

    @Override
    protected void onPause() {
        reloj.removeCallbacks(leer);
        super.onPause();
    }

    @Override
    public void onRequestPermissionsResult(int codigo, String[] permisos, int[] resultados) {
        // Si Android ya no vuelve a preguntar, el permiso solo se da desde Ajustes
        if (resultados.length > 0 && !Pasos.hayPermiso(this)
                && !shouldShowRequestPermissionRationale(Manifest.permission.ACTIVITY_RECOGNITION)) {
            startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.fromParts("package", getPackageName(), null)));
        }
    }

    private void leer() {
        reloj.removeCallbacks(leer);
        mostrar();
        if (!Pasos.hayPermiso(this)) return;
        reloj.postDelayed(leer, CADA_5_SEGUNDOS);
        Pasos.actualizar(getApplicationContext(), ok -> {
            fallo = !ok;
            mostrar();
            PasosWidget.pintar(getApplicationContext());
        });
    }

    private void mostrar() {
        boolean permiso = Pasos.hayPermiso(this);
        int pasos = Pasos.deHoy(this);
        ((TextView) findViewById(R.id.numero)).setText(Pasos.formato(pasos));
        ProgressBar barra = findViewById(R.id.barra);
        barra.setMax(Pasos.META);
        barra.setProgress(Math.min(pasos, Pasos.META));
        ((TextView) findViewById(R.id.detalle)).setText(
                !permiso ? getString(R.string.falta_permiso)
                        : fallo ? getString(R.string.falta_play)
                        : "de " + Pasos.formato(Pasos.META) + " pasos");
        Button boton = findViewById(R.id.boton);
        boton.setText(permiso ? R.string.agregar_widget : R.string.dar_permiso);
        boton.setVisibility(!permiso || getSystemService(AppWidgetManager.class)
                .isRequestPinAppWidgetSupported() ? View.VISIBLE : View.INVISIBLE);
    }
}
