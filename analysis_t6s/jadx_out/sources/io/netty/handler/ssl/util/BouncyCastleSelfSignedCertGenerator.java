package io.netty.handler.ssl.util;

import Ad.a;
import D0.c;
import io.netty.util.internal.StringUtil;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Vector;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.c0;
import p308zd.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class BouncyCastleSelfSignedCertGenerator {
    private static final Provider PROVIDER = new BouncyCastleProvider();

    private BouncyCastleSelfSignedCertGenerator() {
    }

    public static String[] generate(String str, KeyPair keyPair, SecureRandom secureRandom, Date date, Date date2) throws Exception {
        PrivateKey privateKey = keyPair.getPrivate();
        String strK = c.k("CN=", str);
        a aVar = X500Name.f36528f;
        aVar.getClass();
        Ad.c cVar = new Ad.c(strK, StringUtil.COMMA);
        z zVar = new z(29, false);
        zVar.c = new Vector();
        zVar.f34331b = aVar;
        while (true) {
            int i3 = 0;
            if (!cVar.a()) {
                Vector vector = (Vector) zVar.c;
                int size = vector.size();
                b[] bVarArr = new b[size];
                while (i3 != size) {
                    bVarArr[i3] = (b) vector.elementAt(i3);
                    i3++;
                }
                X500Name x500Name = new X500Name(aVar, new X500Name((p000a.a) zVar.f34331b, bVarArr).i());
                x500Name.c = aVar;
                X509Certificate certificate = new JcaX509CertificateConverter().setProvider(PROVIDER).getCertificate(new JcaX509v3CertificateBuilder(x500Name, new BigInteger(64, secureRandom), date, date2, x500Name, keyPair.getPublic()).build(new JcaContentSignerBuilder("SHA256WithRSAEncryption").build(privateKey)));
                certificate.verify(keyPair.getPublic());
                return SelfSignedCertificate.newSelfSignedCertificate(str, privateKey, certificate);
            }
            String strB = cVar.b();
            if (strB.indexOf(43) > 0) {
                Ad.c cVar2 = new Ad.c(strB, '+');
                Ad.c cVar3 = new Ad.c(cVar2.b(), '=');
                String strB2 = cVar3.b();
                if (!cVar3.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                String strB3 = cVar3.b();
                C1922q c1922qF0 = aVar.F0(strB2.trim());
                if (cVar2.a()) {
                    Vector vector2 = new Vector();
                    Vector vector3 = new Vector();
                    while (true) {
                        vector2.addElement(c1922qF0);
                        vector3.addElement(p000a.b.U(strB3));
                        if (!cVar2.a()) {
                            int size2 = vector2.size();
                            C1922q[] c1922qArr = new C1922q[size2];
                            for (int i10 = 0; i10 != size2; i10++) {
                                c1922qArr[i10] = (C1922q) vector2.elementAt(i10);
                            }
                            int size3 = vector3.size();
                            String[] strArr = new String[size3];
                            for (int i11 = 0; i11 != size3; i11++) {
                                strArr[i11] = (String) vector3.elementAt(i11);
                            }
                            InterfaceC1912g[] interfaceC1912gArr = new InterfaceC1912g[size3];
                            for (int i12 = 0; i12 != size3; i12++) {
                                interfaceC1912gArr[i12] = ((p000a.a) zVar.f34331b).w0(strArr[i12], c1922qArr[i12]);
                            }
                            p308zd.a[] aVarArr = new p308zd.a[size2];
                            while (i3 != size2) {
                                C1922q c1922q = c1922qArr[i3];
                                InterfaceC1912g interfaceC1912g = interfaceC1912gArr[i3];
                                p308zd.a aVar2 = new p308zd.a();
                                aVar2.f39640a = c1922q;
                                aVar2.f39641b = interfaceC1912g;
                                aVarArr[i3] = aVar2;
                                i3++;
                            }
                            Vector vector4 = (Vector) zVar.c;
                            b bVar = new b();
                            c0 c0Var = new c0(aVarArr);
                            c0Var.f33660e = -1;
                            bVar.f39642a = c0Var;
                            vector4.addElement(bVar);
                            break;
                        }
                        Ad.c cVar4 = new Ad.c(cVar2.b(), '=');
                        String strB4 = cVar4.b();
                        if (!cVar4.a()) {
                            throw new IllegalArgumentException("badly formatted directory string");
                        }
                        strB3 = cVar4.b();
                        c1922qF0 = aVar.F0(strB4.trim());
                    }
                } else {
                    zVar.y(p000a.b.U(strB3), c1922qF0);
                }
            } else {
                Ad.c cVar5 = new Ad.c(strB, '=');
                String strB5 = cVar5.b();
                if (!cVar5.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                zVar.y(p000a.b.U(cVar5.b()), aVar.F0(strB5.trim()));
            }
        }
    }
}
