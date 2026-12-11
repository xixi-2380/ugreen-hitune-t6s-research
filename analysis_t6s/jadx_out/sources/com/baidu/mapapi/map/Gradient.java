package com.baidu.mapapi.map;

import android.graphics.Color;
import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Gradient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float[] f17422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17423b;
    private final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f17424d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17426b;
        private final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f17427d;

        private a(int i3, int i10, float f10) {
            this.f17426b = i3;
            this.c = i10;
            this.f17427d = f10;
        }
    }

    public Gradient(int[] iArr, float[] fArr) {
        this(iArr, fArr, 1000);
    }

    private HashMap<Integer, a> b() {
        HashMap<Integer, a> map = new HashMap<>();
        if (this.f17424d[0] != CropImageView.DEFAULT_ASPECT_RATIO) {
            map.put(0, new a(Color.argb(0, Color.red(this.c[0]), Color.green(this.c[0]), Color.blue(this.c[0])), this.c[0], this.f17423b * this.f17424d[0]));
        }
        for (int i3 = 1; i3 < this.c.length; i3++) {
            int i10 = i3 - 1;
            Integer numValueOf = Integer.valueOf((int) (this.f17423b * this.f17424d[i10]));
            int[] iArr = this.c;
            int i11 = iArr[i10];
            int i12 = iArr[i3];
            float f10 = this.f17423b;
            float[] fArr = this.f17424d;
            map.put(numValueOf, new a(i11, i12, (fArr[i3] - fArr[i10]) * f10));
        }
        float[] fArr2 = this.f17424d;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer numValueOf2 = Integer.valueOf((int) (this.f17423b * fArr2[length]));
            int i13 = this.c[length];
            map.put(numValueOf2, new a(i13, i13, (1.0f - this.f17424d[length]) * this.f17423b));
        }
        return map;
    }

    public int[] a(double d10) {
        HashMap<Integer, a> mapB = b();
        int[] iArr = new int[this.f17423b];
        a aVar = mapB.get(0);
        int i3 = 0;
        for (int i10 = 0; i10 < this.f17423b; i10++) {
            if (mapB.containsKey(Integer.valueOf(i10))) {
                aVar = mapB.get(Integer.valueOf(i10));
                i3 = i10;
            }
            iArr[i10] = a(aVar.f17426b, aVar.c, (i10 - i3) / aVar.f17427d);
        }
        if (d10 != 1.0d) {
            for (int i11 = 0; i11 < this.f17423b; i11++) {
                int i12 = iArr[i11];
                iArr[i11] = Color.argb((int) (((double) Color.alpha(i12)) * d10), Color.red(i12), Color.green(i12), Color.blue(i12));
            }
        }
        return iArr;
    }

    public int[] getColors() {
        return this.c;
    }

    public float[] getStartPoints() {
        return this.f17424d;
    }

    private Gradient(int[] iArr, float[] fArr, int i3) {
        int[] iArrA = com.baidu.platform.comapi.util.e.a(iArr);
        if (iArrA == null || fArr == null) {
            throw new IllegalArgumentException("BDMapSDKException: colors and startPoints should not be null");
        }
        if (iArrA.length != fArr.length) {
            throw new IllegalArgumentException("BDMapSDKException: colors and startPoints should be same length");
        }
        if (iArrA.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: No colors have been defined");
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            if (fArr[i10] <= fArr[i10 - 1]) {
                throw new IllegalArgumentException("BDMapSDKException: startPoints should be in increasing order");
            }
        }
        this.f17423b = i3;
        int[] iArr2 = new int[iArrA.length];
        this.c = iArr2;
        float[] fArr2 = new float[fArr.length];
        this.f17424d = fArr2;
        System.arraycopy(iArrA, 0, iArr2, 0, iArrA.length);
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
    }

    public float[] a() {
        float[] fArr = this.f17422a;
        if (fArr != null) {
            return fArr;
        }
        this.f17422a = new float[this.f17423b];
        int i3 = 0;
        while (i3 < this.f17423b) {
            int i10 = i3 + 1;
            this.f17422a[i3] = i10 * 0.001f;
            i3 = i10;
        }
        return this.f17422a;
    }

    private static int a(int i3, int i10, float f10) {
        int iAlpha = (int) (((Color.alpha(i10) - Color.alpha(i3)) * f10) + Color.alpha(i3));
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i3), Color.green(i3), Color.blue(i3), fArr);
        float[] fArr2 = new float[3];
        Color.RGBToHSV(Color.red(i10), Color.green(i10), Color.blue(i10), fArr2);
        float f11 = fArr[0];
        float f12 = fArr2[0];
        if (f11 - f12 > 180.0f) {
            fArr2[0] = f12 + 360.0f;
        } else if (f12 - f11 > 180.0f) {
            fArr[0] = f11 + 360.0f;
        }
        float[] fArr3 = new float[3];
        for (int i11 = 0; i11 < 3; i11++) {
            float f13 = fArr2[i11];
            float f14 = fArr[i11];
            fArr3[i11] = d1.a(f13, f14, f10, f14);
        }
        return Color.HSVToColor(iAlpha, fArr3);
    }
}
