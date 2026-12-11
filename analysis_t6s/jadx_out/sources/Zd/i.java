package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1917l f6874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6875b;
    public final Bd.a c;

    public i(int i3, Bd.a aVar) {
        this.f6874a = new C1917l(0L);
        this.f6875b = i3;
        this.c = aVar;
    }

    public static i h(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(AbstractC1927w.u(obj));
        }
        return null;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(this.f6874a);
        c1913h.a(new C1917l(this.f6875b));
        c1913h.a(this.c);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public i(AbstractC1927w abstractC1927w) {
        this.f6874a = C1917l.s(abstractC1927w.v(0));
        this.f6875b = C1917l.s(abstractC1927w.v(1)).y();
        this.c = Bd.a.h(abstractC1927w.v(2));
    }
}
