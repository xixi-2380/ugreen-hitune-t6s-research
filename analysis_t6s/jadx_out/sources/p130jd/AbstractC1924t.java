package p130jd;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p082g1.a;

/* JADX INFO: renamed from: jd.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1924t extends AbstractC1919n {
    public static AbstractC1924t p(byte[] bArr) throws IOException {
        C1916k c1916k = new C1916k(bArr);
        try {
            AbstractC1924t abstractC1924tM = c1916k.m();
            if (c1916k.available() == 0) {
                return abstractC1924tM;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // p130jd.AbstractC1919n
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC1912g) && h(((InterfaceC1912g) obj).e());
    }

    public abstract boolean h(AbstractC1924t abstractC1924t);

    @Override // p130jd.AbstractC1919n
    public abstract int hashCode();

    public abstract void i(a aVar, boolean z10);

    public abstract boolean j();

    public final void k(ByteArrayOutputStream byteArrayOutputStream) {
        new Z(byteArrayOutputStream, 10).t(this);
    }

    public abstract int n(boolean z10);

    public final boolean o(AbstractC1924t abstractC1924t) {
        return this == abstractC1924t || h(abstractC1924t);
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this;
    }

    public AbstractC1924t q() {
        return this;
    }

    public AbstractC1924t r() {
        return this;
    }
}
