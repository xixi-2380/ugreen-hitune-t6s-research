package Cd;

import java.util.Enumeration;
import p130jd.AbstractC1908c;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1917l f736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1917l f737b;
    public final C1917l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1917l f738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f739e;

    public c(AbstractC1927w abstractC1927w) {
        if (abstractC1927w.size() < 3 || abstractC1927w.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC1927w.size());
        }
        Enumeration enumerationW = abstractC1927w.w();
        this.f736a = C1917l.s(enumerationW.nextElement());
        this.f737b = C1917l.s(enumerationW.nextElement());
        this.c = C1917l.s(enumerationW.nextElement());
        d dVar = null;
        InterfaceC1912g interfaceC1912g = enumerationW.hasMoreElements() ? (InterfaceC1912g) enumerationW.nextElement() : null;
        if (interfaceC1912g == null || !(interfaceC1912g instanceof C1917l)) {
            this.f738d = null;
        } else {
            this.f738d = C1917l.s(interfaceC1912g);
            interfaceC1912g = enumerationW.hasMoreElements() ? (InterfaceC1912g) enumerationW.nextElement() : null;
        }
        if (interfaceC1912g == null) {
            this.f739e = null;
            return;
        }
        AbstractC1924t abstractC1924tE = interfaceC1912g.e();
        if (abstractC1924tE != null) {
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924tE);
            dVar = new d();
            if (abstractC1927wU.size() != 2) {
                throw new IllegalArgumentException("Bad sequence size: " + abstractC1927wU.size());
            }
            dVar.f740a = AbstractC1908c.u(abstractC1927wU.v(0));
            dVar.f741b = C1917l.s(abstractC1927wU.v(1));
        }
        this.f739e = dVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(5);
        c1913h.a(this.f736a);
        c1913h.a(this.f737b);
        c1913h.a(this.c);
        C1917l c1917l = this.f738d;
        if (c1917l != null) {
            c1913h.a(c1917l);
        }
        d dVar = this.f739e;
        if (dVar != null) {
            c1913h.a(dVar);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
