package Dd;

import android.R;
import com.jieli.lib.gif.GifError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f1099i = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    public static final byte[][] j = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f1101b;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f1102d = new long[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f1103e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1104f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1105g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1106h = 0;

    public a(int i3) {
        this.f1100a = 64;
        this.f1101b = null;
        if (i3 < 8 || i3 > 512 || i3 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
        }
        this.f1101b = new byte[128];
        this.f1100a = i3 / 8;
        h();
    }

    @Override // org.bouncycastle.crypto.d
    public final void a(byte b10) {
        int i3 = this.c;
        int i10 = 128 - i3;
        byte[] bArr = this.f1101b;
        if (i10 != 0) {
            bArr[i3] = b10;
            this.c = i3 + 1;
            return;
        }
        long j2 = this.f1104f + 128;
        this.f1104f = j2;
        if (j2 == 0) {
            this.f1105g++;
        }
        g(0, bArr);
        Arrays.fill(bArr, (byte) 0);
        bArr[0] = b10;
        this.c = 1;
    }

    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return "BLAKE2b";
    }

    @Override // org.bouncycastle.crypto.d
    public final int c() {
        return this.f1100a;
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        long[] jArr;
        int i10;
        int i11;
        this.f1106h = -1L;
        long j2 = this.f1104f;
        int i12 = this.c;
        long j3 = j2 + ((long) i12);
        this.f1104f = j3;
        if (i12 > 0 && j3 == 0) {
            this.f1105g++;
        }
        byte[] bArr2 = this.f1101b;
        g(0, bArr2);
        Arrays.fill(bArr2, (byte) 0);
        Arrays.fill(this.f1102d, 0L);
        int i13 = 0;
        while (true) {
            jArr = this.f1103e;
            int length = jArr.length;
            i10 = this.f1100a;
            if (i13 >= length || (i11 = i13 * 8) >= i10) {
                break;
            }
            byte[] bArr3 = new byte[8];
            org.bouncycastle.util.d.t(0, jArr[i13], bArr3);
            if (i11 < i10 - 8) {
                System.arraycopy(bArr3, 0, bArr, i11 + i3, 8);
            } else {
                System.arraycopy(bArr3, 0, bArr, i3 + i11, i10 - i11);
            }
            i13++;
        }
        Arrays.fill(jArr, 0L);
        reset();
        return i10;
    }

    @Override // org.bouncycastle.crypto.d
    public final int e() {
        return 128;
    }

    public final void f(long j2, long j3, int i3, int i10, int i11, int i12) {
        long[] jArr = this.f1102d;
        long j9 = jArr[i3] + jArr[i10] + j2;
        jArr[i3] = j9;
        long jRotateRight = Long.rotateRight(jArr[i12] ^ j9, 32);
        jArr[i12] = jRotateRight;
        long j10 = jArr[i11] + jRotateRight;
        jArr[i11] = j10;
        long jRotateRight2 = Long.rotateRight(jArr[i10] ^ j10, 24);
        jArr[i10] = jRotateRight2;
        long j11 = jArr[i3] + jRotateRight2 + j3;
        jArr[i3] = j11;
        long jRotateRight3 = Long.rotateRight(jArr[i12] ^ j11, 16);
        jArr[i12] = jRotateRight3;
        long j12 = jArr[i11] + jRotateRight3;
        jArr[i11] = j12;
        jArr[i10] = Long.rotateRight(jArr[i10] ^ j12, 63);
    }

    public final void g(int i3, byte[] bArr) {
        a aVar = this;
        long[] jArr = aVar.f1103e;
        int length = jArr.length;
        int i10 = 0;
        long[] jArr2 = aVar.f1102d;
        System.arraycopy(jArr, 0, jArr2, 0, length);
        int length2 = aVar.f1103e.length;
        long[] jArr3 = f1099i;
        System.arraycopy(jArr3, 0, jArr2, length2, 4);
        jArr2[12] = aVar.f1104f ^ jArr3[4];
        jArr2[13] = aVar.f1105g ^ jArr3[5];
        jArr2[14] = aVar.f1106h ^ jArr3[6];
        jArr2[15] = jArr3[7];
        long[] jArr4 = new long[16];
        for (int i11 = 0; i11 < 16; i11++) {
            jArr4[i11] = org.bouncycastle.util.d.r((i11 * 8) + i3, bArr);
        }
        int i12 = 0;
        while (i12 < 12) {
            byte[][] bArr2 = j;
            byte[] bArr3 = bArr2[i12];
            int i13 = i12;
            long[] jArr5 = jArr4;
            aVar.f(jArr4[bArr3[0]], jArr4[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i13];
            f(jArr5[bArr4[2]], jArr5[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i13];
            f(jArr5[bArr5[4]], jArr5[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i13];
            f(jArr5[bArr6[6]], jArr5[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i13];
            f(jArr5[bArr7[8]], jArr5[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i13];
            f(jArr5[bArr8[10]], jArr5[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i13];
            f(jArr5[bArr9[12]], jArr5[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i13];
            long j2 = jArr5[bArr10[14]];
            long j3 = jArr5[bArr10[15]];
            aVar = this;
            aVar.f(j2, j3, 3, 4, 9, 14);
            i12 = i13 + 1;
            jArr4 = jArr5;
        }
        while (true) {
            long[] jArr6 = aVar.f1103e;
            if (i10 >= jArr6.length) {
                return;
            }
            jArr6[i10] = (jArr6[i10] ^ jArr2[i10]) ^ jArr2[i10 + 8];
            i10++;
        }
    }

    public final void h() {
        if (this.f1103e == null) {
            this.f1103e = new long[]{jArr[0] ^ ((long) (this.f1100a | R.attr.theme)), jArr[1], jArr[2], jArr[3], jArr[4], jArr[5], jArr[6], jArr[7]};
            long[] jArr = f1099i;
        }
    }

    @Override // org.bouncycastle.crypto.d
    public final void reset() {
        this.c = 0;
        this.f1106h = 0L;
        this.f1104f = 0L;
        this.f1105g = 0L;
        this.f1103e = null;
        Arrays.fill(this.f1101b, (byte) 0);
        h();
    }

    @Override // org.bouncycastle.crypto.d
    public final void update(byte[] bArr, int i3, int i10) {
        int i11;
        if (bArr == null || i10 == 0) {
            return;
        }
        int i12 = this.c;
        byte[] bArr2 = this.f1101b;
        if (i12 != 0) {
            i11 = 128 - i12;
            if (i11 < i10) {
                System.arraycopy(bArr, i3, bArr2, i12, i11);
                long j2 = this.f1104f + 128;
                this.f1104f = j2;
                if (j2 == 0) {
                    this.f1105g++;
                }
                g(0, bArr2);
                this.c = 0;
                Arrays.fill(bArr2, (byte) 0);
            } else {
                System.arraycopy(bArr, i3, bArr2, i12, i10);
            }
            this.c += i10;
        }
        i11 = 0;
        int i13 = i10 + i3;
        int i14 = i13 + GifError.ERR_UNKNOWN_MODE;
        int i15 = i3 + i11;
        while (i15 < i14) {
            long j3 = this.f1104f + 128;
            this.f1104f = j3;
            if (j3 == 0) {
                this.f1105g++;
            }
            g(i15, bArr);
            i15 += 128;
        }
        i10 = i13 - i15;
        System.arraycopy(bArr, i15, bArr2, 0, i10);
        this.c += i10;
    }
}
