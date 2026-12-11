package p279x5;

import com.google.zxing.oned.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f38402b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f38404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f38405f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f38401a = new int[4];
    public final float[] c = new float[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f38403d = new float[4];

    public a() {
        int[] iArr = new int[8];
        this.f38402b = iArr;
        this.f38404e = new int[iArr.length / 2];
        this.f38405f = new int[iArr.length / 2];
    }

    public static void g(int[] iArr, float[] fArr) {
        int i3 = 0;
        float f10 = fArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            float f11 = fArr[i10];
            if (f11 < f10) {
                i3 = i10;
                f10 = f11;
            }
        }
        iArr[i3] = iArr[i3] - 1;
    }

    public static void h(int[] iArr, float[] fArr) {
        int i3 = 0;
        float f10 = fArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            float f11 = fArr[i10];
            if (f11 > f10) {
                i3 = i10;
                f10 = f11;
            }
        }
        iArr[i3] = iArr[i3] + 1;
    }

    public static boolean i(int[] iArr) {
        int i3 = iArr[0] + iArr[1];
        float f10 = i3 / ((iArr[2] + i3) + iArr[3]);
        if (f10 >= 0.7916667f && f10 <= 0.89285713f) {
            int i10 = Integer.MAX_VALUE;
            int i11 = Integer.MIN_VALUE;
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
                if (i12 < i10) {
                    i10 = i12;
                }
            }
            if (i11 < i10 * 10) {
                return true;
            }
        }
        return false;
    }
}
