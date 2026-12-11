package Qd;

import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4344i;
    public int[] j;
    public s k;

    public k(int i3, int[] iArr, s sVar) {
        super(2);
        this.f4344i = i3;
        this.f4343h = iArr.length == 1 ? 2 : 3;
        this.j = iArr;
        this.k = sVar;
    }

    @Override // Qd.x
    public final x a(x xVar) {
        s sVar = (s) this.k.clone();
        sVar.d(((k) xVar).k);
        return new k(this.f4344i, this.j, sVar);
    }

    @Override // Qd.x
    public final x b() {
        s sVar;
        int i3 = this.f4344i;
        int[] iArr = this.j;
        s sVar2 = this.k;
        if (sVar2.f4360a.length == 0) {
            sVar = new s(new long[]{1});
        } else {
            int iMax = Math.max(1, sVar2.l());
            long[] jArr = new long[iMax];
            long[] jArr2 = sVar2.f4360a;
            System.arraycopy(jArr2, 0, jArr, 0, Math.min(jArr2.length, iMax));
            jArr[0] = jArr[0] ^ 1;
            sVar = new s(jArr);
        }
        return new k(i3, iArr, sVar);
    }

    @Override // Qd.x
    public final int c() {
        return this.k.g();
    }

    @Override // Qd.x
    public final x e(x xVar) {
        return m(xVar.i());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f4344i == kVar.f4344i && this.f4343h == kVar.f4343h && Arrays.equals(this.j, kVar.j) && this.k.equals(kVar.k);
    }

    @Override // Qd.x
    public final int g() {
        return this.f4344i;
    }

    public final int hashCode() {
        return (this.k.hashCode() ^ this.f4344i) ^ org.bouncycastle.util.d.i(this.j);
    }

    @Override // Qd.x
    public final x i() {
        int i3;
        int i10 = this.f4344i;
        int[] iArr = this.j;
        s sVar = this.k;
        int iG = sVar.g();
        if (iG == 0) {
            throw new IllegalStateException();
        }
        int i11 = 1;
        if (iG != 1) {
            s sVar2 = (s) sVar.clone();
            int i12 = (i10 + 63) >>> 6;
            s sVar3 = new s(i12);
            long[] jArr = sVar3.f4360a;
            s.i(jArr, i10);
            int length = iArr.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                s.i(jArr, iArr[length]);
            }
            int iH = 0;
            s.i(jArr, 0);
            s sVar4 = new s(i12);
            sVar4.f4360a[0] = 1;
            s sVar5 = new s(i12);
            int[] iArr2 = new int[2];
            iArr2[0] = iG;
            iArr2[1] = i10 + 1;
            s[] sVarArr = {sVar2, sVar3};
            int[] iArr3 = new int[2];
            iArr3[0] = 1;
            iArr3[1] = 0;
            s[] sVarArr2 = {sVar4, sVar5};
            int i13 = iArr2[1];
            int i14 = i13 - iArr2[0];
            while (true) {
                if (i14 < 0) {
                    i14 = -i14;
                    iArr2[i11] = i13;
                    iArr3[i11] = iH;
                    i11 = 1 - i11;
                    i13 = iArr2[i11];
                    iH = iArr3[i11];
                }
                i3 = 1 - i11;
                sVarArr[i11].c(sVarArr[i3], iArr2[i3], i14);
                int iH2 = sVarArr[i11].h(i13);
                if (iH2 == 0) {
                    break;
                }
                int i15 = iArr3[i3];
                sVarArr2[i11].c(sVarArr2[i3], i15, i14);
                int i16 = i15 + i14;
                if (i16 > iH) {
                    iH = i16;
                } else if (i16 == iH) {
                    iH = sVarArr2[i11].h(iH);
                }
                i14 += iH2 - i13;
                i13 = iH2;
            }
            sVar = sVarArr2[i3];
        }
        return new k(i10, iArr, sVar);
    }

    @Override // Qd.x
    public final boolean j() {
        return this.k.n();
    }

    @Override // Qd.x
    public final boolean k() {
        for (long j : this.k.f4360a) {
            if (j != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // Qd.x
    public final x m(x xVar) {
        long[] jArr;
        int i3;
        int i10 = this.f4344i;
        int[] iArr = this.j;
        s sVar = this.k;
        s sVar2 = ((k) xVar).k;
        int iG = sVar.g();
        if (iG != 0) {
            int iG2 = sVar2.g();
            if (iG2 == 0) {
                sVar = sVar2;
            } else {
                if (iG > iG2) {
                    iG2 = iG;
                    iG = iG2;
                } else {
                    sVar2 = sVar;
                    sVar = sVar2;
                }
                int i11 = (iG + 63) >>> 6;
                int i12 = (iG2 + 63) >>> 6;
                int i13 = ((iG + iG2) + 62) >>> 6;
                if (i11 == 1) {
                    long j = sVar2.f4360a[0];
                    if (j != 1) {
                        long[] jArr2 = new long[i13];
                        s.p(j, sVar.f4360a, i12, jArr2);
                        sVar = new s(jArr2, s.q(jArr2, i13, i10, iArr));
                    }
                } else {
                    int i14 = (iG2 + 70) >>> 6;
                    int[] iArr2 = new int[16];
                    int i15 = i14 << 4;
                    long[] jArr3 = new long[i15];
                    iArr2[1] = i14;
                    System.arraycopy(sVar.f4360a, 0, jArr3, i14, i12);
                    int i16 = 2;
                    int i17 = i14;
                    while (i16 < 16) {
                        int i18 = i17 + i14;
                        iArr2[i16] = i18;
                        if ((i16 & 1) == 0) {
                            s.r(jArr3, i18 >>> 1, jArr3, i18, i14, 1);
                        } else {
                            int i19 = i18 - i14;
                            for (int i20 = 0; i20 < i14; i20++) {
                                jArr3[i18 + i20] = jArr3[i14 + i20] ^ jArr3[i19 + i20];
                            }
                        }
                        i16++;
                        i17 = i18;
                    }
                    long[] jArr4 = new long[i15];
                    s.r(jArr3, 0, jArr4, 0, i15, 4);
                    long[] jArr5 = sVar2.f4360a;
                    int i21 = i13 << 3;
                    long[] jArr6 = new long[i21];
                    int i22 = 0;
                    while (i22 < i11) {
                        int i23 = i14;
                        int i24 = i22;
                        long j2 = jArr5[i22];
                        while (true) {
                            jArr = jArr5;
                            i3 = i21;
                            int i25 = iArr2[((int) j2) & 15];
                            int i26 = iArr2[((int) (j2 >>> 4)) & 15];
                            for (int i27 = 0; i27 < i23; i27++) {
                                int i28 = i24 + i27;
                                jArr6[i28] = jArr6[i28] ^ (jArr3[i25 + i27] ^ jArr4[i26 + i27]);
                            }
                            j2 >>>= 8;
                            if (j2 == 0) {
                                break;
                            }
                            i24 += i13;
                            jArr5 = jArr;
                            i21 = i3;
                        }
                        i22++;
                        i14 = i23;
                        jArr5 = jArr;
                        i21 = i3;
                    }
                    while (true) {
                        int i29 = i21 - i13;
                        if (i29 == 0) {
                            break;
                        }
                        s.e(jArr6, i29 - i13, jArr6, i29, i13, 8);
                        i21 = i29;
                    }
                    sVar = new s(jArr6, s.q(jArr6, i13, i10, iArr));
                }
            }
        }
        return new k(i10, iArr, sVar);
    }

    @Override // Qd.x
    public final x n(x xVar, x xVar2, x xVar3) {
        return o(xVar, xVar2, xVar3);
    }

    @Override // Qd.x
    public final x o(x xVar, x xVar2, x xVar3) {
        s sVar = this.k;
        s sVar2 = ((k) xVar).k;
        s sVar3 = ((k) xVar2).k;
        s sVar4 = ((k) xVar3).k;
        int i3 = this.f4344i;
        int[] iArr = this.j;
        s sVarO = sVar.o(sVar2);
        s sVarO2 = sVar3.o(sVar4);
        if (sVarO == sVar || sVarO == sVar2) {
            sVarO = (s) sVarO.clone();
        }
        sVarO.d(sVarO2);
        long[] jArr = sVarO.f4360a;
        int iQ = s.q(jArr, jArr.length, i3, iArr);
        if (iQ < jArr.length) {
            long[] jArr2 = new long[iQ];
            sVarO.f4360a = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, iQ);
        }
        return new k(i3, iArr, sVarO);
    }

    @Override // Qd.x
    public final x q() {
        s sVar = this.k;
        for (long j : sVar.f4360a) {
            if (j != 0) {
                if (sVar.n()) {
                    break;
                }
                return t(this.f4344i - 1);
            }
        }
        return this;
    }

    @Override // Qd.x
    public final x r() {
        int i3 = this.f4344i;
        int[] iArr = this.j;
        s sVar = this.k;
        int iL = sVar.l();
        if (iL != 0) {
            int i10 = iL << 1;
            long[] jArr = new long[i10];
            int i11 = 0;
            while (i11 < i10) {
                long j = sVar.f4360a[i11 >>> 1];
                int i12 = i11 + 1;
                jArr[i11] = s.m((int) j);
                i11 += 2;
                jArr[i12] = s.m((int) (j >>> 32));
            }
            sVar = new s(jArr, s.q(jArr, i10, i3, iArr));
        }
        return new k(i3, iArr, sVar);
    }

    @Override // Qd.x
    public final x s(x xVar, x xVar2) {
        s sVar;
        int[] iArr = this.j;
        int i3 = this.f4344i;
        s sVar2 = this.k;
        s sVar3 = ((k) xVar).k;
        s sVar4 = ((k) xVar2).k;
        int iL = sVar2.l();
        if (iL == 0) {
            sVar = sVar2;
        } else {
            int i10 = iL << 1;
            long[] jArr = new long[i10];
            int i11 = 0;
            while (i11 < i10) {
                long j = sVar2.f4360a[i11 >>> 1];
                int i12 = i11 + 1;
                jArr[i11] = s.m((int) j);
                i11 += 2;
                jArr[i12] = s.m((int) (j >>> 32));
            }
            sVar = new s(jArr, i10);
        }
        s sVarO = sVar3.o(sVar4);
        if (sVar == sVar2) {
            sVar = (s) sVar.clone();
        }
        sVar.d(sVarO);
        long[] jArr2 = sVar.f4360a;
        int iQ = s.q(jArr2, jArr2.length, i3, iArr);
        if (iQ < jArr2.length) {
            long[] jArr3 = new long[iQ];
            sVar.f4360a = jArr3;
            System.arraycopy(jArr2, 0, jArr3, 0, iQ);
        }
        return new k(i3, iArr, sVar);
    }

    @Override // Qd.x
    public final x t(int i3) {
        if (i3 < 1) {
            return this;
        }
        int i10 = this.f4344i;
        int[] iArr = this.j;
        s sVar = this.k;
        int iL = sVar.l();
        if (iL != 0) {
            int i11 = ((i10 + 63) >>> 6) << 1;
            long[] jArr = new long[i11];
            System.arraycopy(sVar.f4360a, 0, jArr, 0, iL);
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                int i12 = iL << 1;
                while (true) {
                    iL--;
                    if (iL >= 0) {
                        long j = jArr[iL];
                        jArr[i12 - 1] = s.m((int) (j >>> 32));
                        i12 -= 2;
                        jArr[i12] = s.m((int) j);
                    }
                }
                iL = s.q(jArr, i11, i10, iArr);
            }
            sVar = new s(jArr, iL);
        }
        return new k(i10, iArr, sVar);
    }

    @Override // Qd.x
    public final boolean v() {
        long[] jArr = this.k.f4360a;
        return jArr.length > 0 && (1 & jArr[0]) != 0;
    }

    @Override // Qd.x
    public final BigInteger w() {
        s sVar = this.k;
        int iL = sVar.l();
        if (iL == 0) {
            return a.f4323a;
        }
        int i3 = iL - 1;
        long j = sVar.f4360a[i3];
        byte[] bArr = new byte[8];
        int i10 = 0;
        boolean z10 = false;
        for (int i11 = 7; i11 >= 0; i11--) {
            byte b10 = (byte) (j >>> (i11 * 8));
            if (z10 || b10 != 0) {
                bArr[i10] = b10;
                i10++;
                z10 = true;
            }
        }
        byte[] bArr2 = new byte[(i3 * 8) + i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i12] = bArr[i12];
        }
        for (int i13 = iL - 2; i13 >= 0; i13--) {
            long j2 = sVar.f4360a[i13];
            int i14 = 7;
            while (i14 >= 0) {
                bArr2[i10] = (byte) (j2 >>> (i14 * 8));
                i14--;
                i10++;
            }
        }
        return new BigInteger(1, bArr2);
    }

    @Override // Qd.x
    public final x p() {
        return this;
    }
}
