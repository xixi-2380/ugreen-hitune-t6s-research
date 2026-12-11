package p130jd;

import Ac.c;
import com.bumptech.glide.e;
import java.io.IOException;
import java.util.Arrays;
import p082g1.a;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class K extends AbstractC1924t implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33630b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC1912g f33631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33632e;

    public K(int i3, int i10, int i11, InterfaceC1912g interfaceC1912g) {
        if (interfaceC1912g == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i10 == 0 || (i10 & 192) != i10) {
            throw new IllegalArgumentException(B.b(i10, "invalid tag class: "));
        }
        this.f33629a = interfaceC1912g instanceof InterfaceC1911f ? 1 : i3;
        this.f33630b = i10;
        this.c = i11;
        this.f33631d = interfaceC1912g;
    }

    public static AbstractC1924t s(int i3, int i10, C1913h c1913h) {
        int i11;
        K k;
        if (c1913h.f33670b == 1) {
            i11 = i3;
            k = new K(3, i11, i10, c1913h.c(0), 2);
        } else {
            i11 = i3;
            k = new K(4, i3, i10, l0.a(c1913h), 2);
        }
        return i11 != 64 ? k : new i0(k);
    }

    public static K u(InterfaceC1912g interfaceC1912g) {
        if (interfaceC1912g == null || (interfaceC1912g instanceof K)) {
            return (K) interfaceC1912g;
        }
        AbstractC1924t abstractC1924tE = interfaceC1912g.e();
        if (abstractC1924tE instanceof K) {
            return (K) abstractC1924tE;
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(interfaceC1912g.getClass().getName()));
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof AbstractC1906a) {
            return abstractC1924t.o(this);
        }
        if (!(abstractC1924t instanceof K)) {
            return false;
        }
        K k = (K) abstractC1924t;
        if (this.c != k.c || this.f33630b != k.f33630b) {
            return false;
        }
        if (this.f33629a != k.f33629a && w() != k.w()) {
            return false;
        }
        AbstractC1924t abstractC1924tE = this.f33631d.e();
        AbstractC1924t abstractC1924tE2 = k.f33631d.e();
        if (abstractC1924tE == abstractC1924tE2) {
            return true;
        }
        if (w()) {
            return abstractC1924tE.h(abstractC1924tE2);
        }
        try {
            return Arrays.equals(getEncoded(), k.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return (((this.f33630b * 7919) ^ this.c) ^ (w() ? 15 : 240)) ^ this.f33631d.e().hashCode();
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        switch (this.f33632e) {
            case 0:
                AbstractC1924t abstractC1924tE = this.f33631d.e();
                boolean zW = w();
                if (z10) {
                    int i3 = this.f33630b;
                    if (zW || abstractC1924tE.j()) {
                        i3 |= 32;
                    }
                    aVar.r(i3, this.c);
                }
                if (!zW) {
                    abstractC1924tE.i(aVar, false);
                } else {
                    aVar.k(128);
                    abstractC1924tE.i(aVar, true);
                    aVar.k(0);
                    aVar.k(0);
                }
                break;
            case 1:
                AbstractC1924t abstractC1924tQ = this.f33631d.e().q();
                boolean zW2 = w();
                if (z10) {
                    int i10 = this.f33630b;
                    if (zW2 || abstractC1924tQ.j()) {
                        i10 |= 32;
                    }
                    aVar.r(i10, this.c);
                }
                if (zW2) {
                    aVar.n(abstractC1924tQ.n(true));
                }
                abstractC1924tQ.i(aVar.f(), zW2);
                break;
            default:
                AbstractC1924t abstractC1924tR = this.f33631d.e().r();
                boolean zW3 = w();
                if (z10) {
                    int i11 = this.f33630b;
                    if (zW3 || abstractC1924tR.j()) {
                        i11 |= 32;
                    }
                    aVar.r(i11, this.c);
                }
                if (zW3) {
                    aVar.n(abstractC1924tR.n(true));
                }
                abstractC1924tR.i(aVar.g(), zW3);
                break;
        }
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        switch (this.f33632e) {
            case 0:
                return w() || this.f33631d.e().j();
            case 1:
                return w() || this.f33631d.e().q().j();
            default:
                return w() || this.f33631d.e().r().j();
        }
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        switch (this.f33632e) {
            case 0:
                AbstractC1924t abstractC1924tE = this.f33631d.e();
                boolean zW = w();
                int iN = abstractC1924tE.n(zW);
                if (zW) {
                    iN += 3;
                }
                return iN + (z10 ? a.j(this.c) : 0);
            case 1:
                AbstractC1924t abstractC1924tQ = this.f33631d.e().q();
                boolean zW2 = w();
                int iN2 = abstractC1924tQ.n(zW2);
                if (zW2) {
                    iN2 += a.h(iN2);
                }
                return iN2 + (z10 ? a.j(this.c) : 0);
            default:
                AbstractC1924t abstractC1924tR = this.f33631d.e().r();
                boolean zW3 = w();
                int iN3 = abstractC1924tR.n(zW3);
                if (zW3) {
                    iN3 += a.h(iN3);
                }
                return iN3 + (z10 ? a.j(this.c) : 0);
        }
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        switch (this.f33632e) {
            case 1:
                return this;
            default:
                return new K(this.f33629a, this.f33630b, this.c, this.f33631d, 1);
        }
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        switch (this.f33632e) {
            case 1:
            case 2:
                return this;
            default:
                return new K(this.f33629a, this.f33630b, this.c, this.f33631d, 2);
        }
    }

    public final AbstractC1924t t(boolean z10, c cVar) {
        AbstractC1927w h10;
        InterfaceC1912g interfaceC1912g = this.f33631d;
        if (z10) {
            if (!w()) {
                throw new IllegalStateException("object explicit - implicit expected.");
            }
            AbstractC1924t abstractC1924tE = interfaceC1912g.e();
            cVar.W0(abstractC1924tE);
            return abstractC1924tE;
        }
        int i3 = this.f33629a;
        if (1 == i3) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        AbstractC1924t abstractC1924tE2 = interfaceC1912g.e();
        if (i3 != 3) {
            if (i3 == 4) {
                return abstractC1924tE2 instanceof AbstractC1927w ? cVar.Z0((AbstractC1927w) abstractC1924tE2) : cVar.a1((Y) abstractC1924tE2);
            }
            cVar.W0(abstractC1924tE2);
            return abstractC1924tE2;
        }
        switch (this.f33632e) {
            case 0:
                h10 = new H(abstractC1924tE2);
                break;
            case 1:
                b0 b0Var = new b0(abstractC1924tE2, 0);
                b0Var.f33656d = -1;
                h10 = b0Var;
                break;
            default:
                b0 b0Var2 = new b0(abstractC1924tE2, 1);
                b0Var2.f33656d = -1;
                h10 = b0Var2;
                break;
        }
        return cVar.Z0(h10);
    }

    public final String toString() {
        return e.w(this.f33630b, this.c) + this.f33631d;
    }

    public final AbstractC1924t v() {
        if (128 == this.f33630b) {
            return this.f33631d.e();
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public final boolean w() {
        int i3 = this.f33629a;
        return i3 == 1 || i3 == 3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i3, int i10, int i11, InterfaceC1912g interfaceC1912g, int i12) {
        this(i3, i10, i11, interfaceC1912g);
        this.f33632e = i12;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K(boolean z10, int i3, InterfaceC1912g interfaceC1912g, int i10) {
        this(z10 ? 1 : 2, 128, i3, interfaceC1912g);
        this.f33632e = i10;
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        return this;
    }
}
