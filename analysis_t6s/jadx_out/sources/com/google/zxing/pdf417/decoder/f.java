package com.google.zxing.pdf417.decoder;

import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[][] f22223a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2787, 8);

    static {
        int i3;
        for (int i10 = 0; i10 < 2787; i10++) {
            int i11 = p302z5.a.f39587b[i10];
            int i12 = i11 & 1;
            int i13 = 0;
            while (i13 < 8) {
                float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                while (true) {
                    i3 = i11 & 1;
                    if (i3 == i12) {
                        f10 += 1.0f;
                        i11 >>= 1;
                    }
                }
                f22223a[i10][7 - i13] = f10 / 17.0f;
                i13++;
                i12 = i3;
            }
        }
    }
}
