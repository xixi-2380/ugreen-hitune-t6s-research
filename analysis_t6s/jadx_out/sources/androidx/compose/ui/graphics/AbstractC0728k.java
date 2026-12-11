package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0728k {
    public static final androidx.compose.ui.graphics.colorspace.c a(Bitmap bitmap) {
        androidx.compose.ui.graphics.colorspace.c cVarD;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (cVarD = A.d(colorSpace)) == null) ? androidx.compose.ui.graphics.colorspace.d.c : cVarD;
    }

    public static final Bitmap b(int i3, int i10, int i11, boolean z10, androidx.compose.ui.graphics.colorspace.c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i3, i10, AbstractC0724g.b(i11), z10, A.c(cVar));
    }
}
