package Cd;

import java.math.BigInteger;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.P;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends AbstractC1919n implements m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f748g = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Qd.h f750b;
    public k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f753f;

    public i(Qd.h hVar, k kVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f750b = hVar;
        this.c = kVar;
        this.f751d = bigInteger;
        this.f752e = bigInteger2;
        this.f753f = org.bouncycastle.util.d.b(bArr);
        Xd.a aVar = hVar.f4338a;
        if (aVar.a() == 1) {
            BigInteger bigIntegerB = aVar.b();
            l lVar = new l();
            lVar.f757a = m.f784w0;
            lVar.f758b = new C1917l(bigIntegerB);
            this.f749a = lVar;
            return;
        }
        Xd.a aVar2 = hVar.f4338a;
        if (aVar2.a() <= 1 || !aVar2.b().equals(Qd.a.c) || !(aVar2 instanceof Xd.d)) {
            throw new IllegalArgumentException("'curve' is of an unsupported type");
        }
        int[] iArr = ((Xd.d) aVar).f5773b.f5771a;
        int[] iArr2 = iArr == null ? null : (int[]) iArr.clone();
        if (iArr2.length == 3) {
            this.f749a = new l(iArr2[2], iArr2[1], 0, 0);
        } else {
            if (iArr2.length != 5) {
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
            this.f749a = new l(iArr2[4], iArr2[1], iArr2[2], iArr2[3]);
        }
    }

    public static i h(AbstractC1924t abstractC1924t) {
        l lVar;
        int iY;
        int i3;
        int iY2;
        Qd.h fVar;
        AbstractC1927w abstractC1927w;
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        i iVar = new i();
        if (!(abstractC1927wU.v(0) instanceof C1917l) || !((C1917l) abstractC1927wU.v(0)).v(1)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        BigInteger bigIntegerU = ((C1917l) abstractC1927wU.v(4)).u();
        iVar.f751d = bigIntegerU;
        if (abstractC1927wU.size() == 6) {
            iVar.f752e = ((C1917l) abstractC1927wU.v(5)).u();
        }
        InterfaceC1912g interfaceC1912gV = abstractC1927wU.v(1);
        if (interfaceC1912gV instanceof l) {
            lVar = (l) interfaceC1912gV;
        } else if (interfaceC1912gV != null) {
            AbstractC1927w abstractC1927wU2 = AbstractC1927w.u(interfaceC1912gV);
            l lVar2 = new l();
            lVar2.f757a = C1922q.v(abstractC1927wU2.v(0));
            lVar2.f758b = abstractC1927wU2.v(1).e();
            lVar = lVar2;
        } else {
            lVar = null;
        }
        BigInteger bigInteger = iVar.f752e;
        AbstractC1927w abstractC1927wU3 = AbstractC1927w.u(abstractC1927wU.v(2));
        C1922q c1922q = lVar.f757a;
        AbstractC1924t abstractC1924t2 = lVar.f758b;
        if (c1922q.o(m.f784w0)) {
            fVar = new Qd.g(((C1917l) abstractC1924t2).u(), new BigInteger(1, r.s(abstractC1927wU3.v(0)).f33694a), new BigInteger(1, r.s(abstractC1927wU3.v(1)).f33694a), bigIntegerU, bigInteger);
            abstractC1927w = abstractC1927wU3;
        } else {
            if (!c1922q.o(m.f785x0)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            AbstractC1927w abstractC1927wU4 = AbstractC1927w.u(abstractC1924t2);
            int iY3 = ((C1917l) abstractC1927wU4.v(0)).y();
            C1922q c1922q2 = (C1922q) abstractC1927wU4.v(1);
            if (c1922q2.o(m.f786y0)) {
                i3 = 0;
                iY2 = C1917l.s(abstractC1927wU4.v(2)).y();
                iY = 0;
            } else {
                if (!c1922q2.o(m.f787z0)) {
                    throw new IllegalArgumentException("This type of EC basis is not implemented");
                }
                AbstractC1927w abstractC1927wU5 = AbstractC1927w.u(abstractC1927wU4.v(2));
                int iY4 = C1917l.s(abstractC1927wU5.v(0)).y();
                int iY5 = C1917l.s(abstractC1927wU5.v(1)).y();
                iY = C1917l.s(abstractC1927wU5.v(2)).y();
                i3 = iY5;
                iY2 = iY4;
            }
            abstractC1927w = abstractC1927wU3;
            fVar = new Qd.f(iY3, iY2, i3, iY, new BigInteger(1, r.s(abstractC1927wU3.v(0)).f33694a), new BigInteger(1, r.s(abstractC1927wU3.v(1)).f33694a), bigIntegerU, bigInteger);
        }
        byte[] bArrT = abstractC1927w.size() == 3 ? ((P) abstractC1927w.v(2)).t() : null;
        iVar.f750b = fVar;
        InterfaceC1912g interfaceC1912gV2 = abstractC1927wU.v(3);
        if (interfaceC1912gV2 instanceof k) {
            iVar.c = (k) interfaceC1912gV2;
        } else {
            iVar.c = new k(fVar, ((r) interfaceC1912gV2).f33694a);
        }
        iVar.f753f = org.bouncycastle.util.d.b(bArrT);
        return iVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1922q c1922q;
        C1913h c1913h = new C1913h(6);
        c1913h.a(new C1917l(f748g));
        c1913h.a(this.f749a);
        Qd.h hVar = this.f750b;
        byte[] bArr = this.f753f;
        h hVar2 = new h();
        hVar2.c = null;
        hVar2.f746a = hVar;
        hVar2.f747b = org.bouncycastle.util.d.b(bArr);
        if (hVar.f4338a.a() == 1) {
            c1922q = m.f784w0;
        } else {
            Xd.a aVar = hVar.f4338a;
            if (aVar.a() <= 1 || !aVar.b().equals(Qd.a.c) || !(aVar instanceof Xd.d)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            c1922q = m.f785x0;
        }
        hVar2.c = c1922q;
        c1913h.a(hVar2);
        c1913h.a(this.c);
        c1913h.a(new C1917l(this.f751d));
        BigInteger bigInteger = this.f752e;
        if (bigInteger != null) {
            c1913h.a(new C1917l(bigInteger));
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
