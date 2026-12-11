package p130jd;

import com.bumptech.glide.e;
import java.io.IOException;
import p082g1.a;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class Q extends AbstractC1924t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1922q f33642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1917l f33643b;
    public AbstractC1924t c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC1924t f33645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f33646f;

    static {
        new C1907b(Q.class, 4);
    }

    public /* synthetic */ Q() {
        this.f33646f = 0;
    }

    public static AbstractC1924t t(AbstractC1927w abstractC1927w, int i3) {
        if (abstractC1927w.size() > i3) {
            return abstractC1927w.v(i3).e();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        Q q3;
        C1922q c1922q;
        C1922q c1922q2;
        if (this == abstractC1924t) {
            return true;
        }
        if (!(abstractC1924t instanceof Q) || ((c1922q = this.f33642a) != (c1922q2 = (q3 = (Q) abstractC1924t).f33642a) && (c1922q == null || c1922q2 == null || !c1922q.equals(c1922q2)))) {
            return false;
        }
        C1917l c1917l = this.f33643b;
        C1917l c1917l2 = q3.f33643b;
        if (c1917l != c1917l2 && (c1917l == null || c1917l2 == null || !c1917l.equals(c1917l2))) {
            return false;
        }
        AbstractC1924t abstractC1924t2 = this.c;
        AbstractC1924t abstractC1924t3 = q3.c;
        return (abstractC1924t2 == abstractC1924t3 || !(abstractC1924t2 == null || abstractC1924t3 == null || !abstractC1924t2.equals(abstractC1924t3))) && this.f33644d == q3.f33644d && this.f33645e.o(q3.f33645e);
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        C1922q c1922q = this.f33642a;
        int iHashCode = c1922q == null ? 0 : c1922q.hashCode();
        C1917l c1917l = this.f33643b;
        int iHashCode2 = iHashCode ^ (c1917l == null ? 0 : c1917l.hashCode());
        AbstractC1924t abstractC1924t = this.c;
        return ((iHashCode2 ^ (abstractC1924t != null ? abstractC1924t.hashCode() : 0)) ^ this.f33644d) ^ this.f33645e.hashCode();
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.s(40, z10);
        s().i(aVar, false);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return true;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return s().n(z10);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        switch (this.f33646f) {
            case 0:
                return this;
            default:
                C1922q c1922q = this.f33642a;
                C1917l c1917l = this.f33643b;
                AbstractC1924t abstractC1924t = this.c;
                int i3 = this.f33644d;
                AbstractC1924t abstractC1924t2 = this.f33645e;
                Q q3 = new Q();
                q3.f33642a = c1922q;
                q3.f33643b = c1917l;
                q3.c = abstractC1924t;
                if (i3 < 0 || i3 > 2) {
                    throw new IllegalArgumentException(B.b(i3, "invalid encoding value: "));
                }
                q3.f33644d = i3;
                if (i3 != 1) {
                    if (i3 == 2 && !AbstractC1908c.class.isInstance(abstractC1924t2)) {
                        throw new IllegalStateException("unexpected object: ".concat(abstractC1924t2.getClass().getName()));
                    }
                } else if (!r.class.isInstance(abstractC1924t2)) {
                    throw new IllegalStateException("unexpected object: ".concat(abstractC1924t2.getClass().getName()));
                }
                q3.f33645e = abstractC1924t2;
                return q3;
        }
    }

    @Override // p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        int i3 = this.f33646f;
        return this;
    }

    public final AbstractC1927w s() {
        switch (this.f33646f) {
            case 0:
                C1913h c1913h = new C1913h(4);
                C1922q c1922q = this.f33642a;
                if (c1922q != null) {
                    c1913h.a(c1922q);
                }
                C1917l c1917l = this.f33643b;
                if (c1917l != null) {
                    c1913h.a(c1917l);
                }
                AbstractC1924t abstractC1924t = this.c;
                if (abstractC1924t != null) {
                    c1913h.a(abstractC1924t.q());
                }
                int i3 = this.f33644d;
                c1913h.a(new K(i3 == 0, i3, this.f33645e, 1));
                b0 b0Var = new b0(c1913h, 0);
                b0Var.f33656d = -1;
                return b0Var;
            default:
                C1913h c1913h2 = new C1913h(4);
                C1922q c1922q2 = this.f33642a;
                if (c1922q2 != null) {
                    c1913h2.a(c1922q2);
                }
                C1917l c1917l2 = this.f33643b;
                if (c1917l2 != null) {
                    c1913h2.a(c1917l2);
                }
                AbstractC1924t abstractC1924t2 = this.c;
                if (abstractC1924t2 != null) {
                    c1913h2.a(abstractC1924t2.r());
                }
                int i10 = this.f33644d;
                c1913h2.a(new K(i10 == 0, i10, this.f33645e, 2));
                b0 b0Var2 = new b0(c1913h2, 1);
                b0Var2.f33656d = -1;
                return b0Var2;
        }
    }

    public Q(AbstractC1927w abstractC1927w, int i3) {
        int i10;
        AbstractC1924t abstractC1924tE;
        this.f33646f = i3;
        AbstractC1924t abstractC1924tT = t(abstractC1927w, 0);
        if (abstractC1924tT instanceof C1922q) {
            this.f33642a = (C1922q) abstractC1924tT;
            abstractC1924tT = t(abstractC1927w, 1);
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (abstractC1924tT instanceof C1917l) {
            this.f33643b = (C1917l) abstractC1924tT;
            i10++;
            abstractC1924tT = t(abstractC1927w, i10);
        }
        if (!(abstractC1924tT instanceof K)) {
            this.c = abstractC1924tT;
            i10++;
            abstractC1924tT = t(abstractC1927w, i10);
        }
        if (abstractC1927w.size() != i10 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(abstractC1924tT instanceof K)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        K k = (K) abstractC1924tT;
        int i11 = k.c;
        if (i11 < 0 || i11 > 2) {
            throw new IllegalArgumentException(B.b(i11, "invalid encoding value: "));
        }
        this.f33644d = i11;
        int i12 = k.f33630b;
        if (128 != i12) {
            throw new IllegalArgumentException("invalid tag: " + e.w(i12, i11));
        }
        if (i11 != 0) {
            if (i11 == 1) {
                abstractC1924tE = (r) r.f33693b.c1(k, false);
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException("invalid tag: " + e.w(i12, i11));
                }
                abstractC1924tE = (AbstractC1908c) AbstractC1908c.f33657b.c1(k, false);
            }
        } else {
            if (!k.w()) {
                throw new IllegalStateException("object implicit - explicit expected.");
            }
            InterfaceC1912g interfaceC1912g = k.f33631d;
            abstractC1924tE = (interfaceC1912g instanceof AbstractC1919n ? (AbstractC1919n) interfaceC1912g : interfaceC1912g.e()).e();
        }
        this.f33645e = abstractC1924tE;
    }
}
