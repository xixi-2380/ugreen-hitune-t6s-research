package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class F extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r[] f33624e;

    public F(byte[] bArr, r[] rVarArr) {
        super(bArr);
        this.f33624e = rVarArr;
        this.f33623d = 1000;
    }

    public static byte[] t(r[] rVarArr) {
        int length = rVarArr.length;
        if (length == 0) {
            return r.c;
        }
        if (length == 1) {
            return rVarArr[0].f33694a;
        }
        int length2 = 0;
        for (r rVar : rVarArr) {
            length2 += rVar.f33694a.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (r rVar2 : rVarArr) {
            byte[] bArr2 = rVar2.f33694a;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        boolean zJ = j();
        byte[] bArr = this.f33694a;
        if (!zJ) {
            int length = bArr.length;
            aVar.s(4, z10);
            aVar.n(length);
            aVar.m(bArr, 0, length);
            return;
        }
        aVar.s(36, z10);
        aVar.k(128);
        r[] rVarArr = this.f33624e;
        if (rVarArr != null) {
            aVar.u(rVarArr);
        } else {
            int i3 = 0;
            while (i3 < bArr.length) {
                int iMin = Math.min(bArr.length - i3, this.f33623d);
                aVar.s(4, true);
                aVar.n(iMin);
                aVar.m(bArr, i3, iMin);
                i3 += iMin;
            }
        }
        aVar.k(0);
        aVar.k(0);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return this.f33624e != null || this.f33694a.length > this.f33623d;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        boolean zJ = j();
        byte[] bArr = this.f33694a;
        if (!zJ) {
            return a.i(bArr.length, z10);
        }
        int iN = z10 ? 4 : 3;
        r[] rVarArr = this.f33624e;
        if (rVarArr != null) {
            for (r rVar : rVarArr) {
                iN += rVar.n(true);
            }
            return iN;
        }
        int length = bArr.length;
        int i3 = this.f33623d;
        int i10 = length / i3;
        int i11 = (a.i(i3, true) * i10) + iN;
        int length2 = bArr.length - (i10 * i3);
        return length2 > 0 ? a.i(length2, true) + i11 : i11;
    }
}
