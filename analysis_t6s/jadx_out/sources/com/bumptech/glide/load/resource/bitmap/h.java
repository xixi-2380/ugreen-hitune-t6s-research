package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.yalantis.ucrop.view.CropImageView;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19528b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(N1.d.f3511a);

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f19528b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    public final Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.a aVar, Bitmap bitmap, int i3, int i10) {
        float width;
        float height;
        Paint paint = A.f19507a;
        if (bitmap.getWidth() == i3 && bitmap.getHeight() == i10) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        int width2 = bitmap.getWidth() * i10;
        int height2 = bitmap.getHeight() * i3;
        float width3 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (width2 > height2) {
            width = i10 / bitmap.getHeight();
            width3 = (i3 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i3 / bitmap.getWidth();
            height = (i10 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width3 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapF = aVar.f(i3, i10, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapF.setHasAlpha(bitmap.hasAlpha());
        A.a(bitmap, bitmapF, matrix);
        return bitmapF;
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // N1.d
    public final int hashCode() {
        return -599754482;
    }
}
