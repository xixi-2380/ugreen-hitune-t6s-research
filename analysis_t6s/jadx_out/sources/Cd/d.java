package Cd;

import p130jd.AbstractC1908c;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.P;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC1908c f740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f741b;

    public d(byte[] bArr, int i3) {
        if (bArr == null) {
            throw new IllegalArgumentException("'seed' cannot be null");
        }
        this.f740a = new P(bArr, 0);
        this.f741b = new C1917l(i3);
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(this.f740a);
        c1913h.a(this.f741b);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
