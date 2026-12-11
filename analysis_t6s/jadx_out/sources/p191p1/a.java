package p191p1;

import A.n;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import coil.util.k;
import com.ugreen.unisdk.h6magic.custom.ota.e;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import w2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f36954b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36955d;

    public a(Context context) {
        this.f36953a = context;
        Bitmap.Config[] configArr = k.f14464a;
        double d10 = 0.2d;
        try {
            Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
            h.d(systemService);
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d10 = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.f36954b = d10;
        this.c = true;
        this.f36955d = true;
    }

    public final e a() {
        e eVar;
        i zVar;
        int i3;
        int largeMemoryClass;
        j nVar = this.f36955d ? new n(20) : new c(25);
        if (this.c) {
            double d10 = this.f36954b;
            if (d10 > 0.0d) {
                Context context = this.f36953a;
                Bitmap.Config[] configArr = k.f14464a;
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    h.d(systemService);
                    ActivityManager activityManager = (ActivityManager) systemService;
                    largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused) {
                    largeMemoryClass = 256;
                }
                double d11 = 1024;
                i3 = (int) (d10 * ((double) largeMemoryClass) * d11 * d11);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                zVar = new z(i3, nVar);
            } else {
                eVar = new e(nVar, 19);
            }
            return new e(zVar, nVar);
        }
        eVar = new e(nVar, 19);
        zVar = eVar;
        return new e(zVar, nVar);
    }
}
