package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class C extends AbstractC1908c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC1908c[] f33619e;

    public C(byte[] bArr, int i3) {
        super(bArr, i3);
        this.f33619e = null;
        this.f33618d = 1000;
    }

    public static byte[] w(AbstractC1908c[] abstractC1908cArr) {
        int length = abstractC1908cArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return abstractC1908cArr[0].f33658a;
        }
        int i3 = length - 1;
        int length2 = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            byte[] bArr = abstractC1908cArr[i10].f33658a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = abstractC1908cArr[i3].f33658a;
        byte b10 = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b10;
        int i11 = 1;
        for (AbstractC1908c abstractC1908c : abstractC1908cArr) {
            byte[] bArr4 = abstractC1908c.f33658a;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i11, length3);
            i11 += length3;
        }
        return bArr3;
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        boolean zJ = j();
        byte[] bArr = this.f33658a;
        if (!zJ) {
            int length = bArr.length;
            aVar.s(3, z10);
            aVar.n(length);
            aVar.m(bArr, 0, length);
            return;
        }
        aVar.s(35, z10);
        aVar.k(128);
        AbstractC1908c[] abstractC1908cArr = this.f33619e;
        if (abstractC1908cArr != null) {
            aVar.u(abstractC1908cArr);
        } else if (bArr.length >= 2) {
            byte b10 = bArr[0];
            int length2 = bArr.length;
            int i3 = length2 - 1;
            int i10 = this.f33618d;
            int i11 = i10 - 1;
            while (i3 > i11) {
                aVar.k(3);
                aVar.n(i10);
                aVar.k(0);
                aVar.m(bArr, length2 - i3, i11);
                i3 -= i11;
            }
            aVar.k(3);
            aVar.n(i3 + 1);
            aVar.k(b10);
            aVar.m(bArr, length2 - i3, i3);
        }
        aVar.k(0);
        aVar.k(0);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return this.f33619e != null || this.f33658a.length > this.f33618d;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        boolean zJ = j();
        byte[] bArr = this.f33658a;
        if (!zJ) {
            return a.i(bArr.length, z10);
        }
        int iN = z10 ? 4 : 3;
        AbstractC1908c[] abstractC1908cArr = this.f33619e;
        if (abstractC1908cArr != null) {
            for (AbstractC1908c abstractC1908c : abstractC1908cArr) {
                iN += abstractC1908c.n(true);
            }
            return iN;
        }
        if (bArr.length < 2) {
            return iN;
        }
        int length = bArr.length - 2;
        int i3 = this.f33618d;
        int i10 = i3 - 1;
        int i11 = length / i10;
        return a.i(bArr.length - (i10 * i11), true) + (a.i(i3, true) * i11) + iN;
    }

    public C(AbstractC1908c[] abstractC1908cArr) {
        super(w(abstractC1908cArr), false);
        this.f33619e = abstractC1908cArr;
        this.f33618d = 1000;
    }
}
