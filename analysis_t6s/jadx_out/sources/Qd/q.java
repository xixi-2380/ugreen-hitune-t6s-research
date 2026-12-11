package Qd;

import io.netty.util.internal.StringUtil;
import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x[] f4352f = new x[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f4354b;
    public final x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x[] f4355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hashtable f4356e = null;

    public q(h hVar, x xVar, x xVar2, x[] xVarArr) {
        this.f4353a = hVar;
        this.f4354b = xVar;
        this.c = xVar2;
        this.f4355d = xVarArr;
    }

    public abstract q a(q qVar);

    public final void b() {
        if (!m()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    public abstract q c();

    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072 A[RETURN] */
    public final boolean d(q qVar) {
        q qVarO;
        if (qVar != null) {
            h hVar = qVar.f4353a;
            h hVar2 = this.f4353a;
            boolean z10 = hVar2 == null;
            boolean z11 = hVar == null;
            boolean zL = l();
            boolean zL2 = qVar.l();
            if (zL || zL2) {
                if (zL && zL2 && (z10 || z11 || hVar2.g(hVar))) {
                    return true;
                }
            } else if (z10 && z11) {
                qVarO = this;
                if (!qVarO.f4354b.equals(qVar.f4354b)) {
                }
            } else if (z10) {
                qVar = qVar.o();
                qVarO = this;
                if (!qVarO.f4354b.equals(qVar.f4354b) && qVarO.i().equals(qVar.i())) {
                    return true;
                }
            } else {
                if (z11) {
                    qVarO = o();
                } else if (hVar2.g(hVar)) {
                    q[] qVarArr = {this, hVar2.k(qVar)};
                    hVar2.l(qVarArr);
                    qVarO = qVarArr[0];
                    qVar = qVarArr[1];
                }
                if (!qVarO.f4354b.equals(qVar.f4354b)) {
                }
            }
        }
        return false;
    }

    public final x e() {
        b();
        return i();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return d((q) obj);
        }
        return false;
    }

    public abstract boolean f();

    public final int g() {
        h hVar = this.f4353a;
        if (hVar == null) {
            return 0;
        }
        return hVar.f4342f;
    }

    public final byte[] h(boolean z10) {
        if (l()) {
            return new byte[1];
        }
        q qVarO = o();
        byte[] bArrF = qVarO.f4354b.f();
        if (z10) {
            byte[] bArr = new byte[bArrF.length + 1];
            bArr[0] = (byte) (qVarO.f() ? 3 : 2);
            System.arraycopy(bArrF, 0, bArr, 1, bArrF.length);
            return bArr;
        }
        byte[] bArrF2 = qVarO.i().f();
        byte[] bArr2 = new byte[bArrF.length + bArrF2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(bArrF, 0, bArr2, 1, bArrF.length);
        System.arraycopy(bArrF2, 0, bArr2, bArrF.length + 1, bArrF2.length);
        return bArr2;
    }

    public final int hashCode() {
        h hVar = this.f4353a;
        int i3 = hVar == null ? 0 : ~hVar.hashCode();
        if (l()) {
            return i3;
        }
        q qVarO = o();
        return (i3 ^ (qVarO.f4354b.hashCode() * 17)) ^ (qVarO.i().hashCode() * 257);
    }

    public x i() {
        return this.c;
    }

    public x j() {
        x[] xVarArr = this.f4355d;
        if (xVarArr.length <= 0) {
            return null;
        }
        return xVarArr[0];
    }

    public final boolean k(boolean z10, boolean z11) {
        if (l()) {
            return true;
        }
        m mVar = new m();
        mVar.c = this;
        mVar.f4347a = z10;
        mVar.f4348b = z11;
        return !((v) this.f4353a.m(this, "bc_validity", mVar)).f4361a;
    }

    public final boolean l() {
        if (this.f4354b == null || this.c == null) {
            return true;
        }
        x[] xVarArr = this.f4355d;
        return xVarArr.length > 0 && xVarArr[0].k();
    }

    public final boolean m() {
        int iG = g();
        return iG == 0 || iG == 5 || l() || this.f4355d[0].j();
    }

    public abstract q n();

    public final q o() {
        int iG;
        if (!l() && (iG = g()) != 0 && iG != 5) {
            x xVarJ = j();
            if (!xVarJ.j()) {
                h hVar = this.f4353a;
                if (hVar == null) {
                    throw new IllegalStateException("Detached points must be in affine coordinates");
                }
                x xVarN = hVar.n(org.bouncycastle.crypto.c.a());
                return p(xVarJ.m(xVarN).i().m(xVarN));
            }
        }
        return this;
    }

    public final q p(x xVar) {
        x xVarM;
        int iG = g();
        x xVar2 = this.c;
        x xVar3 = this.f4354b;
        h hVar = this.f4353a;
        if (iG == 1) {
            xVarM = xVar3.m(xVar);
        } else if (iG == 2 || iG == 3 || iG == 4) {
            x xVarR = xVar.r();
            xVar = xVarR.m(xVar);
            xVarM = xVar3.m(xVarR);
        } else {
            if (iG != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
            xVarM = xVar3.m(xVar);
        }
        return hVar.d(xVarM, xVar2.m(xVar));
    }

    public abstract boolean q();

    public boolean r() {
        BigInteger bigInteger;
        BigInteger bigInteger2 = a.f4324b;
        h hVar = this.f4353a;
        if (!bigInteger2.equals(hVar.f4341e) && (bigInteger = hVar.f4340d) != null) {
            BigInteger bigIntegerAbs = bigInteger.abs();
            q qVarJ = hVar.j();
            int iBitLength = bigIntegerAbs.bitLength();
            if (iBitLength > 0) {
                if (bigIntegerAbs.testBit(0)) {
                    qVarJ = this;
                }
                q qVarU = this;
                for (int i3 = 1; i3 < iBitLength; i3++) {
                    qVarU = qVarU.u();
                    if (bigIntegerAbs.testBit(i3)) {
                        qVarJ = qVarJ.a(qVarU);
                    }
                }
            }
            if (bigInteger.signum() < 0) {
                qVarJ = qVarJ.n();
            }
            if (!qVarJ.l()) {
                return false;
            }
        }
        return true;
    }

    public abstract q s(q qVar);

    public q t(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        q qVarU = this;
        while (true) {
            i3--;
            if (i3 < 0) {
                return qVarU;
            }
            qVarU = qVarU.u();
        }
    }

    public final String toString() {
        if (l()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(this.f4354b);
        stringBuffer.append(StringUtil.COMMA);
        stringBuffer.append(this.c);
        int i3 = 0;
        while (true) {
            x[] xVarArr = this.f4355d;
            if (i3 >= xVarArr.length) {
                stringBuffer.append(')');
                return stringBuffer.toString();
            }
            stringBuffer.append(StringUtil.COMMA);
            stringBuffer.append(xVarArr[i3]);
            i3++;
        }
    }

    public abstract q u();

    public abstract q v(q qVar);
}
