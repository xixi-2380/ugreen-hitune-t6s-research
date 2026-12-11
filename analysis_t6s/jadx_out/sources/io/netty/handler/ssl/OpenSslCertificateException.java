package io.netty.handler.ssl;

import androidx.appcompat.widget.d1;
import io.netty.internal.tcnative.CertificateVerifier;
import java.security.cert.CertificateException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class OpenSslCertificateException extends CertificateException {
    private static final long serialVersionUID = 5542675253797129798L;
    private final int errorCode;

    public OpenSslCertificateException(int i3) {
        this((String) null, i3);
    }

    private static int checkErrorCode(int i3) {
        if (CertificateVerifier.isValid(i3)) {
            return i3;
        }
        throw new IllegalArgumentException(d1.m(i3, "errorCode '", "' invalid, see https://www.openssl.org/docs/man1.0.2/apps/verify.html."));
    }

    public int errorCode() {
        return this.errorCode;
    }

    public OpenSslCertificateException(String str, int i3) {
        super(str);
        this.errorCode = checkErrorCode(i3);
    }

    public OpenSslCertificateException(String str, Throwable th, int i3) {
        super(str, th);
        this.errorCode = checkErrorCode(i3);
    }

    public OpenSslCertificateException(Throwable th, int i3) {
        this(null, th, i3);
    }
}
