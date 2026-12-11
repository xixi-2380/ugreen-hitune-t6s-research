package Qd;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xd.a f4338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f4339b;
    public x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f4340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f4341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4342f = 0;

    public h(Xd.a aVar) {
        this.f4338a = aVar;
    }

    public abstract h a();

    public x b(q[] qVarArr, int i3) {
        int i10 = (i() + 7) >>> 3;
        byte[] bArr = new byte[i3 * i10 * 2];
        int i11 = 0;
        for (int i12 = 0; i12 < i3; i12++) {
            q qVar = qVarArr[i12];
            byte[] byteArray = qVar.f4354b.w().toByteArray();
            byte[] byteArray2 = qVar.c.w().toByteArray();
            int i13 = 1;
            int i14 = byteArray.length > i10 ? 1 : 0;
            int length = byteArray.length - i14;
            if (byteArray2.length <= i10) {
                i13 = 0;
            }
            int length2 = byteArray2.length - i13;
            int i15 = i11 + i10;
            System.arraycopy(byteArray, i14, bArr, i15 - length, length);
            i11 = i15 + i10;
            System.arraycopy(byteArray2, i13, bArr, i11 - length2, length2);
        }
        return new b(this, i3, i10, bArr);
    }

    public q c(BigInteger bigInteger, BigInteger bigInteger2) {
        return d(h(bigInteger), h(bigInteger2));
    }

    public abstract q d(x xVar, x xVar2);

    public final q e(byte[] bArr) {
        q qVarJ;
        int i3 = (i() + 7) / 8;
        byte b10 = bArr[0];
        if (b10 != 0) {
            if (b10 == 2 || b10 == 3) {
                if (bArr.length != i3 + 1) {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
                qVarJ = f(org.bouncycastle.util.b.c(1, i3, bArr), b10 & 1);
                if (!qVarJ.k(true, true)) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else if (b10 != 4) {
                if (b10 != 6 && b10 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b10, 16));
                }
                if (bArr.length != (i3 * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                BigInteger bigIntegerC = org.bouncycastle.util.b.c(1, i3, bArr);
                BigInteger bigIntegerC2 = org.bouncycastle.util.b.c(i3 + 1, i3, bArr);
                if (bigIntegerC2.testBit(0) != (b10 == 7)) {
                    throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                qVarJ = p(bigIntegerC, bigIntegerC2);
            } else {
                if (bArr.length != (i3 * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                qVarJ = p(org.bouncycastle.util.b.c(1, i3, bArr), org.bouncycastle.util.b.c(i3 + 1, i3, bArr));
            }
        } else {
            if (bArr.length != 1) {
                throw new IllegalArgumentException("Incorrect length for infinity encoding");
            }
            qVarJ = j();
        }
        if (b10 == 0 || !qVarJ.l()) {
            return qVarJ;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof h) && g((h) obj);
        }
        return true;
    }

    public abstract q f(BigInteger bigInteger, int i3);

    public final boolean g(h hVar) {
        if (this != hVar) {
            return hVar != null && this.f4338a.equals(hVar.f4338a) && this.f4339b.w().equals(hVar.f4339b.w()) && this.c.w().equals(hVar.c.w());
        }
        return true;
    }

    public abstract x h(BigInteger bigInteger);

    public final int hashCode() {
        return (this.f4338a.hashCode() ^ Integer.rotateLeft(this.f4339b.w().hashCode(), 8)) ^ Integer.rotateLeft(this.c.w().hashCode(), 16);
    }

    public abstract int i();

    public abstract q j();

    public q k(q qVar) {
        if (this == qVar.f4353a) {
            return qVar;
        }
        if (qVar.l()) {
            return j();
        }
        q qVarO = qVar.o();
        return c(qVarO.f4354b.w(), qVarO.i().w());
    }

    public final void l(q[] qVarArr) {
        int length = qVarArr.length;
        if (length < 0 || qVarArr.length - length < 0) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        for (q qVar : qVarArr) {
            if (qVar != null && this != qVar.f4353a) {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
        int i3 = this.f4342f;
        if (i3 == 0 || i3 == 5) {
            return;
        }
        x[] xVarArr = new x[length];
        int[] iArr = new int[length];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            q qVar2 = qVarArr[i11];
            if (qVar2 != null && !qVar2.m()) {
                xVarArr[i10] = qVar2.j();
                iArr[i10] = i11;
                i10++;
            }
        }
        if (i10 == 0) {
            return;
        }
        x[] xVarArr2 = new x[i10];
        xVarArr2[0] = xVarArr[0];
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= i10) {
                break;
            }
            xVarArr2[i13] = xVarArr2[i12].m(xVarArr[i13]);
            i12 = i13;
        }
        x xVarI = xVarArr2[i12].i();
        while (i12 > 0) {
            int i14 = i12 - 1;
            x xVar = xVarArr[i12];
            xVarArr[i12] = xVarArr2[i14].m(xVarI);
            xVarI = xVarI.m(xVar);
            i12 = i14;
        }
        xVarArr[0] = xVarI;
        for (int i15 = 0; i15 < i10; i15++) {
            int i16 = iArr[i15];
            qVarArr[i16] = qVarArr[i16].p(xVarArr[i15]);
        }
    }

    public final u m(q qVar, String str, t tVar) {
        Hashtable hashtable;
        u uVarG;
        if (qVar == null || this != qVar.f4353a) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
        synchronized (qVar) {
            try {
                hashtable = qVar.f4356e;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    qVar.f4356e = hashtable;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (hashtable) {
            try {
                u uVar = (u) hashtable.get(str);
                uVarG = tVar.g(uVar);
                if (uVarG != uVar) {
                    hashtable.put(str, uVarG);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uVarG;
    }

    public abstract x n(SecureRandom secureRandom);

    public abstract boolean o(int i3);

    public final q p(BigInteger bigInteger, BigInteger bigInteger2) {
        q qVarC = c(bigInteger, bigInteger2);
        if (qVarC.k(false, true)) {
            return qVarC;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }
}
