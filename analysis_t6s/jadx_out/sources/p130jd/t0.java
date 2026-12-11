package p130jd;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import org.bouncycastle.asn1.ASN1ParsingException;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends AbstractC1927w {
    public byte[] c;

    @Override // p130jd.AbstractC1927w
    public final AbstractC1928x A() {
        return ((AbstractC1927w) r()).A();
    }

    public final synchronized void B() {
        if (this.c != null) {
            C1916k c1916k = new C1916k(this.c, 0);
            try {
                C1913h c1913hR = c1916k.r();
                c1916k.close();
                this.f33709a = c1913hR.d();
                this.c = null;
            } catch (IOException e10) {
                throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
            }
        }
    }

    @Override // p130jd.AbstractC1927w, p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        B();
        return super.hashCode();
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        byte[] bArr;
        synchronized (this) {
            bArr = this.c;
        }
        if (bArr != null) {
            aVar.p(48, bArr, z10);
        } else {
            super.r().i(aVar, z10);
        }
    }

    @Override // p130jd.AbstractC1927w, java.lang.Iterable
    public final Iterator iterator() {
        B();
        return super.iterator();
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        byte[] bArr;
        synchronized (this) {
            bArr = this.c;
        }
        return bArr != null ? a.i(bArr.length, z10) : super.r().n(z10);
    }

    @Override // p130jd.AbstractC1927w, p130jd.AbstractC1924t
    public final AbstractC1924t q() {
        B();
        return super.q();
    }

    @Override // p130jd.AbstractC1927w, p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        B();
        return super.r();
    }

    @Override // p130jd.AbstractC1927w
    public final int size() {
        B();
        return this.f33709a.length;
    }

    @Override // p130jd.AbstractC1927w
    public final InterfaceC1912g v(int i3) {
        B();
        return this.f33709a[i3];
    }

    @Override // p130jd.AbstractC1927w
    public final Enumeration w() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.c;
        }
        if (bArr == null) {
            return new C1926v(this);
        }
        s0 s0Var = new s0();
        s0Var.f33698a = new C1916k(bArr, 0);
        s0Var.f33699b = s0Var.a();
        return s0Var;
    }

    @Override // p130jd.AbstractC1927w
    public final AbstractC1908c x() {
        return ((AbstractC1927w) r()).x();
    }

    @Override // p130jd.AbstractC1927w
    public final Q y() {
        return ((AbstractC1927w) r()).y();
    }

    @Override // p130jd.AbstractC1927w
    public final r z() {
        return ((AbstractC1927w) r()).z();
    }
}
