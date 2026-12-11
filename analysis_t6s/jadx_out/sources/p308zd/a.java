package p308zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1922q f39640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1912g f39641b;

    public static a h(InterfaceC1912g interfaceC1912g) {
        if (interfaceC1912g instanceof a) {
            return (a) interfaceC1912g;
        }
        if (interfaceC1912g == null) {
            throw new IllegalArgumentException("null value in getInstance()");
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(interfaceC1912g);
        a aVar = new a();
        aVar.f39640a = (C1922q) abstractC1927wU.v(0);
        aVar.f39641b = abstractC1927wU.v(1);
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(this.f39640a);
        c1913h.a(this.f39641b);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
