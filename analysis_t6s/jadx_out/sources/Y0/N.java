package Y0;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class N extends p095h3.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f5960e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f5961f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f5962g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f5963h = true;

    @Override // p095h3.d
    public void U(View view, int i3) {
        if (Build.VERSION.SDK_INT == 28) {
            super.U(view, i3);
        } else if (f5963h) {
            try {
                M.a(view, i3);
            } catch (NoSuchMethodError unused) {
                f5963h = false;
            }
        }
    }

    public void Z(View view, int i3, int i10, int i11, int i12) {
        if (f5962g) {
            try {
                L.a(view, i3, i10, i11, i12);
            } catch (NoSuchMethodError unused) {
                f5962g = false;
            }
        }
    }

    public void a0(View view, Matrix matrix) {
        if (f5960e) {
            try {
                K.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f5960e = false;
            }
        }
    }

    public void b0(View view, Matrix matrix) {
        if (f5961f) {
            try {
                K.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f5961f = false;
            }
        }
    }
}
