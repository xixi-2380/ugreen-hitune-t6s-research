package yd;

import java.math.BigInteger;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f39414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f39415b;
    public C1917l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f39416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1917l f39417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f39418f;

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(6);
        BigInteger bigInteger = this.f39414a;
        if (bigInteger.compareTo(BigInteger.valueOf(0L)) != 0) {
            c1913h.a(new K(true, 0, (InterfaceC1912g) new C1917l(bigInteger), 1));
        }
        c1913h.a(this.f39415b);
        c1913h.a(this.c);
        c1913h.a(this.f39416d);
        c1913h.a(this.f39417e);
        c1913h.a(this.f39418f);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
