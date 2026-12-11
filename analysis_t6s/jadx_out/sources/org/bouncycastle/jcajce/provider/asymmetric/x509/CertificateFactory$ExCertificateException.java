package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes5.dex */
class CertificateFactory$ExCertificateException extends CertificateException {
    private Throwable cause;
    final /* synthetic */ a this$0;

    public CertificateFactory$ExCertificateException(a aVar, String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public CertificateFactory$ExCertificateException(a aVar, Throwable th) {
        this.cause = th;
    }
}
