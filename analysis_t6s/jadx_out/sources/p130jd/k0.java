package p130jd;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1ParsingException;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements InterfaceC1909d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f33677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33678b = 0;

    public k0(p0 p0Var) {
        this.f33677a = p0Var;
    }

    @Override // p130jd.InterfaceC1909d
    public final int b() {
        return this.f33678b;
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        return AbstractC1908c.s(this.f33677a.c());
    }

    @Override // p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        try {
            return d();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    @Override // p130jd.InterfaceC1909d
    public final InputStream f() throws IOException {
        p0 p0Var = this.f33677a;
        int i3 = p0Var.f33689d;
        if (i3 < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int i10 = p0Var.read();
        this.f33678b = i10;
        if (i10 > 0) {
            if (i3 < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (i10 > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
        }
        return p0Var;
    }
}
