package p001a0;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f6989b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f6990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f6991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f6993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f6994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6995i;
    public int[] j;
    public boolean[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6996l;

    public final void a(float f10, int i3) {
        int i10 = this.f6992f;
        int[] iArr = this.f6990d;
        if (i10 >= iArr.length) {
            this.f6990d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f6991e;
            this.f6991e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f6990d;
        int i11 = this.f6992f;
        iArr2[i11] = i3;
        float[] fArr2 = this.f6991e;
        this.f6992f = i11 + 1;
        fArr2[i11] = f10;
    }

    public final void b(int i3, int i10) {
        int i11 = this.c;
        int[] iArr = this.f6988a;
        if (i11 >= iArr.length) {
            this.f6988a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f6989b;
            this.f6989b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f6988a;
        int i12 = this.c;
        iArr3[i12] = i3;
        int[] iArr4 = this.f6989b;
        this.c = i12 + 1;
        iArr4[i12] = i10;
    }

    public final void c(int i3, String str) {
        int i10 = this.f6995i;
        int[] iArr = this.f6993g;
        if (i10 >= iArr.length) {
            this.f6993g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f6994h;
            this.f6994h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f6993g;
        int i11 = this.f6995i;
        iArr2[i11] = i3;
        String[] strArr2 = this.f6994h;
        this.f6995i = i11 + 1;
        strArr2[i11] = str;
    }

    public final void d(int i3, boolean z10) {
        int i10 = this.f6996l;
        int[] iArr = this.j;
        if (i10 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.k;
            this.k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i11 = this.f6996l;
        iArr2[i11] = i3;
        boolean[] zArr2 = this.k;
        this.f6996l = i11 + 1;
        zArr2[i11] = z10;
    }
}
