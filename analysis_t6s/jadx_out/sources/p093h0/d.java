package p093h0;

import F1.j;
import T4.c;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import androidx.core.graphics.BlendModeCompat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f30718a = 0;

    static {
        new ThreadLocal();
    }

    public static void a(j jVar, BlendModeCompat blendModeCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.k(jVar, blendModeCompat != null ? c.h(blendModeCompat) : null);
        } else if (blendModeCompat == null) {
            jVar.setXfermode(null);
        } else {
            PorterDuff.Mode modeT = com.bumptech.glide.d.T(blendModeCompat);
            jVar.setXfermode(modeT != null ? new PorterDuffXfermode(modeT) : null);
        }
    }
}
