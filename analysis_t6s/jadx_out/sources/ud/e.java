package ud;

import java.math.BigInteger;
import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f37882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f37883b;

    public e(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f37882a = bigInteger;
        this.f37883b = bigInteger2;
    }

    public static e h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        e eVar = new e();
        if (abstractC1927wU.size() != 2) {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC1927wU.size());
        }
        Enumeration enumerationW = abstractC1927wU.w();
        eVar.f37882a = C1917l.s(enumerationW.nextElement()).t();
        eVar.f37883b = C1917l.s(enumerationW.nextElement()).t();
        return eVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        c1913h.a(new C1917l(this.f37882a));
        c1913h.a(new C1917l(this.f37883b));
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
