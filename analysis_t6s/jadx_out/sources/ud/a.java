package ud;

import java.math.BigInteger;
import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f37860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f37861b;
    public C1917l c;

    public a(BigInteger bigInteger, BigInteger bigInteger2, int i3) {
        this.f37860a = new C1917l(bigInteger);
        this.f37861b = new C1917l(bigInteger2);
        this.c = i3 != 0 ? new C1917l(i3) : null;
    }

    public static a h(AbstractC1927w abstractC1927w) {
        if (abstractC1927w == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1927w);
        a aVar = new a();
        Enumeration enumerationW = abstractC1927wU.w();
        aVar.f37860a = C1917l.s(enumerationW.nextElement());
        aVar.f37861b = C1917l.s(enumerationW.nextElement());
        if (enumerationW.hasMoreElements()) {
            aVar.c = (C1917l) enumerationW.nextElement();
            return aVar;
        }
        aVar.c = null;
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(3);
        c1913h.a(this.f37860a);
        c1913h.a(this.f37861b);
        if (i() != null) {
            c1913h.a(this.c);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public final BigInteger i() {
        C1917l c1917l = this.c;
        if (c1917l == null) {
            return null;
        }
        return c1917l.t();
    }
}
