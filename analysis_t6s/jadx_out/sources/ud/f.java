package ud;

import Zd.l;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.H;
import p130jd.K;
import p130jd.c0;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends AbstractC1919n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f37884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0 f37885b;
    public l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c0 f37886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f37887e;

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(6);
        c1913h.a(this.f37884a);
        c1913h.a(this.f37885b);
        c1913h.a(this.c);
        c1913h.a(new K(2, 128, 0, this.f37886d, 1));
        c1913h.a(this.f37887e);
        return new H(c1913h);
    }
}
