package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1917l f6876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6877b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bd.a f6878d;

    public j(int i3, int i10, Bd.a aVar) {
        this.f6876a = new C1917l(0L);
        this.f6877b = i3;
        this.c = i10;
        this.f6878d = aVar;
    }

    public static j h(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(AbstractC1927w.u(obj));
        }
        return null;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(this.f6876a);
        c1913h.a(new C1917l(this.f6877b));
        c1913h.a(new C1917l(this.c));
        c1913h.a(this.f6878d);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public j(AbstractC1927w abstractC1927w) {
        this.f6876a = C1917l.s(abstractC1927w.v(0));
        this.f6877b = C1917l.s(abstractC1927w.v(1)).y();
        this.c = C1917l.s(abstractC1927w.v(2)).y();
        this.f6878d = Bd.a.h(abstractC1927w.v(3));
    }
}
