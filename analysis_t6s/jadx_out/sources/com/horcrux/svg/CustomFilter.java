package com.horcrux.svg;

import android.graphics.Bitmap;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CustomFilter {
    public static Bitmap apply(Bitmap bitmap, Bitmap bitmap2, InterfaceC1340d interfaceC1340d) {
        int[] iArr;
        int[] iArr2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = width * height;
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        int[] iArr5 = new int[i3];
        float[] fArr = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        float[] fArr2 = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        try {
            bitmap.getPixels(iArr3, 0, width, 0, 0, width, height);
            iArr = iArr3;
            iArr2 = iArr4;
            try {
                bitmap2.getPixels(iArr2, 0, width, 0, 0, width, height);
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused) {
            }
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused2) {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        for (int i10 = 0; i10 < height; i10++) {
            for (int i11 = 0; i11 < width; i11++) {
                int i12 = (i10 * width) + i11;
                int i13 = iArr[i12];
                fArr[0] = ((i13 >> 24) & 255) / 255.0f;
                fArr[1] = ((i13 >> 16) & 255) / 255.0f;
                fArr[2] = ((i13 >> 8) & 255) / 255.0f;
                fArr[3] = (i13 & 255) / 255.0f;
                int i14 = iArr2[i12];
                fArr2[0] = ((i14 >> 24) & 255) / 255.0f;
                fArr2[1] = ((i14 >> 16) & 255) / 255.0f;
                fArr2[2] = ((i14 >> 8) & 255) / 255.0f;
                fArr2[3] = (i14 & 255) / 255.0f;
                ((C1041c) interfaceC1340d).getClass();
                float f10 = fArr[0];
                float f11 = 1.0f - f10;
                float f12 = fArr2[0];
                float f13 = 1.0f - f12;
                float f14 = fArr[1] * f10;
                float f15 = fArr2[1];
                float f16 = (f14 * f15 * f12) + (f15 * f12 * f11) + (f13 * f14);
                float f17 = fArr[2] * f10;
                float f18 = fArr2[2];
                float f19 = fArr[3] * f10;
                float f20 = fArr2[3];
                iArr5[i12] = normalizeFromFloats(new float[]{1.0f - (f13 * f11), f16, (f17 * f18 * f12) + (f18 * f12 * f11) + (f13 * f17), (f19 * f20 * f12) + (f20 * f12 * f11) + (f13 * f19)});
            }
        }
        return Bitmap.createBitmap(iArr5, width, height, Bitmap.Config.ARGB_8888);
    }

    public static int normalizeFromFloat(float f10) {
        return Math.min(255, Math.max(0, Math.round(f10 * 255.0f)));
    }

    public static int normalizeFromFloats(float[] fArr) {
        if (fArr.length < 4 || normalizeFromFloat(fArr[0]) <= 0) {
            return 0;
        }
        return normalizeFromFloat(fArr[3] / fArr[0]) | (normalizeFromFloat(fArr[0]) << 24) | (normalizeFromFloat(fArr[1] / fArr[0]) << 16) | (normalizeFromFloat(fArr[2] / fArr[0]) << 8);
    }
}
