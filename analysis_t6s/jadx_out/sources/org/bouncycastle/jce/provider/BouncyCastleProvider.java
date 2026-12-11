package org.bouncycastle.jce.provider;

import Bd.g;
import Q3.l;
import Zd.e;
import androidx.compose.foundation.text.o;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p130jd.C1922q;
import ud.b;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public final class BouncyCastleProvider extends Provider {
    private static final String[] ASYMMETRIC_CIPHERS;
    private static final String[] ASYMMETRIC_GENERIC;
    private static final String ASYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.asymmetric.";
    public static final Ld.a CONFIGURATION;
    private static final String[] DIGESTS;
    private static final String DIGEST_PACKAGE = "org.bouncycastle.jcajce.provider.digest.";
    private static final String[] KEYSTORES;
    private static final String KEYSTORE_PACKAGE = "org.bouncycastle.jcajce.provider.keystore.";
    public static final String PROVIDER_NAME = "BC";
    private static final String[] SECURE_RANDOMS;
    private static final String SECURE_RANDOM_PACKAGE = "org.bouncycastle.jcajce.provider.drbg.";
    private static final String[] SYMMETRIC_CIPHERS;
    private static final String[] SYMMETRIC_GENERIC;
    private static final String[] SYMMETRIC_MACS;
    private static final String SYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.symmetric.";
    private static String info = "BouncyCastle Security Provider v1.70";
    private static final Map keyInfoConverters;
    private static final Class revChkClass;

    static {
        a aVar = new a();
        aVar.f36575a = new ThreadLocal();
        aVar.f36576b = new ThreadLocal();
        aVar.f36578e = new HashSet();
        aVar.f36579f = new HashMap();
        CONFIGURATION = aVar;
        keyInfoConverters = new HashMap();
        revChkClass = l.L(BouncyCastleProvider.class, "java.security.cert.PKIXRevocationChecker");
        SYMMETRIC_GENERIC = new String[]{"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
        SYMMETRIC_MACS = new String[]{"SipHash", "SipHash128", "Poly1305"};
        SYMMETRIC_CIPHERS = new String[]{"AES", "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624", "GOST3412_2015", "Zuc"};
        ASYMMETRIC_GENERIC = new String[]{"X509", "IES", "COMPOSITE"};
        ASYMMETRIC_CIPHERS = new String[]{"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC"};
        DIGESTS = new String[]{"GOST3411", "Keccak", MessageDigestAlgorithms.MD2, "MD4", MessageDigestAlgorithms.MD5, "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka"};
        KEYSTORES = new String[]{PROVIDER_NAME, "BCFKS", "PKCS12"};
        SECURE_RANDOMS = new String[]{"DRBG"};
    }

    public BouncyCastleProvider() {
        super(PROVIDER_NAME, 1.7d, info);
        AccessController.doPrivileged(new p121ie.a(2, this));
    }

    private static Md.a getAsymmetricKeyInfoConverter(C1922q c1922q) {
        Md.a aVar;
        Map map = keyInfoConverters;
        synchronized (map) {
            aVar = (Md.a) map.get(c1922q);
        }
        return aVar;
    }

    public static PrivateKey getPrivateKey(c cVar) throws IOException {
        Md.a asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(cVar.f37871b.f490a);
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.a(cVar);
    }

    public static PublicKey getPublicKey(g gVar) throws IOException {
        Md.a asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(gVar.f500a.f490a);
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.b(gVar);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i3 = 0; i3 != strArr.length; i3++) {
            StringBuilder sbW = o.w(str);
            sbW.append(strArr[i3]);
            sbW.append("$Mappings");
            Class clsL = l.L(BouncyCastleProvider.class, sbW.toString());
            if (clsL != null) {
                try {
                    if (clsL.newInstance() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i3] + "$Mappings : " + e10);
                }
            }
        }
    }

    private void loadPQCKeys() {
        addKeyInfoConverter(e.f6854d, new p131je.a(6));
        addKeyInfoConverter(e.f6855e, new p131je.a(3));
        int i3 = 7;
        addKeyInfoConverter(e.f6856f, new p131je.a(i3));
        addKeyInfoConverter(p215qd.a.f37483a, new p131je.a(i3));
        int i10 = 8;
        addKeyInfoConverter(e.f6857g, new p131je.a(i10));
        addKeyInfoConverter(p215qd.a.f37484b, new p131je.a(i10));
        addKeyInfoConverter(e.f6853b, new p131je.a(2));
        addKeyInfoConverter(e.c, new p131je.a(1));
        addKeyInfoConverter(e.f6852a, new p131je.a(5));
        int i11 = 4;
        addKeyInfoConverter(e.f6858h, new p131je.a(i11));
        addKeyInfoConverter(e.f6859i, new p131je.a(i11));
        addKeyInfoConverter(b.f37865F1, new p131je.a(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setup() {
        String str;
        String str2;
        loadAlgorithms(DIGEST_PACKAGE, DIGESTS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_GENERIC);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_MACS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_CIPHERS);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_GENERIC);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_CIPHERS);
        loadAlgorithms(KEYSTORE_PACKAGE, KEYSTORES);
        loadAlgorithms(SECURE_RANDOM_PACKAGE, SECURE_RANDOMS);
        loadPQCKeys();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = revChkClass;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    public void addAlgorithm(String str, String str2) {
        if (containsKey(str)) {
            throw new IllegalStateException(o.C("duplicate provider key (", str, ") found"));
        }
        put(str, str2);
    }

    public void addAttributes(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            String strO = o.o(str, " ", str2);
            if (containsKey(strO)) {
                throw new IllegalStateException(o.C("duplicate provider attribute key (", strO, ") found"));
            }
            put(strO, map.get(str2));
        }
    }

    public void addKeyInfoConverter(C1922q c1922q, Md.a aVar) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(c1922q, aVar);
        }
    }

    public Md.a getKeyInfoConverter(C1922q c1922q) {
        return (Md.a) keyInfoConverters.get(c1922q);
    }

    public boolean hasAlgorithm(String str, String str2) {
        if (containsKey(str + "." + str2)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("Alg.Alias.");
        sb2.append(str);
        sb2.append(".");
        sb2.append(str2);
        return containsKey(sb2.toString());
    }

    public void setParameter(String str, Object obj) {
        Ld.a aVar = CONFIGURATION;
        synchronized (aVar) {
            ((a) aVar).b(str, obj);
        }
    }

    public void addAlgorithm(String str, C1922q c1922q, String str2) {
        addAlgorithm(str + "." + c1922q, str2);
        addAlgorithm(str + ".OID." + c1922q, str2);
    }
}
