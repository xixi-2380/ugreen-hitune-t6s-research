package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends e {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(N1.d.f3511a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19566b;

    public x(int i3) {
        p071f2.f.a(i3 > 0, "roundingRadius must be greater than 0.");
        this.f19566b = i3;
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f19566b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    public final Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.a aVar, Bitmap bitmap, int i3, int i10) {
        Paint paint = A.f19507a;
        int i11 = this.f19566b;
        p071f2.f.a(i11 > 0, "roundingRadius must be greater than 0.");
        Bitmap.Config configD = A.d(bitmap);
        Bitmap bitmapC = A.c(bitmap, aVar);
        Bitmap bitmapF = aVar.f(bitmapC.getWidth(), bitmapC.getHeight(), configD);
        bitmapF.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapC, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapF.getWidth(), bitmapF.getHeight());
        Lock lock = A.f19509d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapF);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f10 = i11;
            canvas.drawRoundRect(rectF, f10, f10, paint2);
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
        return (obj instanceof x) && this.f19566b == ((x) obj).f19566b;
    }

    @Override // N1.d
    public final int hashCode() {
        return p071f2.n.g(-569625254, p071f2.n.g(this.f19566b, 17));
    }
}
