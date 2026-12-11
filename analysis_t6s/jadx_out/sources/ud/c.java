package ud;

import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.AbstractC1928x;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.K;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1917l f37870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bd.a f37871b;
    public r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC1928x f37872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P f37873e;

    public c(Bd.a aVar, AbstractC1919n abstractC1919n, AbstractC1928x abstractC1928x, byte[] bArr) {
        this.f37870a = new C1917l(bArr != null ? org.bouncycastle.util.b.f36691b : org.bouncycastle.util.b.f36690a);
        this.f37871b = aVar;
        this.c = new Y(abstractC1919n.e().g());
        this.f37872d = abstractC1928x;
        this.f37873e = bArr == null ? null : new P(bArr, 0);
    }

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(obj);
        c cVar = new c();
        Enumeration enumerationW = abstractC1927wU.w();
        C1917l c1917lS = C1917l.s(enumerationW.nextElement());
        cVar.f37870a = c1917lS;
        int iY = c1917lS.y();
        if (iY < 0 || iY > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        cVar.f37871b = Bd.a.h(enumerationW.nextElement());
        cVar.c = r.s(enumerationW.nextElement());
        int i3 = -1;
        while (enumerationW.hasMoreElements()) {
            K k = (K) enumerationW.nextElement();
            int i10 = k.c;
            if (i10 <= i3) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (i10 == 0) {
                cVar.f37872d = (AbstractC1928x) AbstractC1928x.c.c1(k, false);
            } else {
                if (i10 != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iY < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                AbstractC1924t abstractC1924tV = k.v();
                cVar.f37873e = abstractC1924tV instanceof P ? P.w(abstractC1924tV) : new P(r.s(abstractC1924tV).f33694a, true);
            }
            i3 = i10;
        }
        return cVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(5);
        c1913h.a(this.f37870a);
        c1913h.a(this.f37871b);
        c1913h.a(this.c);
        AbstractC1928x abstractC1928x = this.f37872d;
        int i3 = 2;
        int i10 = 128;
        if (abstractC1928x != null) {
            c1913h.a(new K(i3, i10, 0, abstractC1928x, 1));
        }
        P p3 = this.f37873e;
        if (p3 != null) {
            c1913h.a(new K(i3, i10, 1, p3, 1));
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public final AbstractC1924t i() {
        return AbstractC1924t.p(this.c.f33694a);
    }
}
