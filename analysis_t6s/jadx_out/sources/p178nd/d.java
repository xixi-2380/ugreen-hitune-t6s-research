package p178nd;

import java.math.BigInteger;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1917l f36195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1917l f36196b;
    public final C1917l c;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f36195a = new C1917l(bigInteger);
        this.f36196b = new C1917l(bigInteger2);
        this.c = new C1917l(bigInteger3);
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(4);
        c1913h.a(new C1917l(1024));
        c1913h.a(this.f36195a);
        c1913h.a(this.f36196b);
        c1913h.a(this.c);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
