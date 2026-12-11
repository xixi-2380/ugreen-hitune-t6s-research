package yd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39412b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39413d;

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        int i3 = this.f39412b;
        C1913h c1913h = new C1913h(2);
        c1913h.a(new C1917l(this.f39411a));
        int i10 = this.c;
        if (i10 == 0) {
            c1913h.a(new C1917l(i3));
        } else {
            C1913h c1913h2 = new C1913h(3);
            c1913h2.a(new C1917l(i3));
            c1913h2.a(new C1917l(i10));
            c1913h2.a(new C1917l(this.f39413d));
            b0 b0Var = new b0(c1913h2, 0);
            b0Var.f33656d = -1;
            c1913h.a(b0Var);
        }
        b0 b0Var2 = new b0(c1913h, 0);
        b0Var2.f33656d = -1;
        return b0Var2;
    }
}
