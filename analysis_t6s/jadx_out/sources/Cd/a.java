package Cd;

import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.P;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f731b;
    public C1917l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1917l f732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f733e;

    /* JADX WARN: Multi-variable type inference failed */
    public static a h(AbstractC1927w abstractC1927w) {
        if (abstractC1927w == 0) {
            return (a) abstractC1927w;
        }
        a aVar = new a();
        if (abstractC1927w.size() < 3 || abstractC1927w.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC1927w.size());
        }
        Enumeration enumerationW = abstractC1927w.w();
        aVar.f730a = C1917l.s(enumerationW.nextElement());
        aVar.f731b = C1917l.s(enumerationW.nextElement());
        aVar.c = C1917l.s(enumerationW.nextElement());
        b bVar = null;
        InterfaceC1912g interfaceC1912g = enumerationW.hasMoreElements() ? (InterfaceC1912g) enumerationW.nextElement() : null;
        if (interfaceC1912g != null && (interfaceC1912g instanceof C1917l)) {
            aVar.f732d = C1917l.s(interfaceC1912g);
            interfaceC1912g = enumerationW.hasMoreElements() ? (InterfaceC1912g) enumerationW.nextElement() : null;
        }
        if (interfaceC1912g != null) {
            AbstractC1924t abstractC1924tE = interfaceC1912g.e();
            if (abstractC1924tE != null) {
                AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924tE);
                bVar = new b();
                if (abstractC1927wU.size() != 2) {
                    throw new IllegalArgumentException("Bad sequence size: " + abstractC1927wU.size());
                }
                bVar.f734a = P.w(abstractC1927wU.v(0));
                bVar.f735b = C1917l.s(abstractC1927wU.v(1));
            }
            aVar.f733e = bVar;
        }
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(5);
        c1913h.a(this.f730a);
        c1913h.a(this.f731b);
        c1913h.a(this.c);
        C1917l c1917l = this.f732d;
        if (c1917l != null) {
            c1913h.a(c1917l);
        }
        b bVar = this.f733e;
        if (bVar != null) {
            c1913h.a(bVar);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
