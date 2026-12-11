package p130jd;

import B5.b;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1Exception;
import org.bouncycastle.asn1.ASN1ParsingException;

/* JADX INFO: loaded from: classes5.dex */
public final class I implements InterfaceC1912g, q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f33628b;

    public /* synthetic */ I(int i3) {
        this.f33627a = i3;
    }

    public static Q c(b bVar) throws ASN1Exception {
        try {
            return new Q(l0.a(bVar.x()), 1);
        } catch (IllegalArgumentException e10) {
            throw new ASN1Exception(e10.getMessage(), e10);
        }
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() throws IOException {
        switch (this.f33627a) {
            case 0:
                return new H(this.f33628b.x());
            case 1:
                return new J(this.f33628b.x(), false);
            case 2:
                return c(this.f33628b);
            case 3:
                return l0.a(this.f33628b.x());
            default:
                C1913h c1913hX = this.f33628b.x();
                b0 b0Var = l0.f33681a;
                if (c1913hX.f33670b < 1) {
                    return l0.f33682b;
                }
                c0 c0Var = new c0(c1913hX, false, 1);
                c0Var.f33660e = -1;
                return c0Var;
        }
    }

    @Override // p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        switch (this.f33627a) {
            case 0:
                try {
                    return new H(this.f33628b.x());
                } catch (IOException e10) {
                    throw new IllegalStateException(e10.getMessage());
                }
            case 1:
                try {
                    return new J(this.f33628b.x(), false);
                } catch (IOException e11) {
                    throw new ASN1ParsingException(e11.getMessage(), e11);
                }
            case 2:
                try {
                    return c(this.f33628b);
                } catch (IOException e12) {
                    throw new ASN1ParsingException("unable to get DER object", e12);
                } catch (IllegalArgumentException e13) {
                    throw new ASN1ParsingException("unable to get DER object", e13);
                }
            case 3:
                try {
                    return d();
                } catch (IOException e14) {
                    throw new IllegalStateException(e14.getMessage());
                }
            default:
                try {
                    return d();
                } catch (IOException e15) {
                    throw new ASN1ParsingException(e15.getMessage(), e15);
                }
        }
    }

    public I(b bVar) {
        this.f33627a = 2;
        this.f33628b = bVar;
    }
}
