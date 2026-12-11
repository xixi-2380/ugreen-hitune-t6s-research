package p130jd;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.util.c;
import p082g1.a;

/* JADX INFO: renamed from: jd.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1919n implements InterfaceC1912g, c {
    @Override // p130jd.InterfaceC1912g
    public abstract AbstractC1924t e();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterfaceC1912g) {
            return e().o(((InterfaceC1912g) obj).e());
        }
        return false;
    }

    public final byte[] g() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        e().k(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.bouncycastle.util.c
    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AbstractC1924t abstractC1924tE = e();
        abstractC1924tE.getClass();
        abstractC1924tE.i(new a(byteArrayOutputStream, 10), true);
        return byteArrayOutputStream.toByteArray();
    }

    public String getName() {
        return toString();
    }

    public int hashCode() {
        return e().hashCode();
    }
}
