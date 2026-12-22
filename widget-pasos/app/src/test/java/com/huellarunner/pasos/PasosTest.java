// Última actualización: 22/12/2026 10:24 (hora Argentina)
package com.huellarunner.pasos;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.Manifest;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.Shadows;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;

/** Prueba el reinicio diario y deja capturas del widget en build/capturas. */
@RunWith(RobolectricTestRunner.class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = 34, qualifiers = "w400dp-h800dp-xxhdpi")
public class PasosTest {
    private final Application ctx = RuntimeEnvironment.getApplication();

    @Before
    public void permiso() {
        Shadows.shadowOf(ctx).grantPermissions(Manifest.permission.ACTIVITY_RECOGNITION);
    }

    @Test
    public void cadaDiaArrancaEnCero() {
        Pasos.guardar(ctx, LocalDate.now(), 4321);
        assertEquals(4321, Pasos.deHoy(ctx));
        Pasos.guardar(ctx, LocalDate.now().minusDays(1), 9000);
        assertEquals(0, Pasos.deHoy(ctx));
        assertTrue(texto(widget(160, 60)).startsWith("0 "));
    }

    @Test
    public void elNumeroEntraEnCualquierTamano() throws Exception {
        int[][] medidas = {{110, 40}, {160, 60}, {180, 100}};
        for (int pasos : new int[]{0, 4321, 12345}) {
            Pasos.guardar(ctx, LocalDate.now(), pasos);
            for (int[] m : medidas) {
                View v = widget(m[0], m[1]);
                TextView numero = v.findViewById(R.id.numero);
                assertEquals(Pasos.formato(pasos) + " pasos", texto(v));
                assertEquals(1, numero.getLineCount());
                assertTrue(numero.getLayout().getLineWidth(0) <= numero.getWidth());
                assertTrue(numero.getLayout().getHeight() <= numero.getHeight());
                capturar(v, "widget-" + pasos + "-" + m[0] + "x" + m[1]);
            }
        }
    }

    @Test
    public void sinPermisoInvitaAActivar() throws Exception {
        Shadows.shadowOf(ctx).denyPermissions(Manifest.permission.ACTIVITY_RECOGNITION);
        View v = widget(160, 60);
        assertEquals("Activar pasos", texto(v));
        capturar(v, "widget-sin-permiso");
        capturar(Robolectric.setupActivity(MainActivity.class).getWindow().getDecorView(), "app-sin-permiso");
    }

    private View widget(int anchoDp, int altoDp) {
        float d = ctx.getResources().getDisplayMetrics().density;
        Activity a = Robolectric.setupActivity(Activity.class);
        FrameLayout marco = new FrameLayout(a);
        a.setContentView(marco);
        View v = PasosWidget.vista(ctx, altoDp).apply(a, marco);
        for (int i = 0; i < 2; i++) { // El tamaño automático del texto se asienta en la segunda pasada
            v.measure(View.MeasureSpec.makeMeasureSpec((int) (anchoDp * d), View.MeasureSpec.EXACTLY),
                    View.MeasureSpec.makeMeasureSpec((int) (altoDp * d), View.MeasureSpec.EXACTLY));
            v.layout(0, 0, v.getMeasuredWidth(), v.getMeasuredHeight());
        }
        return v;
    }

    private static String texto(View v) {
        return ((TextView) v.findViewById(R.id.numero)).getText().toString();
    }

    private static void capturar(View v, String nombre) throws Exception {
        Bitmap b = Bitmap.createBitmap(v.getWidth(), v.getHeight(), Bitmap.Config.ARGB_8888);
        v.draw(new Canvas(b));
        File f = new File("build/capturas/" + nombre + ".png");
        f.getParentFile().mkdirs();
        try (FileOutputStream s = new FileOutputStream(f)) {
            b.compress(Bitmap.CompressFormat.PNG, 100, s);
        }
    }
}
