package org.bouncycastle.pqc.jcajce.provider;

import Bd.g;
import Ld.a;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import p121ie.b;
import p130jd.C1922q;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BouncyCastlePQCProvider extends Provider {
    private static final String ALGORITHM_PACKAGE = "org.bouncycastle.pqc.jcajce.provider.";
    public static final a CONFIGURATION = null;
    public static String PROVIDER_NAME = "BCPQC";
    private static String info = "BouncyCastle Post-Quantum Security Provider v1.70";
    private static final Map keyInfoConverters = new HashMap();
    private static final String[] ALGORITHMS = {"Rainbow", "McEliece", "SPHINCS", "LMS", "NH", "XMSS", "QTESLA"};

    public BouncyCastlePQCProvider() {
        super(PROVIDER_NAME, 1.7d, info);
        AccessController.doPrivileged(new p121ie.a(0, this));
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
            Class clsLoadClass = loadClass(BouncyCastlePQCProvider.class, sbW.toString());
            if (clsLoadClass != null) {
                try {
                    if (clsLoadClass.newInstance() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i3] + "$Mappings : " + e10);
                }
            }
        }
    }

    public static Class loadClass(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new b(str, 0));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setup() {
        loadAlgorithms(ALGORITHM_PACKAGE, ALGORITHMS);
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
        synchronized (CONFIGURATION) {
        }
    }

    public void addAlgorithm(String str, C1922q c1922q, String str2) {
        if (!containsKey(str + "." + str2)) {
            throw new IllegalStateException(d.i("primary key (", str, ".", str2, ") not found"));
        }
        addAlgorithm(str + "." + c1922q, str2);
        addAlgorithm(str + ".OID." + c1922q, str2);
    }
}
