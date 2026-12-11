package p274wd;

import Cd.g;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.util.b;
import p130jd.AbstractC1908c;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC1927w f38268a;

    public a(int i3, BigInteger bigInteger, AbstractC1908c abstractC1908c, g gVar) {
        byte[] bArrA = b.a(bigInteger, (i3 + 7) / 8);
        C1913h c1913h = new C1913h(4);
        c1913h.a(new C1917l(1L));
        c1913h.a(new Y(bArrA));
        c1913h.a(new K(true, 0, (InterfaceC1912g) gVar, 1));
        if (abstractC1908c != null) {
            c1913h.a(new K(true, 1, (InterfaceC1912g) abstractC1908c, 1));
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        this.f38268a = b0Var;
    }

    public static a h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        a aVar = new a();
        aVar.f38268a = abstractC1927wU;
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this.f38268a;
    }

    public final BigInteger i() {
        return new BigInteger(1, ((r) this.f38268a.v(1)).f33694a);
    }

    public final AbstractC1908c j() {
        AbstractC1924t abstractC1924tT;
        Enumeration enumerationW = this.f38268a.w();
        while (enumerationW.hasMoreElements()) {
            InterfaceC1912g interfaceC1912g = (InterfaceC1912g) enumerationW.nextElement();
            if (interfaceC1912g instanceof K) {
                K k = (K) interfaceC1912g;
                if (k.f33630b == 128 && k.c == 1) {
                    abstractC1924tT = k.t(true, AbstractC1908c.f33657b);
                    return (AbstractC1908c) abstractC1924tT;
                }
            }
        }
        abstractC1924tT = null;
        return (AbstractC1908c) abstractC1924tT;
    }
}
