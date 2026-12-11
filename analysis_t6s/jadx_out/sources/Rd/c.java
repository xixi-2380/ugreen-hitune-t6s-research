package Rd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f4603a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4604b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        p000a.a.c0(iArr, iArr2, iArr4);
        b(iArr4, iArr3);
    }

    public static void b(int[] iArr, int[] iArr2) {
        int i3 = iArr[7];
        int i10 = i3;
        int i11 = 0;
        while (i11 < 8) {
            int i12 = iArr[8 + i11];
            iArr2[i11] = (i10 >>> 31) | (i12 << 1);
            i11++;
            i10 = i12;
        }
        long j = ((long) 19) & 4294967295L;
        long j2 = ((((long) iArr2[0]) & 4294967295L) * j) + (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j2;
        long j3 = ((((long) iArr2[1]) & 4294967295L) * j) + (((long) iArr[1]) & 4294967295L) + (j2 >>> 32);
        iArr2[1] = (int) j3;
        long j9 = ((((long) iArr2[2]) & 4294967295L) * j) + (((long) iArr[2]) & 4294967295L) + (j3 >>> 32);
        iArr2[2] = (int) j9;
        long j10 = ((((long) iArr2[3]) & 4294967295L) * j) + (((long) iArr[3]) & 4294967295L) + (j9 >>> 32);
        iArr2[3] = (int) j10;
        long j11 = ((((long) iArr2[4]) & 4294967295L) * j) + (((long) iArr[4]) & 4294967295L) + (j10 >>> 32);
        iArr2[4] = (int) j11;
        long j12 = ((((long) iArr2[5]) & 4294967295L) * j) + (((long) iArr[5]) & 4294967295L) + (j11 >>> 32);
        iArr2[5] = (int) j12;
        long j13 = ((((long) iArr2[6]) & 4294967295L) * j) + (((long) iArr[6]) & 4294967295L) + (j12 >>> 32);
        iArr2[6] = (int) j13;
        long j14 = (j * (((long) iArr2[7]) & 4294967295L)) + (4294967295L & ((long) iArr[7])) + (j13 >>> 32);
        int i13 = (int) j14;
        iArr2[7] = i13;
        iArr2[7] = com.facebook.imagepipeline.nativecode.b.g(7, (((i13 >>> 31) - (i3 >>> 31)) + (((int) (j14 >>> 32)) << 1)) * 19, iArr2) + (Integer.MAX_VALUE & i13);
        if (p000a.a.O(iArr2, f4603a)) {
            f(iArr2);
        }
    }

    public static void c(int i3, int[] iArr) {
        int i10 = iArr[7];
        iArr[7] = com.facebook.imagepipeline.nativecode.b.g(7, ((i3 << 1) | (i10 >>> 31)) * 19, iArr) + (i10 & Integer.MAX_VALUE);
        if (p000a.a.O(iArr, f4603a)) {
            f(iArr);
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        p000a.a.u0(iArr, iArr3);
        b(iArr3, iArr2);
    }

    public static void e(int i3, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        p000a.a.u0(iArr, iArr3);
        while (true) {
            b(iArr3, iArr2);
            i3--;
            if (i3 <= 0) {
                return;
            } else {
                p000a.a.u0(iArr2, iArr3);
            }
        }
    }

    public static void f(int[] iArr) {
        long j = (((long) iArr[0]) & 4294967295L) + 19;
        iArr[0] = (int) j;
        long J8 = j >> 32;
        if (J8 != 0) {
            J8 = com.facebook.imagepipeline.nativecode.b.J(7, 1, iArr);
        }
        iArr[7] = (int) (((((long) iArr[7]) & 4294967295L) - 2147483648L) + J8);
    }

    public static void g(int[] iArr, int[] iArr2, int[] iArr3) {
        if (p000a.a.x0(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & 4294967295L) - 19;
            iArr3[0] = (int) j;
            long jV = j >> 32;
            if (jV != 0) {
                jV = com.facebook.imagepipeline.nativecode.b.v(7, 1, iArr3);
            }
            iArr3[7] = (int) ((4294967295L & ((long) iArr3[7])) + 2147483648L + jV);
        }
    }

    public static void h(int[] iArr, int[] iArr2) {
        com.facebook.imagepipeline.nativecode.b.b0(8, 0, iArr, iArr2);
        if (p000a.a.O(iArr2, f4603a)) {
            f(iArr2);
        }
    }
}
