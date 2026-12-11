package p130jd;

import B5.b;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1ParsingException;

/* JADX INFO: loaded from: classes5.dex */
public class L implements InterfaceC1912g, q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33634b;
    public final b c;

    public L(int i3, int i10, b bVar) {
        this.f33633a = i3;
        this.f33634b = i10;
        this.c = bVar;
    }

    @Override // p130jd.q0
    public AbstractC1924t d() {
        return this.c.t(this.f33633a, this.f33634b);
    }

    @Override // p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        try {
            return d();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }
}
