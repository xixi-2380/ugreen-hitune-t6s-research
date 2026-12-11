package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import com.facebook.react.bridge.ReadableArray;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.horcrux.svg.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1353k extends AbstractC1360r {
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FilterProperties$FeColorMatrixType f22427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ReadableArray f22428e;

    @Override // com.horcrux.svg.AbstractC1360r
    public final Bitmap b(HashMap map, Bitmap bitmap) {
        Bitmap bitmapC = AbstractC1360r.c(map, bitmap, this.c);
        ColorMatrix colorMatrix = new ColorMatrix();
        int i3 = AbstractC1352j.f22426a[this.f22427d.ordinal()];
        if (i3 == 1) {
            if (this.f22428e.size() >= 20) {
                float[] fArr = new float[this.f22428e.size()];
                for (int i10 = 0; i10 < this.f22428e.size(); i10++) {
                    fArr[i10] = ((float) this.f22428e.getDouble(i10)) * (i10 % 5 == 4 ? 255 : 1);
                }
                colorMatrix.set(fArr);
                return FilterUtils.getBitmapWithColorMatrix(colorMatrix, bitmapC);
            }
            return bitmapC;
        }
        if (i3 == 2) {
            if (this.f22428e.size() == 1) {
                colorMatrix.setSaturation((float) this.f22428e.getDouble(0));
                return FilterUtils.getBitmapWithColorMatrix(colorMatrix, bitmapC);
            }
            return bitmapC;
        }
        if (i3 == 3) {
            if (this.f22428e.size() == 1) {
                double d10 = (((double) ((float) this.f22428e.getDouble(0))) * 3.141592653589793d) / 180.0d;
                float fCos = (float) Math.cos(d10);
                float fSin = (float) Math.sin(d10);
                float f10 = 0.715f - (fCos * 0.715f);
                float f11 = fSin * 0.715f;
                float f12 = 0.072f - (fCos * 0.072f);
                float f13 = 0.213f - (fCos * 0.213f);
                colorMatrix.set(new float[]{((fCos * 0.787f) + 0.213f) - (fSin * 0.213f), f10 - f11, (fSin * 0.928f) + f12, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (0.143f * fSin) + f13, (0.14f * fSin) + (0.285f * fCos) + 0.715f, f12 - (0.283f * fSin), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f13 - (0.787f * fSin), f10 + f11, (fSin * 0.072f) + (fCos * 0.928f) + 0.072f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO});
            }
            return bitmapC;
        }
        if (i3 == 4) {
            colorMatrix.set(new float[]{CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0.2125f, 0.7154f, 0.0721f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO});
        }
        return FilterUtils.getBitmapWithColorMatrix(colorMatrix, bitmapC);
    }
}
