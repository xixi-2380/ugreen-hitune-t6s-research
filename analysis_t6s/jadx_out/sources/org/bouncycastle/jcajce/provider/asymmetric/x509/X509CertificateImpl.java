package org.bouncycastle.jcajce.provider.asymmetric.x509;

import Bd.e;
import Bd.f;
import Bd.h;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.jcajce.CompositePublicKey;
import org.bouncycastle.util.d;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.InterfaceC1929y;
import p130jd.W;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
abstract class X509CertificateImpl extends X509Certificate {
    protected Bd.b basicConstraints;
    protected org.bouncycastle.jcajce.util.b bcHelper;
    protected Bd.c c;
    protected boolean[] keyUsage;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    public X509CertificateImpl(org.bouncycastle.jcajce.util.b bVar, Bd.c cVar, Bd.b bVar2, boolean[] zArr, String str, byte[] bArr) {
        this.bcHelper = bVar;
        this.basicConstraints = bVar2;
        this.keyUsage = zArr;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
    }

    private void checkSignature(PublicKey publicKey, Signature signature, InterfaceC1912g interfaceC1912g, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        throw null;
    }

    private void doVerify(PublicKey publicKey, b bVar) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        boolean z10 = publicKey instanceof CompositePublicKey;
        throw null;
    }

    private static Collection getAlternativeNames(Bd.c cVar, String str) throws CertificateParsingException {
        Object encoded;
        byte[] extensionOctets = getExtensionOctets(cVar, str);
        if (extensionOctets == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration enumerationW = AbstractC1927w.u(extensionOctets).w();
            while (enumerationW.hasMoreElements()) {
                f fVarH = f.h(enumerationW.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(fVarH.f499b));
                switch (fVarH.f499b) {
                    case 0:
                    case 3:
                    case 5:
                        encoded = fVarH.getEncoded();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 1:
                    case 2:
                    case 6:
                        encoded = ((InterfaceC1929y) fVarH.f498a).getString();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 4:
                        X500Name x500NameH = X500Name.h(Ad.b.f186m, fVarH.f498a);
                        encoded = x500NameH.c.C0(x500NameH);
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 7:
                        try {
                            encoded = InetAddress.getByAddress(r.s(fVarH.f498a).f33694a).getHostAddress();
                            arrayList2.add(encoded);
                            arrayList.add(Collections.unmodifiableList(arrayList2));
                        } catch (UnknownHostException unused) {
                        }
                        break;
                    case 8:
                        encoded = C1922q.v(fVarH.f498a).f33691a;
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    default:
                        throw new IOException("Bad tag number: " + fVarH.f499b);
                }
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e10) {
            throw new CertificateParsingException(e10.getMessage());
        }
    }

    public static byte[] getExtensionOctets(Bd.c cVar, String str) {
        r extensionValue = getExtensionValue(cVar, str);
        if (extensionValue != null) {
            return extensionValue.f33694a;
        }
        return null;
    }

    public static r getExtensionValue(Bd.c cVar, String str) {
        throw null;
    }

    private boolean isAlgIdEqual(Bd.a aVar, Bd.a aVar2) {
        C1922q c1922q = aVar.f490a;
        InterfaceC1912g interfaceC1912g = aVar.f491b;
        C1922q c1922q2 = aVar2.f490a;
        InterfaceC1912g interfaceC1912g2 = aVar2.f491b;
        if (!c1922q.o(c1922q2)) {
            return false;
        }
        if (org.bouncycastle.util.f.b("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            W w = W.f33651a;
            if (interfaceC1912g == null) {
                return interfaceC1912g2 == null || interfaceC1912g2.equals(w);
            }
            if (interfaceC1912g2 == null) {
                return interfaceC1912g == null || interfaceC1912g.equals(w);
            }
        }
        if (interfaceC1912g != null) {
            return interfaceC1912g.equals(interfaceC1912g2);
        }
        if (interfaceC1912g2 != null) {
            return interfaceC1912g2.equals(interfaceC1912g);
        }
        return true;
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
        checkValidity(new Date());
    }

    @Override // java.security.cert.X509Certificate
    public int getBasicConstraints() {
        Bd.b bVar = this.basicConstraints;
        if (bVar == null || !bVar.i()) {
            return -1;
        }
        C1917l c1917l = this.basicConstraints.f493b;
        if ((c1917l != null ? c1917l.u() : null) == null) {
            return Integer.MAX_VALUE;
        }
        C1917l c1917l2 = this.basicConstraints.f493b;
        return (c1917l2 != null ? c1917l2.u() : null).intValue();
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        new HashSet();
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] extensionOctets = getExtensionOctets(null, "2.5.29.37");
        if (extensionOctets == null) {
            return null;
        }
        try {
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(AbstractC1924t.p(extensionOctets));
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 != abstractC1927wU.size(); i3++) {
                arrayList.add(((C1922q) abstractC1927wU.v(i3)).f33691a);
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    @Override // java.security.cert.X509Certificate
    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(null, e.f497b.f33691a);
    }

    @Override // java.security.cert.X509Certificate
    public Principal getIssuerDN() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getIssuerUniqueID() {
        throw null;
    }

    public X500Name getIssuerX500Name() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getKeyUsage() {
        boolean[] zArr = this.keyUsage;
        if (zArr == null) {
            return null;
        }
        return (boolean[]) zArr.clone();
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        new HashSet();
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotAfter() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotBefore() {
        throw null;
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public BigInteger getSerialNumber() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgName() {
        return this.sigAlgName;
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgOID() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSigAlgParams() {
        return d.b(this.sigAlgParams);
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSignature() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(null, e.f496a.f33691a);
    }

    @Override // java.security.cert.X509Certificate
    public Principal getSubjectDN() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getSubjectUniqueID() {
        throw null;
    }

    public X500Name getSubjectX500Name() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getTBSCertificate() throws CertificateEncodingException {
        throw null;
    }

    public h getTBSCertificateNative() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public int getVersion() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        if (getVersion() != 3) {
            return false;
        }
        throw null;
    }

    @Override // java.security.cert.Certificate
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("  [0]         Version: ");
        String str = org.bouncycastle.util.h.f36694a;
        stringBuffer.append(getVersion());
        stringBuffer.append(str);
        stringBuffer.append("         SerialNumber: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(str);
        stringBuffer.append("             IssuerDN: ");
        stringBuffer.append(getIssuerDN());
        stringBuffer.append(str);
        stringBuffer.append("           Start Date: ");
        stringBuffer.append(getNotBefore());
        stringBuffer.append(str);
        stringBuffer.append("           Final Date: ");
        stringBuffer.append(getNotAfter());
        stringBuffer.append(str);
        stringBuffer.append("            SubjectDN: ");
        stringBuffer.append(getSubjectDN());
        stringBuffer.append(str);
        stringBuffer.append("           Public Key: ");
        stringBuffer.append(getPublicKey());
        stringBuffer.append(str);
        stringBuffer.append("  Signature Algorithm: ");
        stringBuffer.append(getSigAlgName());
        stringBuffer.append(str);
        byte[] signature = getSignature();
        int i3 = c.f36553a;
        int length = signature.length;
        stringBuffer.append("            Signature: ");
        if (length > 20) {
            stringBuffer.append(se.b.e(signature, 0, 20));
            stringBuffer.append(str);
            int i10 = 20;
            while (i10 < signature.length) {
                int length2 = signature.length - 20;
                stringBuffer.append("                       ");
                stringBuffer.append(i10 < length2 ? se.b.e(signature, i10, 20) : se.b.e(signature, i10, signature.length - i10));
                stringBuffer.append(str);
                i10 += 20;
            }
        } else {
            stringBuffer.append(se.b.e(signature, 0, signature.length));
            stringBuffer.append(str);
        }
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        doVerify(publicKey, new p192p2.c());
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw null;
        }
        if (date.getTime() < getNotBefore().getTime()) {
            throw null;
        }
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        r extensionValue = getExtensionValue(null, str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return extensionValue.getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        doVerify(publicKey, new p192p2.d(25));
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public final void verify(PublicKey publicKey, Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        try {
            doVerify(publicKey, new p206q2.a(25));
        } catch (NoSuchProviderException e10) {
            throw new NoSuchAlgorithmException("provider issue: " + e10.getMessage());
        }
    }
}
