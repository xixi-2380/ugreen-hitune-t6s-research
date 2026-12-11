package p130jd;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import p082g1.a;

/* JADX INFO: loaded from: classes5.dex */
public class V extends AbstractC1924t implements InterfaceC1929y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1907b f33649b = new C1907b(V.class, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33650a;

    public V(String str) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f33650a = h.b(str);
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        return h.a(this.f33650a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof V) {
            return Arrays.equals(this.f33650a, ((V) abstractC1924t).f33650a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33650a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(22, this.f33650a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33650a.length, z10);
    }

    public String toString() {
        return h.a(this.f33650a);
    }

    public V(byte[] bArr) {
        this.f33650a = bArr;
    }
}
