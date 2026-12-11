package Bd;

import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.P;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P f501b;

    public g(a aVar, AbstractC1919n abstractC1919n) {
        this.f501b = new P(abstractC1919n.e().g(), 0);
        this.f500a = aVar;
    }

    public static g h(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(obj);
        g gVar = new g();
        if (abstractC1927wU.size() != 2) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC1927wU.size());
        }
        Enumeration enumerationW = abstractC1927wU.w();
        gVar.f500a = a.h(enumerationW.nextElement());
        gVar.f501b = P.w(enumerationW.nextElement());
        return gVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(this.f500a);
        c1913h.a(this.f501b);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public final AbstractC1924t i() {
        return AbstractC1924t.p(this.f501b.v());
    }

    public g(a aVar, byte[] bArr) {
        this.f501b = new P(bArr, 0);
        this.f500a = aVar;
    }
}
