package p029c3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import p095h3.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends b {
    @Override // p029c3.b
    public final int d(BitmapFactory.Options options, int i3, int i10) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config != null) {
            return b.c(i3, i10, config);
        }
        throw new IllegalStateException("Required value was null.");
    }
}
