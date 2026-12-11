package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements N1.j {
    @Override // N1.j
    public final com.bumptech.glide.load.engine.A a(Context context, com.bumptech.glide.load.engine.A a2, int i3, int i10) {
        if (!p071f2.n.j(i3, i10)) {
            throw new IllegalArgumentException(d1.l(i3, i10, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar = com.bumptech.glide.b.a(context).f19254a;
        Bitmap bitmap = (Bitmap) a2.get();
        if (i3 == Integer.MIN_VALUE) {
            i3 = bitmap.getWidth();
        }
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(aVar, bitmap, i3, i10);
        return bitmap.equals(bitmapC) ? a2 : C1042d.b(bitmapC, aVar);
    }

    public abstract Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.a aVar, Bitmap bitmap, int i3, int i10);
}
