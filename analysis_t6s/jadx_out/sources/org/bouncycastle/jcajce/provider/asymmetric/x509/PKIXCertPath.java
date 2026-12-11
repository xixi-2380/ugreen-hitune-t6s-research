package org.bouncycastle.jcajce.provider.asymmetric.x509;

import Zd.l;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.h;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1916k;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.b0;
import p130jd.c0;
import ud.f;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final org.bouncycastle.jcajce.util.b helper;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        certPathEncodings = Collections.unmodifiableList(arrayList);
    }

    public PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        super("X.509");
        org.bouncycastle.jcajce.util.a aVar = new org.bouncycastle.jcajce.util.a(0);
        BouncyCastleProvider bouncyCastleProvider = (BouncyCastleProvider) aVar.f36565b;
        this.helper = aVar;
        try {
            if (!str.equalsIgnoreCase("PkiPath")) {
                if (!str.equalsIgnoreCase("PKCS7") && !str.equalsIgnoreCase("PEM")) {
                    throw new CertificateException("unsupported encoding: ".concat(str));
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                this.certificates = new ArrayList();
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509", bouncyCastleProvider);
                while (true) {
                    Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(bufferedInputStream);
                    if (certificateGenerateCertificate == null) {
                        break;
                    } else {
                        this.certificates.add(certificateGenerateCertificate);
                    }
                }
            } else {
                AbstractC1924t abstractC1924tM = new C1916k(inputStream).m();
                if (!(abstractC1924tM instanceof AbstractC1927w)) {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
                Enumeration enumerationW = ((AbstractC1927w) abstractC1924tM).w();
                this.certificates = new ArrayList();
                CertificateFactory certificateFactory2 = CertificateFactory.getInstance("X.509", bouncyCastleProvider);
                while (enumerationW.hasMoreElements()) {
                    this.certificates.add(0, certificateFactory2.generateCertificate(new ByteArrayInputStream(((InterfaceC1912g) enumerationW.nextElement()).e().g())));
                }
            }
            this.certificates = sortCerts(this.certificates);
        } catch (IOException e10) {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + e10.toString());
        } catch (NoSuchProviderException e11) {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + e11.toString());
        }
    }

    private List sortCerts(List list) {
        if (list.size() >= 2) {
            X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
            for (int i3 = 1; i3 != list.size(); i3++) {
                if (!issuerX500Principal.equals(((X509Certificate) list.get(i3)).getSubjectX500Principal())) {
                    ArrayList arrayList = new ArrayList(list.size());
                    ArrayList arrayList2 = new ArrayList(list);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        X509Certificate x509Certificate = (X509Certificate) list.get(i10);
                        X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                        int i11 = 0;
                        while (true) {
                            if (i11 == list.size()) {
                                arrayList.add(x509Certificate);
                                list.remove(i10);
                                break;
                            }
                            if (((X509Certificate) list.get(i11)).getIssuerX500Principal().equals(subjectX500Principal)) {
                                break;
                            }
                            i11++;
                        }
                    }
                    if (arrayList.size() <= 1) {
                        for (int i12 = 0; i12 != arrayList.size(); i12++) {
                            X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i12)).getIssuerX500Principal();
                            for (int i13 = 0; i13 < list.size(); i13++) {
                                X509Certificate x509Certificate2 = (X509Certificate) list.get(i13);
                                if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                                    arrayList.add(x509Certificate2);
                                    list.remove(i13);
                                    break;
                                }
                            }
                        }
                        if (list.size() <= 0) {
                            return arrayList;
                        }
                    }
                    return arrayList2;
                }
                issuerX500Principal = ((X509Certificate) list.get(i3)).getIssuerX500Principal();
            }
        }
        return list;
    }

    private AbstractC1924t toASN1Object(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new C1916k(x509Certificate.getEncoded()).m();
        } catch (Exception e10) {
            throw new CertificateEncodingException("Exception while encoding certificate: " + e10.toString());
        }
    }

    private byte[] toDEREncoded(InterfaceC1912g interfaceC1912g) throws CertificateEncodingException {
        try {
            return interfaceC1912g.e().g();
        } catch (IOException e10) {
            throw new CertificateEncodingException("Exception thrown: " + e10);
        }
    }

    @Override // java.security.cert.CertPath
    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded() throws CertificateEncodingException {
        Iterator encodings = getEncodings();
        if (!encodings.hasNext()) {
            return null;
        }
        Object next = encodings.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    @Override // java.security.cert.CertPath
    public Iterator getEncodings() {
        return certPathEncodings.iterator();
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (str.equalsIgnoreCase("PkiPath")) {
            C1913h c1913h = new C1913h();
            List list = this.certificates;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                c1913h.a(toASN1Object((X509Certificate) listIterator.previous()));
            }
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            return toDEREncoded(b0Var);
        }
        if (str.equalsIgnoreCase("PKCS7")) {
            l lVar = new l(ud.b.f37869z1, (f) null);
            C1913h c1913h2 = new C1913h();
            for (int i3 = 0; i3 != this.certificates.size(); i3++) {
                c1913h2.a(toASN1Object((X509Certificate) this.certificates.get(i3)));
            }
            C1917l c1917l = new C1917l(1L);
            c0 c0Var = new c0(0);
            c0 c0Var2 = new c0(c1913h2, true, 0);
            c0Var2.f33660e = -1;
            c0 c0Var3 = new c0(0);
            f fVar = new f();
            fVar.f37884a = c1917l;
            fVar.f37885b = c0Var;
            fVar.c = lVar;
            fVar.f37886d = c0Var2;
            fVar.f37887e = c0Var3;
            return toDEREncoded(new l(ud.b.A1, fVar));
        }
        if (!str.equalsIgnoreCase("PEM")) {
            throw new CertificateEncodingException("unsupported encoding: ".concat(str));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ue.b bVar = new ue.b(new OutputStreamWriter(byteArrayOutputStream));
        bVar.f37891a = new char[64];
        String str2 = h.f36694a;
        for (int i10 = 0; i10 != this.certificates.size(); i10++) {
            try {
                byte[] encoded = ((X509Certificate) this.certificates.get(i10)).getEncoded();
                List list2 = ue.a.f37888d;
                ue.a aVar = new ue.a();
                aVar.f37889a = "CERTIFICATE";
                aVar.f37890b = Collections.unmodifiableList(list2);
                aVar.c = encoded;
                bVar.a(aVar);
            } catch (Exception unused) {
                throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
            }
        }
        bVar.close();
        return byteArrayOutputStream.toByteArray();
    }

    public PKIXCertPath(List list) {
        super("X.509");
        this.helper = new org.bouncycastle.jcajce.util.a(0);
        this.certificates = sortCerts(new ArrayList(list));
    }
}
