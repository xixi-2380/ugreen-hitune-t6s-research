package p130jd;

import B5.b;
import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.full.a;
import org.bouncycastle.asn1.ASN1ParsingException;

/* JADX INFO: loaded from: classes5.dex */
public final class D implements InterfaceC1909d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M f33621b;

    public D(b bVar) {
        this.f33620a = bVar;
    }

    public static C c(b bVar) {
        M m2 = new M(bVar);
        return new C(a.P(m2), m2.c);
    }

    @Override // p130jd.InterfaceC1909d
    public final int b() {
        return this.f33621b.c;
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        return c(this.f33620a);
    }

    @Override // p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        try {
            return c(this.f33620a);
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    @Override // p130jd.InterfaceC1909d
    public final InputStream f() {
        M m2 = new M(this.f33620a);
        this.f33621b = m2;
        return m2;
    }
}
