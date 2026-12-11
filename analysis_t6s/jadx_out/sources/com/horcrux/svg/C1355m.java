package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.horcrux.svg.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1355m extends AbstractC1360r {
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FilterProperties$FeCompositeOperator f22435i;

    @Override // com.horcrux.svg.AbstractC1360r
    public final Bitmap b(HashMap map, Bitmap bitmap) {
        Bitmap bitmapC = AbstractC1360r.c(map, bitmap, this.c);
        Bitmap bitmapC2 = AbstractC1360r.c(map, bitmap, this.f22430d);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapC.getWidth(), bitmapC.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(bitmapC, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
        switch (AbstractC1354l.f22429a[this.f22435i.ordinal()]) {
            case 1:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                break;
            case 2:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                break;
            case 3:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                break;
            case 4:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                break;
            case 5:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
                break;
            case 6:
                int width = bitmapCreateBitmap.getWidth() * bitmapCreateBitmap.getHeight();
                int[] iArr = new int[width];
                bitmapCreateBitmap.getPixels(iArr, 0, bitmapCreateBitmap.getWidth(), 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                int width2 = bitmapCreateBitmap.getWidth();
                int width3 = bitmapCreateBitmap.getWidth();
                int height = bitmapCreateBitmap.getHeight();
                int[] iArr2 = new int[width];
                bitmapC2.getPixels(iArr2, 0, width2, 0, 0, width3, height);
                int i3 = 0;
                while (i3 < width) {
                    int i10 = iArr[i3];
                    int i11 = iArr2[i3];
                    int i12 = width;
                    int[] iArr3 = iArr2;
                    float f10 = this.f22431e;
                    float f11 = (i10 >> 16) & 255;
                    float f12 = (i11 >> 16) & 255;
                    float f13 = f10 * f11 * f12;
                    float f14 = this.f22432f;
                    float f15 = (f11 * f14) + f13;
                    float f16 = this.f22433g;
                    float f17 = (f12 * f16) + f15;
                    float f18 = this.f22434h;
                    float f19 = (i10 >> 8) & 255;
                    float f20 = (i11 >> 8) & 255;
                    int i13 = (int) ((f20 * f16) + (f19 * f14) + (f10 * f19 * f20) + f18);
                    float f21 = i10 & 255;
                    float f22 = i11 & 255;
                    float f23 = i10 >>> 24;
                    float f24 = i11 >>> 24;
                    int iMin = Math.min(255, Math.max(0, (int) (f17 + f18)));
                    int iMin2 = Math.min(255, Math.max(0, i13));
                    iArr[i3] = (iMin2 << 8) | (Math.min(255, Math.max(0, (int) (((f16 * f24) + ((f23 * f14) + ((f10 * f23) * f24))) + f18))) << 24) | (iMin << 16) | Math.min(255, Math.max(0, (int) ((f22 * f16) + (f21 * f14) + (f10 * f21 * f22) + f18)));
                    i3++;
                    width = i12;
                    iArr2 = iArr3;
                }
                int width4 = bitmapCreateBitmap.getWidth();
                int width5 = bitmapCreateBitmap.getWidth();
                bitmapCreateBitmap = bitmapCreateBitmap;
                bitmapCreateBitmap.setPixels(iArr, 0, width4, 0, 0, width5, bitmapCreateBitmap.getHeight());
                break;
        }
        if (this.f22435i != FilterProperties$FeCompositeOperator.ARITHMETIC) {
            canvas.drawBitmap(bitmapC2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
        }
        return bitmapCreateBitmap;
    }
}
