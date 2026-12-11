package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class BitmapDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bitmap f17383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f17384b;

    public BitmapDescriptor(Bitmap bitmap) {
        if (bitmap != null) {
            this.f17383a = a(bitmap, bitmap.getWidth(), bitmap.getHeight());
        }
    }

    private Bitmap a(Bitmap bitmap, int i3, int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
        return bitmapCreateBitmap;
    }

    public Bundle b() {
        MessageDigest messageDigest;
        if (this.f17383a == null) {
            throw new IllegalStateException("BDMapSDKException: the bitmap has been recycled! you can not use it again");
        }
        if (this.f17384b == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("image_width", this.f17383a.getWidth());
            bundle.putInt("image_height", this.f17383a.getHeight());
            byte[] bArrA = a();
            bundle.putByteArray("image_data", bArrA);
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                messageDigest = null;
            }
            if (messageDigest != null) {
                messageDigest.update(bArrA, 0, bArrA.length);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder("");
                for (byte b10 : bArrDigest) {
                    sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
                }
                bundle.putString("image_hashcode", sb2.toString());
            }
            this.f17384b = bundle;
        }
        return this.f17384b;
    }

    public void clearCache() {
        Bundle bundle = this.f17384b;
        if (bundle != null) {
            bundle.clear();
            this.f17384b = null;
        }
    }

    public Bitmap getBitmap() {
        return this.f17383a;
    }

    public void recycle() {
        Bitmap bitmap = this.f17383a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f17383a.recycle();
        this.f17383a = null;
    }

    public byte[] a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f17383a.getHeight() * this.f17383a.getWidth() * 4);
        this.f17383a.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }
}
