package Bd;

import java.io.IOException;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1910e;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1910e f492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f493b;

    public static b h(AbstractC1924t abstractC1924t) {
        C1910e c1910e;
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        b bVar = new b();
        bVar.f492a = C1910e.f33662b;
        bVar.f493b = null;
        if (abstractC1927wU.size() == 0) {
            bVar.f492a = null;
            bVar.f493b = null;
            return bVar;
        }
        if (abstractC1927wU.v(0) instanceof C1910e) {
            Object objV = abstractC1927wU.v(0);
            if (objV == null || (objV instanceof C1910e)) {
                c1910e = (C1910e) objV;
            } else {
                if (!(objV instanceof byte[])) {
                    throw new IllegalArgumentException("illegal object in getInstance: ".concat(objV.getClass().getName()));
                }
                try {
                    AbstractC1924t abstractC1924tP = AbstractC1924t.p((byte[]) objV);
                    if (!C1910e.class.isInstance(abstractC1924tP)) {
                        throw new IllegalStateException("unexpected object: ".concat(abstractC1924tP.getClass().getName()));
                    }
                    c1910e = (C1910e) abstractC1924tP;
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e10.getMessage());
                }
            }
            bVar.f492a = c1910e;
        } else {
            bVar.f492a = null;
            bVar.f493b = C1917l.s(abstractC1927wU.v(0));
        }
        if (abstractC1927wU.size() <= 1) {
            return bVar;
        }
        if (bVar.f492a == null) {
            throw new IllegalArgumentException("wrong sequence in constructor");
        }
        bVar.f493b = C1917l.s(abstractC1927wU.v(1));
        return bVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        C1910e c1910e = this.f492a;
        if (c1910e != null) {
            c1913h.a(c1910e);
        }
        C1917l c1917l = this.f493b;
        if (c1917l != null) {
            c1913h.a(c1917l);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public final boolean i() {
        C1910e c1910e = this.f492a;
        return c1910e != null && c1910e.t();
    }

    public final String toString() {
        C1917l c1917l = this.f493b;
        if (c1917l == null) {
            return "BasicConstraints: isCa(" + i() + ")";
        }
        return "BasicConstraints: isCa(" + i() + "), pathLenConstraint = " + c1917l.u();
    }
}
