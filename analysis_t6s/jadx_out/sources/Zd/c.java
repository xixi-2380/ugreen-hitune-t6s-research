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
public final class c extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6845b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f6846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f6848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f6849g;

    public static c h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        c cVar = new c();
        cVar.f6844a = ((C1917l) abstractC1927wU.v(0)).y();
        cVar.f6845b = ((C1917l) abstractC1927wU.v(1)).y();
        cVar.c = ((r) abstractC1927wU.v(2)).f33694a;
        cVar.f6846d = ((r) abstractC1927wU.v(3)).f33694a;
        cVar.f6848f = ((r) abstractC1927wU.v(4)).f33694a;
        cVar.f6849g = ((r) abstractC1927wU.v(5)).f33694a;
        cVar.f6847e = ((r) abstractC1927wU.v(6)).f33694a;
        return cVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(new C1917l(this.f6844a));
        c1913h.a(new C1917l(this.f6845b));
        c1913h.a(new Y(this.c));
        c1913h.a(new Y(this.f6846d));
        c1913h.a(new Y(this.f6848f));
        c1913h.a(new Y(this.f6849g));
        c1913h.a(new Y(this.f6847e));
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
