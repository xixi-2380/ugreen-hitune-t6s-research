package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;

/* JADX INFO: loaded from: classes5.dex */
class X509CRLObject$X509CRLException extends CRLException {
    private final Throwable cause;

    public X509CRLObject$X509CRLException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public X509CRLObject$X509CRLException(Throwable th) {
        this.cause = th;
    }
}
