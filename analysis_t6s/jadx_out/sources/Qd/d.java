package Qd;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends h {
    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Illegal instructions before constructor call */
    public d(BigInteger bigInteger) {
        Xd.e eVar;
        Xd.e eVar2 = Xd.b.f5769a;
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength >= 3) {
            eVar = new Xd.e(bigInteger);
        } else {
            int iIntValue = bigInteger.intValue();
            if (iIntValue == 2) {
                eVar = Xd.b.f5769a;
            } else if (iIntValue != 3) {
                eVar = new Xd.e(bigInteger);
            } else {
                eVar = Xd.b.f5770b;
            }
        }
        super(eVar);
    }

    @Override // Qd.h
    public final q f(BigInteger bigInteger, int i3) {
        x xVarH = h(bigInteger);
        x xVarQ = xVarH.r().a(this.f4339b).m(xVarH).a(this.c).q();
        if (xVarQ == null) {
            throw new IllegalArgumentException("Invalid point compression");
        }
        if (xVarQ.v() != (i3 == 1)) {
            xVarQ = xVarQ.p();
        }
        return d(xVarH, xVarQ);
    }

    @Override // Qd.h
    public x n(SecureRandom secureRandom) {
        BigInteger bigIntegerB;
        BigInteger bigIntegerB2 = this.f4338a.b();
        while (true) {
            bigIntegerB = org.bouncycastle.util.b.b(bigIntegerB2.bitLength(), secureRandom);
            if (bigIntegerB.signum() > 0 && bigIntegerB.compareTo(bigIntegerB2) < 0) {
                break;
            }
        }
        x xVarH = h(bigIntegerB);
        while (true) {
            BigInteger bigIntegerB3 = org.bouncycastle.util.b.b(bigIntegerB2.bitLength(), secureRandom);
            if (bigIntegerB3.signum() > 0 && bigIntegerB3.compareTo(bigIntegerB2) < 0) {
                return xVarH.m(h(bigIntegerB3));
            }
        }
    }
}
