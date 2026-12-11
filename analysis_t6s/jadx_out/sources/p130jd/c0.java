package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends AbstractC1928x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33660e;

    public c0(int i3) {
        this.f33659d = i3;
        switch (i3) {
            case 1:
                break;
            default:
                this.f33660e = -1;
                break;
        }
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        switch (this.f33659d) {
            case 0:
                aVar.s(49, z10);
                Z zF = aVar.f();
                InterfaceC1912g[] interfaceC1912gArr = this.f33710a;
                int length = interfaceC1912gArr.length;
                int i3 = 0;
                if (this.f33660e >= 0 || length > 16) {
                    aVar.n(w());
                    while (i3 < length) {
                        interfaceC1912gArr[i3].e().q().i(zF, true);
                        i3++;
                    }
                } else {
                    AbstractC1924t[] abstractC1924tArr = new AbstractC1924t[length];
                    int iN = 0;
                    for (int i10 = 0; i10 < length; i10++) {
                        AbstractC1924t abstractC1924tQ = interfaceC1912gArr[i10].e().q();
                        abstractC1924tArr[i10] = abstractC1924tQ;
                        iN += abstractC1924tQ.n(true);
                    }
                    this.f33660e = iN;
                    aVar.n(iN);
                    while (i3 < length) {
                        abstractC1924tArr[i3].i(zF, true);
                        i3++;
                    }
                }
                break;
            default:
                aVar.s(49, z10);
                m0 m0VarG = aVar.g();
                InterfaceC1912g[] interfaceC1912gArr2 = this.f33710a;
                int length2 = interfaceC1912gArr2.length;
                int i11 = 0;
                if (this.f33660e >= 0 || length2 > 16) {
                    aVar.n(x());
                    while (i11 < length2) {
                        m0VarG.t(interfaceC1912gArr2[i11].e());
                        i11++;
                    }
                } else {
                    AbstractC1924t[] abstractC1924tArr2 = new AbstractC1924t[length2];
                    int iN2 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        AbstractC1924t abstractC1924tR = interfaceC1912gArr2[i12].e().r();
                        abstractC1924tArr2[i12] = abstractC1924tR;
                        iN2 += abstractC1924tR.n(true);
                    }
                    this.f33660e = iN2;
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
        switch (this.f33659d) {
            case 0:
                return a.i(w(), z10);
            default:
                return a.i(x(), z10);
        }
    }

    @Override // p130jd.AbstractC1928x, p130jd.AbstractC1924t
    public AbstractC1924t q() {
        switch (this.f33659d) {
            case 0:
                return this.f33711b ? this : super.q();
            default:
                return super.q();
        }
    }

    @Override // p130jd.AbstractC1928x, p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        int i3 = this.f33659d;
        return this;
    }

    public int w() {
        if (this.f33660e < 0) {
            int iN = 0;
            for (InterfaceC1912g interfaceC1912g : this.f33710a) {
                iN += interfaceC1912g.e().q().n(true);
            }
            this.f33660e = iN;
        }
        return this.f33660e;
    }

    public int x() {
        if (this.f33660e < 0) {
            int iN = 0;
            for (InterfaceC1912g interfaceC1912g : this.f33710a) {
                iN += interfaceC1912g.e().r().n(true);
            }
            this.f33660e = iN;
        }
        return this.f33660e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(int i3, boolean z10, InterfaceC1912g[] interfaceC1912gArr) {
        super(z10, interfaceC1912gArr);
        this.f33659d = i3;
        switch (i3) {
            case 1:
                super(z10, interfaceC1912gArr);
                this.f33660e = -1;
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(C1913h c1913h, boolean z10, int i3) {
        super(c1913h, z10);
        this.f33659d = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(b0 b0Var) {
        super(b0Var);
        this.f33659d = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(InterfaceC1912g[] interfaceC1912gArr) {
        super(interfaceC1912gArr);
        this.f33659d = 0;
    }
}
