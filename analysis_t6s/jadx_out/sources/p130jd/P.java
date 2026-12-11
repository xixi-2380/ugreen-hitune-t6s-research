package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public class P extends AbstractC1908c {
    public static P w(Object obj) {
        if (obj == null || (obj instanceof P)) {
            return (P) obj;
        }
        if (obj instanceof AbstractC1908c) {
            return (P) ((AbstractC1908c) obj).q();
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        try {
            return (P) ((AbstractC1908c) AbstractC1924t.p((byte[]) obj)).q();
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        byte[] bArr = this.f33658a;
        int i3 = bArr[0] & 255;
        int length = bArr.length;
        int i10 = length - 1;
        byte b10 = bArr[i10];
        byte b11 = (byte) ((255 << i3) & b10);
        if (b10 == b11) {
            aVar.p(3, bArr, z10);
            return;
        }
        aVar.s(3, z10);
        aVar.n(length);
        aVar.m(bArr, 0, i10);
        aVar.k(b11);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33658a.length, z10);
    }

    @Override // p130jd.AbstractC1908c, p130jd.AbstractC1924t
    public final AbstractC1924t q() {
        return this;
    }

    @Override // p130jd.AbstractC1908c, p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        return this;
    }
}
