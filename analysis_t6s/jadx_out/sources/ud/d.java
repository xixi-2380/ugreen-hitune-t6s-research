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
public final class d extends AbstractC1919n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f37875b;
    public BigInteger c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f37876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f37877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BigInteger f37878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f37879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f37880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f37881i;
    public AbstractC1927w j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f37874a = BigInteger.valueOf(0);

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f37875b = bigInteger;
        this.c = bigInteger2;
        this.f37876d = bigInteger3;
        this.f37877e = bigInteger4;
        this.f37878f = bigInteger5;
        this.f37879g = bigInteger6;
        this.f37880h = bigInteger7;
        this.f37881i = bigInteger8;
    }

    public static d h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        d dVar = new d();
        dVar.j = null;
        Enumeration enumerationW = abstractC1927wU.w();
        C1917l c1917l = (C1917l) enumerationW.nextElement();
        int iY = c1917l.y();
        if (iY < 0 || iY > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        dVar.f37874a = c1917l.u();
        dVar.f37875b = ((C1917l) enumerationW.nextElement()).u();
        dVar.c = ((C1917l) enumerationW.nextElement()).u();
        dVar.f37876d = ((C1917l) enumerationW.nextElement()).u();
        dVar.f37877e = ((C1917l) enumerationW.nextElement()).u();
        dVar.f37878f = ((C1917l) enumerationW.nextElement()).u();
        dVar.f37879g = ((C1917l) enumerationW.nextElement()).u();
        dVar.f37880h = ((C1917l) enumerationW.nextElement()).u();
        dVar.f37881i = ((C1917l) enumerationW.nextElement()).u();
        if (enumerationW.hasMoreElements()) {
            dVar.j = (AbstractC1927w) enumerationW.nextElement();
        }
        return dVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(10);
        c1913h.a(new C1917l(this.f37874a));
        c1913h.a(new C1917l(this.f37875b));
        c1913h.a(new C1917l(this.c));
        c1913h.a(new C1917l(this.f37876d));
        c1913h.a(new C1917l(this.f37877e));
        c1913h.a(new C1917l(this.f37878f));
        c1913h.a(new C1917l(this.f37879g));
        c1913h.a(new C1917l(this.f37880h));
        c1913h.a(new C1917l(this.f37881i));
        AbstractC1927w abstractC1927w = this.j;
        if (abstractC1927w != null) {
            c1913h.a(abstractC1927w);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
