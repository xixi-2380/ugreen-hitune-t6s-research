package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.horcrux.svg.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1359q extends AbstractC1360r {
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S f22441e;

    @Override // com.horcrux.svg.AbstractC1360r
    public final Bitmap b(HashMap map, Bitmap bitmap) {
        Bitmap bitmapC = AbstractC1360r.c(map, bitmap, this.c);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        S s10 = this.f22440d;
        float fRelativeOnWidth = s10 != null ? (float) relativeOnWidth(s10) : 0.0f;
        S s11 = this.f22441e;
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fRelativeOnWidth, s11 != null ? (float) relativeOnHeight(s11) : 0.0f);
        getSvgView().getCtm().mapRect(rectF);
        float fWidth = rectF.left;
        if (fWidth >= CropImageView.DEFAULT_ASPECT_RATIO) {
            fWidth = rectF.width();
        }
        float fHeight = rectF.top;
        if (fHeight >= CropImageView.DEFAULT_ASPECT_RATIO) {
            fHeight = rectF.height();
        }
        canvas.drawBitmap(bitmapC, fWidth, fHeight, (Paint) null);
        return bitmapCreateBitmap;
    }
}
