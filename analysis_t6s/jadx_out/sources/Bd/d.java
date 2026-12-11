package Bd;

import java.math.BigInteger;
import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f495b;
    public C1917l c;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f494a = new C1917l(bigInteger);
        this.f495b = new C1917l(bigInteger2);
        this.c = new C1917l(bigInteger3);
    }

    public static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(obj);
        d dVar = new d();
        if (abstractC1927wU.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC1927wU.size());
        }
        Enumeration enumerationW = abstractC1927wU.w();
        dVar.f494a = C1917l.s(enumerationW.nextElement());
        dVar.f495b = C1917l.s(enumerationW.nextElement());
        dVar.c = C1917l.s(enumerationW.nextElement());
        return dVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(3);
        c1913h.a(this.f494a);
        c1913h.a(this.f495b);
        c1913h.a(this.c);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
