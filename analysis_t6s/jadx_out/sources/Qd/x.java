package Qd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class x implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f4364g = {13, 41, 121, 337, 897, 2305};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4365f;

    public /* synthetic */ x(int i3) {
        this.f4365f = i3;
    }

    public static void d(q qVar) {
        h hVar = qVar.f4353a;
        if (hVar == null) {
            return;
        }
        BigInteger bigInteger = hVar.f4340d;
        int i3 = bigInteger == null ? hVar.i() + 1 : bigInteger.bitLength();
        int i10 = 0;
        while (i10 < 6 && i3 >= f4364g[i10]) {
            i10++;
        }
        hVar.m(qVar, "bc_wnaf", new A3.e(Math.min(16, Math.max(2, Math.min(16, i10 + 2)) + 3), 4));
    }

    public abstract x a(x xVar);

    public abstract x b();

    public int c() {
        return w().bitLength();
    }

    public abstract x e(x xVar);

    public byte[] f() {
        return org.bouncycastle.util.b.a(w(), (g() + 7) / 8);
    }

    public abstract int g();

    public abstract int h();

    public abstract x i();

    public boolean j() {
        return c() == 1;
    }

    public boolean k() {
        return w().signum() == 0;
    }

    public abstract q l(int i3);

    public abstract x m(x xVar);

    public x n(x xVar, x xVar2, x xVar3) {
        return m(xVar).u(xVar2.m(xVar3));
    }

    public x o(x xVar, x xVar2, x xVar3) {
        return m(xVar).a(xVar2.m(xVar3));
    }

    public abstract x p();

    public abstract x q();

    public abstract x r();

    public x s(x xVar, x xVar2) {
        return r().a(xVar.m(xVar2));
    }

    public x t(int i3) {
        x xVarR = this;
        for (int i10 = 0; i10 < i3; i10++) {
            xVarR = xVarR.r();
        }
        return xVarR;
    }

    public String toString() {
        switch (this.f4365f) {
            case 2:
                return w().toString(16);
            default:
                return super.toString();
        }
    }

    public abstract x u(x xVar);

    public boolean v() {
        return w().testBit(0);
    }

    public abstract BigInteger w();
}
