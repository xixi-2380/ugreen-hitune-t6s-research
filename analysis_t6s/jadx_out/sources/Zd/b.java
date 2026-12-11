package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6842b;
    public final re.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bd.a f6843d;

    public b(int i3, int i10, re.a aVar, Bd.a aVar2) {
        this.f6841a = i3;
        this.f6842b = i10;
        this.c = new re.a(aVar.a());
        this.f6843d = aVar2;
    }

    public static b h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t != null) {
            return new b(AbstractC1927w.u(abstractC1924t));
        }
        return null;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(new C1917l(this.f6841a));
        c1913h.a(new C1917l(this.f6842b));
        c1913h.a(new Y(this.c.a()));
        c1913h.a(this.f6843d);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public b(AbstractC1927w abstractC1927w) {
        this.f6841a = ((C1917l) abstractC1927w.v(0)).y();
        this.f6842b = ((C1917l) abstractC1927w.v(1)).y();
        this.c = new re.a(((r) abstractC1927w.v(2)).f33694a);
        this.f6843d = Bd.a.h(abstractC1927w.v(3));
    }
}
