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
public final class d extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6851b;
    public final re.a c;

    public d(AbstractC1927w abstractC1927w) {
        this.f6850a = ((C1917l) abstractC1927w.v(0)).y();
        this.f6851b = ((C1917l) abstractC1927w.v(1)).y();
        this.c = new re.a(((r) abstractC1927w.v(2)).f33694a);
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(new C1917l(this.f6850a));
        c1913h.a(new C1917l(this.f6851b));
        c1913h.a(new Y(this.c.a()));
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
