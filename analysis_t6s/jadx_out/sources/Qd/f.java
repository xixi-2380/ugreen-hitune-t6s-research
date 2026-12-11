package Qd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4334i;
    public int j;
    public o k;

    public f(int i3, int i10, int i11, int i12, BigInteger bigInteger, BigInteger bigInteger2) {
        this(i3, i10, i11, i12, bigInteger, bigInteger2, null, null);
    }

    @Override // Qd.h
    public final h a() {
        int i3 = this.f4332g;
        int i10 = this.f4333h;
        int i11 = this.f4334i;
        int i12 = this.j;
        x xVar = this.f4339b;
        x xVar2 = this.c;
        BigInteger bigInteger = this.f4340d;
        BigInteger bigInteger2 = this.f4341e;
        f fVar = new f(i3, i10, i11, i12);
        fVar.f4332g = i3;
        fVar.f4333h = i10;
        fVar.f4334i = i11;
        fVar.j = i12;
        fVar.f4340d = bigInteger;
        fVar.f4341e = bigInteger2;
        x xVar3 = null;
        fVar.k = new o(fVar, xVar3, xVar3, 0);
        fVar.f4339b = xVar;
        fVar.c = xVar2;
        fVar.f4342f = 6;
        return fVar;
    }

    @Override // Qd.h
    public final x b(q[] qVarArr, int i3) {
        int i10 = this.f4333h;
        int i11 = this.j;
        int i12 = (this.f4332g + 63) >>> 6;
        int i13 = this.f4334i;
        int[] iArr = (i13 == 0 && i11 == 0) ? new int[]{i10} : new int[]{i10, i13, i11};
        long[] jArr = new long[i3 * i12 * 2];
        int i14 = 0;
        for (int i15 = 0; i15 < i3; i15++) {
            q qVar = qVarArr[i15];
            long[] jArr2 = ((k) qVar.f4354b).k.f4360a;
            System.arraycopy(jArr2, 0, jArr, i14, jArr2.length);
            int i16 = i14 + i12;
            long[] jArr3 = ((k) qVar.c).k.f4360a;
            System.arraycopy(jArr3, 0, jArr, i16, jArr3.length);
            i14 = i16 + i12;
        }
        return new e(this, i3, i12, jArr, iArr);
    }

    @Override // Qd.h
    public final q d(x xVar, x xVar2) {
        return new o(this, xVar, xVar2, 0);
    }

    @Override // Qd.h
    public final x h(BigInteger bigInteger) {
        int i3 = this.f4332g;
        int i10 = this.f4333h;
        int i11 = this.f4334i;
        int i12 = this.j;
        int i13 = 2;
        k kVar = new k(i13);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i3) {
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }
        if (i11 == 0 && i12 == 0) {
            kVar.f4343h = 2;
            kVar.j = new int[]{i10};
        } else {
            if (i11 >= i12) {
                throw new IllegalArgumentException("k2 must be smaller than k3");
            }
            if (i11 <= 0) {
                throw new IllegalArgumentException("k2 must be larger than 0");
            }
            kVar.f4343h = 3;
            kVar.j = new int[]{i10, i11, i12};
        }
        kVar.f4344i = i3;
        s sVar = new s();
        if (bigInteger.signum() < 0) {
            throw new IllegalArgumentException("invalid F2m field value");
        }
        int i14 = 1;
        if (bigInteger.signum() == 0) {
            sVar.f4360a = new long[]{0};
        } else {
            byte[] byteArray = bigInteger.toByteArray();
            int length = byteArray.length;
            if (byteArray[0] == 0) {
                length--;
            } else {
                i14 = 0;
            }
            int i15 = (length + 7) / 8;
            sVar.f4360a = new long[i15];
            int i16 = i15 - 1;
            int i17 = (length % 8) + i14;
            if (i14 < i17) {
                long j = 0;
                while (i14 < i17) {
                    j = (j << 8) | ((long) (byteArray[i14] & 255));
                    i14++;
                    i13 = i13;
                }
                sVar.f4360a[i16] = j;
                i16 = i15 - 2;
            }
            while (i16 >= 0) {
                long j2 = 0;
                int i18 = 0;
                while (i18 < 8) {
                    j2 = (j2 << 8) | ((long) (byteArray[i14] & 255));
                    i18++;
                    i14++;
                }
                sVar.f4360a[i16] = j2;
                i16--;
            }
        }
        kVar.k = sVar;
        return kVar;
    }

    @Override // Qd.h
    public final int i() {
        return this.f4332g;
    }

    @Override // Qd.h
    public final q j() {
        return this.k;
    }

    @Override // Qd.h
    public final boolean o(int i3) {
        return i3 == 0 || i3 == 1 || i3 == 6;
    }

    public f(int i3, int i10, int i11, int i12, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(i3, i10, i11, i12);
        this.f4332g = i3;
        this.f4333h = i10;
        this.f4334i = i11;
        this.j = i12;
        this.f4340d = bigInteger3;
        this.f4341e = bigInteger4;
        x xVar = null;
        this.k = new o(this, xVar, xVar, 0);
        this.f4339b = h(bigInteger);
        this.c = h(bigInteger2);
        this.f4342f = 6;
    }

    public f(int i3, int i10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this(i3, i10, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }
}
