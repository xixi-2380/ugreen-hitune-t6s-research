package p130jd;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import org.bouncycastle.asn1.ASN1ParsingException;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1916k f33698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC1924t f33699b;

    public final AbstractC1924t a() {
        try {
            return this.f33698a.m();
        } catch (IOException e10) {
            throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f33699b != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        AbstractC1924t abstractC1924t = this.f33699b;
        if (abstractC1924t == null) {
            throw new NoSuchElementException();
        }
        this.f33699b = a();
        return abstractC1924t;
    }
}
