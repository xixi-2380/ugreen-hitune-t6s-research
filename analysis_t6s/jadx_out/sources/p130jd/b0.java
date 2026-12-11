package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends AbstractC1927w {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33656d;

    @Override // p130jd.AbstractC1927w
    public final AbstractC1928x A() {
        switch (this.c) {
            case 0:
                break;
        }
        return new c0(1, false, this.f33709a);
    }

    public int B() {
        if (this.f33656d < 0) {
            int length = this.f33709a.length;
            int iN = 0;
            for (int i3 = 0; i3 < length; i3++) {
                iN += this.f33709a[i3].e().q().n(true);
            }
            this.f33656d = iN;
        }
        return this.f33656d;
    }

    public int C() {
        if (this.f33656d < 0) {
            int length = this.f33709a.length;
            int iN = 0;
            for (int i3 = 0; i3 < length; i3++) {
                iN += this.f33709a[i3].e().r().n(true);
            }
            this.f33656d = iN;
        }
        return this.f33656d;
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        switch (this.c) {
            case 0:
                aVar.s(48, z10);
                Z zF = aVar.f();
                int length = this.f33709a.length;
                int i3 = 0;
                if (this.f33656d >= 0 || length > 16) {
                    aVar.n(B());
                    while (i3 < length) {
                        this.f33709a[i3].e().q().i(zF, true);
                        i3++;
                    }
                } else {
                    AbstractC1924t[] abstractC1924tArr = new AbstractC1924t[length];
                    int iN = 0;
                    for (int i10 = 0; i10 < length; i10++) {
                        AbstractC1924t abstractC1924tQ = this.f33709a[i10].e().q();
                        abstractC1924tArr[i10] = abstractC1924tQ;
                        iN += abstractC1924tQ.n(true);
                    }
                    this.f33656d = iN;
                    aVar.n(iN);
                    while (i3 < length) {
                        abstractC1924tArr[i3].i(zF, true);
                        i3++;
                    }
                }
                break;
            default:
                aVar.s(48, z10);
                m0 m0VarG = aVar.g();
                int length2 = this.f33709a.length;
                int i11 = 0;
                if (this.f33656d >= 0 || length2 > 16) {
                    aVar.n(C());
                    while (i11 < length2) {
                        m0VarG.t(this.f33709a[i11].e());
                        i11++;
                    }
                } else {
                    AbstractC1924t[] abstractC1924tArr2 = new AbstractC1924t[length2];
                    int iN2 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        AbstractC1924t abstractC1924tR = this.f33709a[i12].e().r();
                        abstractC1924tArr2[i12] = abstractC1924tR;
                        iN2 += abstractC1924tR.n(true);
                    }
                    this.f33656d = iN2;
                    aVar.n(iN2);
                    while (i11 < length2) {
                        m0VarG.t(abstractC1924tArr2[i11]);
                        i11++;
                    }
                }
                break;
        }
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        switch (this.c) {
            case 0:
                return a.i(B(), z10);
            default:
                return a.i(C(), z10);
        }
    }

    @Override // p130jd.AbstractC1927w, p130jd.AbstractC1924t
    public AbstractC1924t q() {
        switch (this.c) {
            case 0:
                return this;
            default:
                return super.q();
        }
    }

    @Override // p130jd.AbstractC1927w, p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        int i3 = this.c;
        return this;
    }

    @Override // p130jd.AbstractC1927w
    public final AbstractC1908c x() {
        switch (this.c) {
            case 0:
                return new P(C.w(s()), false);
            default:
                return new j0(C.w(s()), false);
        }
    }

    @Override // p130jd.AbstractC1927w
    public final Q y() {
        switch (this.c) {
            case 0:
                return new Q(this, 0);
            default:
                return new Q(this, 1);
        }
    }

    @Override // p130jd.AbstractC1927w
    public final r z() {
        switch (this.c) {
            case 0:
                break;
        }
        return new Y(F.t(t()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(C1913h c1913h, int i3) {
        super(c1913h);
        this.c = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(AbstractC1924t abstractC1924t, int i3) {
        super(abstractC1924t);
        this.c = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(boolean z10, InterfaceC1912g[] interfaceC1912gArr) {
        super(interfaceC1912gArr);
        this.c = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(InterfaceC1912g[] interfaceC1912gArr, int i3) {
        super(interfaceC1912gArr);
        this.c = i3;
        switch (i3) {
            case 1:
                return;
            default:
                if (interfaceC1912gArr != null) {
                    for (InterfaceC1912g interfaceC1912g : interfaceC1912gArr) {
                        if (interfaceC1912g != null) {
                        }
                    }
                    this.f33709a = C1913h.b(interfaceC1912gArr);
                    this.f33656d = -1;
                    return;
                }
                throw new NullPointerException("'elements' cannot be null, or contain null");
        }
    }
}
