package Cd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends AbstractC1919n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1922q f757a = m.f785x0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC1924t f758b;

    public l(int i3, int i10, int i11, int i12) {
        C1913h c1913h = new C1913h(3);
        c1913h.a(new C1917l(i3));
        if (i11 == 0) {
            if (i12 != 0) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            c1913h.a(m.f786y0);
            c1913h.a(new C1917l(i10));
        } else {
            if (i11 <= i10 || i12 <= i11) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            c1913h.a(m.f787z0);
            C1913h c1913h2 = new C1913h(3);
            c1913h2.a(new C1917l(i10));
            c1913h2.a(new C1917l(i11));
            c1913h2.a(new C1917l(i12));
            b0 b0Var = new b0(c1913h2, 0);
            b0Var.f33656d = -1;
            c1913h.a(b0Var);
        }
        b0 b0Var2 = new b0(c1913h, 0);
        b0Var2.f33656d = -1;
        this.f758b = b0Var2;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(this.f757a);
        c1913h.a(this.f758b);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
