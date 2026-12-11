package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1917l f6872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bd.a f6873b;

    public h(Bd.a aVar) {
        this.f6872a = new C1917l(0L);
        this.f6873b = aVar;
    }

    public static final h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(AbstractC1927w.u(obj));
        }
        return null;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(this.f6872a);
        c1913h.a(this.f6873b);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public h(AbstractC1927w abstractC1927w) {
        this.f6872a = C1917l.s(abstractC1927w.v(0));
        this.f6873b = Bd.a.h(abstractC1927w.v(1));
    }
}
