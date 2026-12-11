package com.baidu.bbalbscesium.a;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f15755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f15756b;
    private final byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15759f;

    public k() {
        this(0);
    }

    private static int a(byte[] bArr, int i3) {
        return (int) (b(bArr, i3, 4) & 4294967295L);
    }

    private static long b(byte[] bArr, int i3, int i10) {
        if (i10 > 8) {
            throw new IllegalArgumentException("can't read more than eight bytes into a long value");
        }
        long j = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j |= (((long) bArr[i3 + i11]) & 255) << (i11 * 8);
        }
        return j;
    }

    public k(int i3) {
        this.f15755a = new byte[1];
        this.f15756b = new int[4];
        this.c = new byte[16];
        this.f15757d = i3;
        b();
    }

    private void b() {
        int[] iArr = this.f15756b;
        int i3 = this.f15757d;
        iArr[0] = 606290984 + i3;
        iArr[1] = (-2048144777) + i3;
        iArr[2] = i3;
        iArr[3] = i3 - (-1640531535);
    }

    public long a() {
        int iRotateLeft;
        int i3 = 0;
        if (this.f15758e > 16) {
            iRotateLeft = Integer.rotateLeft(this.f15756b[3], 18) + Integer.rotateLeft(this.f15756b[2], 12) + Integer.rotateLeft(this.f15756b[1], 7) + Integer.rotateLeft(this.f15756b[0], 1);
        } else {
            iRotateLeft = this.f15756b[2] + 374761393;
        }
        int iRotateLeft2 = iRotateLeft + this.f15758e;
        int i10 = this.f15759f - 4;
        while (i3 <= i10) {
            iRotateLeft2 = Integer.rotateLeft((a(this.c, i3) * (-1028477379)) + iRotateLeft2, 17) * 668265263;
            i3 += 4;
        }
        while (i3 < this.f15759f) {
            iRotateLeft2 = (-1640531535) * Integer.rotateLeft(((this.c[i3] & 255) * 374761393) + iRotateLeft2, 11);
            i3++;
        }
        int i11 = ((iRotateLeft2 >>> 15) ^ iRotateLeft2) * (-2048144777);
        int i12 = (i11 ^ (i11 >>> 13)) * (-1028477379);
        return ((long) (i12 ^ (i12 >>> 16))) & 4294967295L;
    }

    private void b(byte[] bArr, int i3) {
        int[] iArr = this.f15756b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int iRotateLeft = Integer.rotateLeft((a(bArr, i3) * (-2048144777)) + i10, 13) * (-1640531535);
        int iRotateLeft2 = Integer.rotateLeft((a(bArr, i3 + 4) * (-2048144777)) + i11, 13) * (-1640531535);
        int iRotateLeft3 = Integer.rotateLeft((a(bArr, i3 + 8) * (-2048144777)) + i12, 13) * (-1640531535);
        int iRotateLeft4 = Integer.rotateLeft((a(bArr, i3 + 12) * (-2048144777)) + i13, 13) * (-1640531535);
        int[] iArr2 = this.f15756b;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.f15759f = 0;
    }

    public void a(byte[] bArr, int i3, int i10) {
        if (i10 <= 0) {
            return;
        }
        this.f15758e += i10;
        int i11 = i3 + i10;
        int i12 = this.f15759f;
        if (i12 + i10 < 16) {
            System.arraycopy(bArr, i3, this.c, i12, i10);
            this.f15759f += i10;
            return;
        }
        if (i12 > 0) {
            int i13 = 16 - i12;
            System.arraycopy(bArr, i3, this.c, i12, i13);
            b(this.c, 0);
            i3 += i13;
        }
        int i14 = i11 - 16;
        while (i3 <= i14) {
            b(bArr, i3);
            i3 += 16;
        }
        if (i3 < i11) {
            int i15 = i11 - i3;
            this.f15759f = i15;
            System.arraycopy(bArr, i3, this.c, 0, i15);
        }
    }
}
