package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19530b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(N1.d.f3511a);

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f19530b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    public final Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.a aVar, Bitmap bitmap, int i3, int i10) {
        Paint paint = A.f19507a;
        int iMin = Math.min(i3, i10);
        float f10 = iMin;
        float f11 = f10 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f10 / width, f10 / height);
        float f12 = width * fMax;
        float f13 = fMax * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        Bitmap bitmapC = A.c(bitmap, aVar);
        Bitmap bitmapF = aVar.f(iMin, iMin, A.d(bitmap));
        bitmapF.setHasAlpha(true);
        Lock lock = A.f19509d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapF);
            canvas.drawCircle(f11, f11, f11, A.f19508b);
            canvas.drawBitmap(bitmapC, (Rect) null, rectF, A.c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapC.equals(bitmap)) {
                aVar.e(bitmapC);
            }
            return bitmapF;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // N1.d
    public final int hashCode() {
        return 1101716364;
    }
}
