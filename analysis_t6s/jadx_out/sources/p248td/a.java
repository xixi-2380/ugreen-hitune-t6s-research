package p248td;

import java.math.BigInteger;
import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f37758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f37759b;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f37758a = new C1917l(bigInteger);
        this.f37759b = new C1917l(bigInteger2);
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(obj);
        a aVar = new a();
        Enumeration enumerationW = abstractC1927wU.w();
        aVar.f37758a = (C1917l) enumerationW.nextElement();
        aVar.f37759b = (C1917l) enumerationW.nextElement();
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(this.f37758a);
        c1913h.a(this.f37759b);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
