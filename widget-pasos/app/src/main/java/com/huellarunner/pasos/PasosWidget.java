// Última actualización: 22/12/2026 10:24 (hora Argentina)
package com.huellarunner.pasos;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.RemoteViews;

import java.time.LocalDate;
import java.time.ZoneId;

/** Widget 2x1. Se refresca cada 30 min, al tocarlo y al cambiar el día. */
public class PasosWidget extends AppWidgetProvider {
    private static final String ACTUALIZAR = "com.huellarunner.pasos.ACTUALIZAR";
    private static final int ALTO_CONTENIDO = 56; // dp
    private static final long DIEZ_MINUTOS = 10 * 60 * 1000;

    @Override
    public void onReceive(Context ctx, Intent intent) {
        super.onReceive(ctx, intent);
        String accion = intent.getAction();
        if (ACTUALIZAR.equals(accion) || Intent.ACTION_TIME_CHANGED.equals(accion)
                || Intent.ACTION_TIMEZONE_CHANGED.equals(accion)) refrescar(ctx);
    }

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        refrescar(ctx);
    }

    @Override
    public void onAppWidgetOptionsChanged(Context ctx, AppWidgetManager manager, int id, Bundle opciones) {
        pintar(ctx);
    }

    @Override
    public void onDisabled(Context ctx) {
        ctx.getSystemService(AlarmManager.class).cancel(pedirActualizar(ctx));
    }

    private void refrescar(Context ctx) {
        if (ids(ctx).length == 0) return;
        programarMedianoche(ctx);
        pintar(ctx); // Ya mismo, con lo último que se sabe
        PendingResult espera = goAsync();
        Pasos.actualizar(ctx, ok -> {
            pintar(ctx);
            if (espera != null) espera.finish();
        });
    }

    static void pintar(Context ctx) {
        AppWidgetManager manager = AppWidgetManager.getInstance(ctx);
        for (int id : ids(ctx)) {
            int alto = manager.getAppWidgetOptions(id).getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT);
            manager.updateAppWidget(id, vista(ctx, alto));
        }
    }

    static RemoteViews vista(Context ctx, int altoDp) {
        RemoteViews v = new RemoteViews(ctx.getPackageName(), R.layout.widget);
        // En celdas altas, el aire va arriba y abajo: el número y la barra quedan juntos
        float densidad = ctx.getResources().getDisplayMetrics().density;
        int vertical = Math.round(Math.max(4, (altoDp - ALTO_CONTENIDO) / 2f) * densidad);
        int horizontal = Math.round(8 * densidad);
        v.setViewPadding(android.R.id.background, horizontal, vertical, horizontal, vertical);
        if (!Pasos.hayPermiso(ctx)) {
            v.setTextViewText(R.id.numero, ctx.getString(R.string.activar));
            v.setViewVisibility(R.id.barra, View.GONE);
            v.setOnClickPendingIntent(android.R.id.background, PendingIntent.getActivity(ctx, 0,
                    new Intent(ctx, MainActivity.class), PendingIntent.FLAG_IMMUTABLE));
            return v;
        }
        int pasos = Pasos.deHoy(ctx);
        String numero = Pasos.formato(pasos);
        SpannableString texto = new SpannableString(numero + " pasos");
        texto.setSpan(new RelativeSizeSpan(0.45f), numero.length(), texto.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        v.setTextViewText(R.id.numero, texto);
        v.setViewVisibility(R.id.barra, View.VISIBLE);
        v.setProgressBar(R.id.barra, Pasos.META, Math.min(pasos, Pasos.META), false);
        v.setOnClickPendingIntent(android.R.id.background, pedirActualizar(ctx));
        return v;
    }

    static ComponentName componente(Context ctx) {
        return new ComponentName(ctx, PasosWidget.class);
    }

    private static int[] ids(Context ctx) {
        return AppWidgetManager.getInstance(ctx).getAppWidgetIds(componente(ctx));
    }

    private static PendingIntent pedirActualizar(Context ctx) {
        return PendingIntent.getBroadcast(ctx, 0, new Intent(ctx, PasosWidget.class).setAction(ACTUALIZAR),
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
    }

    /** Sin despertar el celu: si está dormido, se pone en cero al prender la pantalla. */
    private static void programarMedianoche(Context ctx) {
        long medianoche = LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault())
                .toInstant().toEpochMilli();
        ctx.getSystemService(AlarmManager.class)
                .setWindow(AlarmManager.RTC, medianoche, DIEZ_MINUTOS, pedirActualizar(ctx));
    }
}
