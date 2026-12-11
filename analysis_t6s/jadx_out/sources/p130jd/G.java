package p130jd;

import B5.b;
import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.full.a;
import org.bouncycastle.asn1.ASN1ParsingException;

/* JADX INFO: loaded from: classes5.dex */
public final class G implements InterfaceC1923s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33625a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33626b;

    public /* synthetic */ G() {
    }

    public static F c(b bVar) {
        return new F(a.P(new N(bVar)), null);
    }

    @Override // p130jd.InterfaceC1923s
    public final InputStream a() {
        switch (this.f33625a) {
            case 0:
                return new N((b) this.f33626b);
            default:
                return (p0) this.f33626b;
        }
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        switch (this.f33625a) {
            case 0:
                return c((b) this.f33626b);
            default:
                return new Y(((p0) this.f33626b).c());
        }
    }

    @Override // p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        switch (this.f33625a) {
            case 0:
                try {
                    return c((b) this.f33626b);
                } catch (IOException e10) {
                    throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
                }
            default:
                try {
                    return d();
                } catch (IOException e11) {
                    throw new ASN1ParsingException("IOException converting stream to byte array: " + e11.getMessage(), e11);
                }
        }
    }

    public G(b bVar) {
        this.f33626b = bVar;
    }
}
