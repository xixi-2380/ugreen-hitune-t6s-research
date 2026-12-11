package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.os.Build;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0724g {
    public static final Bitmap a(F f10) {
        if (f10 instanceof C0723f) {
            return ((C0723f) f10).f11238a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final Bitmap.Config b(int i3) {
        if (i3 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i3 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i3 == 2) {
            return Bitmap.Config.RGB_565;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26 || i3 != 3) {
            return (i10 < 26 || i3 != 4) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.RGBA_F16;
    }

    public static final int c(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26 || config != Bitmap.Config.RGBA_F16) {
            return (i3 < 26 || config != Bitmap.Config.HARDWARE) ? 0 : 4;
        }
        return 3;
    }
}
