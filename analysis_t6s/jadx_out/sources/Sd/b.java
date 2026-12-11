package Sd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f4772a = {-1, -1, 0, -1, -1, -1, -1, -2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4773b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (p000a.a.d(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && p000a.a.O(iArr3, f4772a))) {
            b(iArr3);
        }
    }

    public static void b(int[] iArr) {
        long j = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j9 = ((((long) iArr[2]) & 4294967295L) - 1) + j2;
        iArr[2] = (int) j9;
        long j10 = (((long) iArr[3]) & 4294967295L) + 1 + (j9 >> 32);
        iArr[3] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j13;
            long j14 = (j13 >> 32) + (((long) iArr[6]) & 4294967295L);
            iArr[6] = (int) j14;
            j11 = j14 >> 32;
        }
        iArr[7] = (int) ((4294967295L & ((long) iArr[7])) + 1 + j11);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        p000a.a.c0(iArr, iArr2, iArr4);
        d(iArr4, iArr3);
    }

    public static void d(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[8]) & 4294967295L;
        long j2 = ((long) iArr[9]) & 4294967295L;
        long j3 = ((long) iArr[10]) & 4294967295L;
        long j9 = ((long) iArr[11]) & 4294967295L;
        long j10 = ((long) iArr[12]) & 4294967295L;
        long j11 = ((long) iArr[13]) & 4294967295L;
        long j12 = ((long) iArr[14]) & 4294967295L;
        long j13 = ((long) iArr[15]) & 4294967295L;
        long j14 = j3 + j9;
        long j15 = j11 + j12;
        long j16 = j15 + (j13 << 1);
        long j17 = j + j2 + j15;
        long j18 = j14 + j10 + j13 + j17;
        long j19 = (((long) iArr[0]) & 4294967295L) + j18 + j11 + j12 + j13;
        iArr2[0] = (int) j19;
        long j20 = (((((long) iArr[1]) & 4294967295L) + j18) - j) + j12 + j13 + (j19 >> 32);
        iArr2[1] = (int) j20;
        long j21 = ((((long) iArr[2]) & 4294967295L) - j17) + (j20 >> 32);
        iArr2[2] = (int) j21;
        long j22 = ((((((long) iArr[3]) & 4294967295L) + j18) - j2) - j3) + j11 + (j21 >> 32);
        iArr2[3] = (int) j22;
        long j23 = ((((((long) iArr[4]) & 4294967295L) + j18) - j14) - j) + j12 + (j22 >> 32);
        iArr2[4] = (int) j23;
        long j24 = (((long) iArr[5]) & 4294967295L) + j16 + j3 + (j23 >> 32);
        iArr2[5] = (int) j24;
        long j25 = (((long) iArr[6]) & 4294967295L) + j9 + j12 + j13 + (j24 >> 32);
        iArr2[6] = (int) j25;
        long j26 = (((long) iArr[7]) & 4294967295L) + j18 + j16 + j10 + (j25 >> 32);
        iArr2[7] = (int) j26;
        e((int) (j26 >> 32), iArr2);
    }

    public static void e(int i3, int[] iArr) {
        long j;
        if (i3 != 0) {
            long j2 = ((long) i3) & 4294967295L;
            long j3 = (((long) iArr[0]) & 4294967295L) + j2;
            iArr[0] = (int) j3;
            long j9 = j3 >> 32;
            if (j9 != 0) {
                long j10 = j9 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j10;
                j9 = j10 >> 32;
            }
            long j11 = ((((long) iArr[2]) & 4294967295L) - j2) + j9;
            iArr[2] = (int) j11;
            long j12 = (((long) iArr[3]) & 4294967295L) + j2 + (j11 >> 32);
            iArr[3] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j15;
                long j16 = (j15 >> 32) + (((long) iArr[6]) & 4294967295L);
                iArr[6] = (int) j16;
                j13 = j16 >> 32;
            }
            long j17 = (4294967295L & ((long) iArr[7])) + j2 + j13;
            iArr[7] = (int) j17;
            j = j17 >> 32;
        } else {
            j = 0;
        }
        if (j != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && p000a.a.O(iArr, f4772a))) {
            b(iArr);
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        p000a.a.u0(iArr, iArr3);
        d(iArr3, iArr2);
    }

    public static void g(int i3, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        p000a.a.u0(iArr, iArr3);
        while (true) {
            d(iArr3, iArr2);
            i3--;
            if (i3 <= 0) {
                return;
            } else {
                p000a.a.u0(iArr2, iArr3);
            }
        }
    }

    public static void h(int[] iArr, int[] iArr2, int[] iArr3) {
        if (p000a.a.x0(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j3;
                j2 = j3 >> 32;
            }
            long j9 = (((long) iArr3[2]) & 4294967295L) + 1 + j2;
            iArr3[2] = (int) j9;
            long j10 = ((((long) iArr3[3]) & 4294967295L) - 1) + (j9 >> 32);
            iArr3[3] = (int) j10;
            long j11 = j10 >> 32;
            if (j11 != 0) {
                long j12 = j11 + (((long) iArr3[4]) & 4294967295L);
                iArr3[4] = (int) j12;
                long j13 = (j12 >> 32) + (((long) iArr3[5]) & 4294967295L);
                iArr3[5] = (int) j13;
                long j14 = (j13 >> 32) + (((long) iArr3[6]) & 4294967295L);
                iArr3[6] = (int) j14;
                j11 = j14 >> 32;
            }
            iArr3[7] = (int) (((4294967295L & ((long) iArr3[7])) - 1) + j11);
        }
    }
}
