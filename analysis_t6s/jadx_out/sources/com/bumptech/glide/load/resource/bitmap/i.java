package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19529b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(N1.d.f3511a);

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f19529b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    public final Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.a aVar, Bitmap bitmap, int i3, int i10) {
        Paint paint = A.f19507a;
        if (bitmap.getWidth() > i3 || bitmap.getHeight() > i10) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return A.b(aVar, bitmap, i3, i10);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // N1.d
    public final int hashCode() {
        return -670243078;
    }
}
