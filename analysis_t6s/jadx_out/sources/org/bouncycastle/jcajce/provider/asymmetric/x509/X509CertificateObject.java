package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.util.d;
import p130jd.AbstractC1924t;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.P;

/* JADX INFO: loaded from: classes5.dex */
class X509CertificateObject extends X509CertificateImpl implements Od.b {
    private Od.b attrCarrier;
    private final Object cacheLock;
    private volatile int hashValue;
    private volatile boolean hashValueSet;
    private X509CertificateInternal internalCertificateValue;
    private X500Principal issuerValue;
    private PublicKey publicKeyValue;
    private X500Principal subjectValue;
    private long[] validityValues;

    public static class X509CertificateEncodingException extends CertificateEncodingException {
        private final Throwable cause;

        public X509CertificateEncodingException(Throwable th) {
            this.cause = th;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }
    }

    public X509CertificateObject(org.bouncycastle.jcajce.util.b bVar, Bd.c cVar) throws CertificateParsingException {
        super(bVar, cVar, createBasicConstraints(cVar), createKeyUsage(cVar), createSigAlgName(cVar), createSigAlgParams(cVar));
        this.cacheLock = new Object();
        this.attrCarrier = new e();
    }

    private static Bd.b createBasicConstraints(Bd.c cVar) throws CertificateParsingException {
        try {
            byte[] extensionOctets = X509CertificateImpl.getExtensionOctets(cVar, "2.5.29.19");
            if (extensionOctets == null) {
                return null;
            }
            return Bd.b.h(AbstractC1924t.p(extensionOctets));
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + e10);
        }
    }

    private static boolean[] createKeyUsage(Bd.c cVar) throws CertificateParsingException {
        try {
            byte[] extensionOctets = X509CertificateImpl.getExtensionOctets(cVar, "2.5.29.15");
            if (extensionOctets == null) {
                return null;
            }
            P pW = P.w(AbstractC1924t.p(extensionOctets));
            byte[] bArrT = pW.t();
            int length = (bArrT.length * 8) - pW.b();
            int i3 = 9;
            if (length >= 9) {
                i3 = length;
            }
            boolean[] zArr = new boolean[i3];
            for (int i10 = 0; i10 != length; i10++) {
                zArr[i10] = (bArrT[i10 / 8] & (128 >>> (i10 % 8))) != 0;
            }
            return zArr;
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct KeyUsage: " + e10);
        }
    }

    private static String createSigAlgName(Bd.c cVar) throws CertificateParsingException {
        try {
            throw null;
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct SigAlgName: " + e10);
        }
    }

    private static byte[] createSigAlgParams(Bd.c cVar) throws CertificateParsingException {
        try {
            throw null;
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct SigAlgParams: " + e10);
        }
    }

    private X509CertificateInternal getInternalCertificate() {
        synchronized (this.cacheLock) {
            try {
                X509CertificateInternal x509CertificateInternal = this.internalCertificateValue;
                if (x509CertificateInternal != null) {
                    return x509CertificateInternal;
                }
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.X509Certificate
    public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        long time = date.getTime();
        long[] validityValues = getValidityValues();
        if (time > validityValues[1]) {
            throw null;
        }
        if (time < validityValues[0]) {
            throw null;
        }
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object obj) {
        X509CertificateInternal internalCertificate;
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CertificateObject) {
            X509CertificateObject x509CertificateObject = (X509CertificateObject) obj;
            if (this.hashValueSet && x509CertificateObject.hashValueSet) {
                if (this.hashValue != x509CertificateObject.hashValue) {
                    return false;
                }
            } else if (this.internalCertificateValue == null || x509CertificateObject.internalCertificateValue == null) {
                throw null;
            }
            internalCertificate = getInternalCertificate();
            obj = x509CertificateObject.getInternalCertificate();
        } else {
            internalCertificate = getInternalCertificate();
        }
        return internalCertificate.equals(obj);
    }

    @Override // Od.b
    public InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return this.attrCarrier.getBagAttribute(c1922q);
    }

    @Override // Od.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.cert.Certificate
    public byte[] getEncoded() throws CertificateEncodingException {
        return d.b(getInternalCertificate().getEncoded());
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        X500Principal x500Principal;
        synchronized (this.cacheLock) {
            try {
                X500Principal x500Principal2 = this.issuerValue;
                if (x500Principal2 != null) {
                    return x500Principal2;
                }
                X500Principal issuerX500Principal = super.getIssuerX500Principal();
                synchronized (this.cacheLock) {
                    try {
                        if (this.issuerValue == null) {
                            this.issuerValue = issuerX500Principal;
                        }
                        x500Principal = this.issuerValue;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return x500Principal;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.Certificate
    public PublicKey getPublicKey() {
        PublicKey publicKey;
        synchronized (this.cacheLock) {
            try {
                PublicKey publicKey2 = this.publicKeyValue;
                if (publicKey2 != null) {
                    return publicKey2;
                }
                PublicKey publicKey3 = super.getPublicKey();
                if (publicKey3 == null) {
                    return null;
                }
                synchronized (this.cacheLock) {
                    try {
                        if (this.publicKeyValue == null) {
                            this.publicKeyValue = publicKey3;
                        }
                        publicKey = this.publicKeyValue;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return publicKey;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl, java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        X500Principal x500Principal;
        synchronized (this.cacheLock) {
            try {
                X500Principal x500Principal2 = this.subjectValue;
                if (x500Principal2 != null) {
                    return x500Principal2;
                }
                X500Principal subjectX500Principal = super.getSubjectX500Principal();
                synchronized (this.cacheLock) {
                    try {
                        if (this.subjectValue == null) {
                            this.subjectValue = subjectX500Principal;
                        }
                        x500Principal = this.subjectValue;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return x500Principal;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long[] getValidityValues() {
        long[] jArr;
        synchronized (this.cacheLock) {
            try {
                long[] jArr2 = this.validityValues;
                if (jArr2 != null) {
                    return jArr2;
                }
                long[] jArr3 = {super.getNotBefore().getTime(), super.getNotAfter().getTime()};
                synchronized (this.cacheLock) {
                    try {
                        if (this.validityValues == null) {
                            this.validityValues = jArr3;
                        }
                        jArr = this.validityValues;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return jArr;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = getInternalCertificate().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    public int originalHashCode() {
        try {
            byte[] encoded = getInternalCertificate().getEncoded();
            int i3 = 0;
            for (int i10 = 1; i10 < encoded.length; i10++) {
                i3 += encoded[i10] * i10;
            }
            return i3;
        } catch (CertificateEncodingException unused) {
            return 0;
        }
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }
}
