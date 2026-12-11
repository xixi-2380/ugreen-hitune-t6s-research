package Bd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1922q f490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1912g f491b;

    public a(C1922q c1922q) {
        this.f490a = c1922q;
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(obj);
        a aVar = new a();
        if (abstractC1927wU.size() < 1 || abstractC1927wU.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC1927wU.size());
        }
        aVar.f490a = C1922q.v(abstractC1927wU.v(0));
        if (abstractC1927wU.size() == 2) {
            aVar.f491b = abstractC1927wU.v(1);
            return aVar;
        }
        aVar.f491b = null;
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(this.f490a);
        InterfaceC1912g interfaceC1912g = this.f491b;
        if (interfaceC1912g != null) {
            c1913h.a(interfaceC1912g);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public a(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.f490a = c1922q;
        this.f491b = interfaceC1912g;
    }
}
