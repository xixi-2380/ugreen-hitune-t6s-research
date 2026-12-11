package Qd;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends h {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(int i3, int i10, int i11, int i12) {
        Xd.d dVarA;
        if (i10 == 0) {
            throw new IllegalArgumentException("k1 must be > 0");
        }
        if (i11 == 0) {
            if (i12 != 0) {
                throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            }
            dVarA = Xd.b.a(new int[]{0, i10, i3});
        } else {
            if (i11 <= i10) {
                throw new IllegalArgumentException("k2 must be > k1");
            }
            if (i12 <= i11) {
                throw new IllegalArgumentException("k3 must be > k2");
            }
            dVarA = Xd.b.a(new int[]{0, i10, i11, i12, i3});
        }
        super(dVarA);
    }

    @Override // Qd.h
    public final q c(BigInteger bigInteger, BigInteger bigInteger2) {
        x xVarH = h(bigInteger);
        x xVarH2 = h(bigInteger2);
        int i3 = this.f4342f;
        if (i3 == 5 || i3 == 6) {
            if (!xVarH.k()) {
                xVarH2 = xVarH2.e(xVarH).a(xVarH);
            } else if (!xVarH2.r().equals(this.c)) {
                throw new IllegalArgumentException();
            }
        }
        return d(xVarH, xVarH2);
    }

    @Override // Qd.h
    public final q f(BigInteger bigInteger, int i3) {
        x xVarA;
        x xVarH = h(bigInteger);
        if (xVarH.k()) {
            xVarA = this.c.q();
        } else {
            x xVarQ = q(xVarH.r().i().m(this.c).a(this.f4339b).a(xVarH));
            if (xVarQ != null) {
                if (xVarQ.v() != (i3 == 1)) {
                    xVarQ = xVarQ.b();
                }
                int i10 = this.f4342f;
                xVarA = (i10 == 5 || i10 == 6) ? xVarQ.a(xVarH) : xVarQ.m(xVarH);
            } else {
                xVarA = null;
            }
        }
        if (xVarA != null) {
            return d(xVarH, xVarA);
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    @Override // Qd.h
    public final x n(SecureRandom secureRandom) {
        BigInteger bigIntegerB;
        BigInteger bigIntegerB2;
        int i3 = i();
        do {
            bigIntegerB = org.bouncycastle.util.b.b(i3, secureRandom);
        } while (bigIntegerB.signum() <= 0);
        x xVarH = h(bigIntegerB);
        do {
            bigIntegerB2 = org.bouncycastle.util.b.b(i3, secureRandom);
        } while (bigIntegerB2.signum() <= 0);
        return xVarH.m(h(bigIntegerB2));
    }

    public final x q(x xVar) {
        x xVarA;
        i iVar = (i) xVar;
        boolean zY = iVar.y();
        if (zY && iVar.z() != 0) {
            return null;
        }
        int i3 = i();
        if ((i3 & 1) != 0) {
            x xVarX = iVar.x();
            if (zY || xVarX.r().a(xVarX).a(xVar).k()) {
                return xVarX;
            }
            return null;
        }
        if (xVar.k()) {
            return xVar;
        }
        x xVarH = h(a.f4323a);
        Random random = new Random();
        do {
            x xVarH2 = h(new BigInteger(i3, random));
            x xVarA2 = xVar;
            xVarA = xVarH;
            for (int i10 = 1; i10 < i3; i10++) {
                x xVarR = xVarA2.r();
                xVarA = xVarA.r().a(xVarR.m(xVarH2));
                xVarA2 = xVarR.a(xVar);
            }
            if (!xVarA2.k()) {
                return null;
            }
        } while (xVarA.r().a(xVarA).k());
        return xVarA;
    }
}
