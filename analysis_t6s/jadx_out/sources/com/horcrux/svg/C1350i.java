package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.horcrux.svg.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1350i extends AbstractC1360r {
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FilterProperties$FeBlendMode f22425e;

    @Override // com.horcrux.svg.AbstractC1360r
    public final Bitmap b(HashMap map, Bitmap bitmap) {
        Bitmap bitmapC = AbstractC1360r.c(map, bitmap, this.c);
        Bitmap bitmapC2 = AbstractC1360r.c(map, bitmap, this.f22424d);
        if (this.f22425e == FilterProperties$FeBlendMode.MULTIPLY) {
            return CustomFilter.apply(bitmapC, bitmapC2, new C1041c(24));
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapC.getWidth(), bitmapC.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(bitmapC, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
        int i3 = AbstractC1348h.f22423a[this.f22425e.ordinal()];
        if (i3 == 1 || i3 == 2) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        } else if (i3 == 3) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        } else if (i3 == 4) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
        } else if (i3 == 5) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
        }
        canvas.drawBitmap(bitmapC2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
        return bitmapCreateBitmap;
    }
}
