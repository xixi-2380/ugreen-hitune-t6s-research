package Qd;

import Td.C0273y;

/* JADX INFO: loaded from: classes5.dex */
public abstract class i extends x {
    @Override // Qd.x
    public x u(x xVar) {
        return a(xVar);
    }

    public x x() {
        int iG = g();
        if ((iG & 1) == 0) {
            throw new IllegalStateException("Half-trace only defined for odd m");
        }
        int i3 = (iG + 1) >>> 1;
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i3);
        x xVarA = this;
        int i10 = 1;
        while (iNumberOfLeadingZeros > 0) {
            xVarA = xVarA.t(i10 << 1).a(xVarA);
            iNumberOfLeadingZeros--;
            i10 = i3 >>> iNumberOfLeadingZeros;
            if ((i10 & 1) != 0) {
                xVarA = xVarA.t(2).a(this);
            }
        }
        return xVarA;
    }

    public boolean y() {
        return this instanceof C0273y;
    }

    public int z() {
        int iG = g();
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(iG);
        x xVarA = this;
        int i3 = 1;
        while (iNumberOfLeadingZeros > 0) {
            xVarA = xVarA.t(i3).a(xVarA);
            iNumberOfLeadingZeros--;
            i3 = iG >>> iNumberOfLeadingZeros;
            if ((i3 & 1) != 0) {
                xVarA = xVarA.r().a(this);
            }
        }
        if (xVarA.k()) {
            return 0;
        }
        if (xVarA.j()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }
}
