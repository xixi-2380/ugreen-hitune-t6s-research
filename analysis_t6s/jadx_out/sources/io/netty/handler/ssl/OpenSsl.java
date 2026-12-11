package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.handler.ssl.util.SelfSignedCertificate;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.Library;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.apache.commons.codec.language.bm.Rule;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class OpenSsl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Set<String> AVAILABLE_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
    static final List<String> DEFAULT_CIPHERS;
    static final Set<String> SUPPORTED_PROTOCOLS_SET;
    private static final boolean SUPPORTS_HOSTNAME_VALIDATION;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    private static final Throwable UNAVAILABILITY_CAUSE;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) OpenSsl.class);

    /* JADX WARN: Code duplicated, block: B:100:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee A[Catch: all -> 0x00f2, TryCatch #8 {all -> 0x00f2, blocks: (B:59:0x00e7, B:61:0x00ee, B:65:0x00f6), top: B:130:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6 A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #8 {all -> 0x00f2, blocks: (B:59:0x00e7, B:61:0x00ee, B:65:0x00f6), top: B:130:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0113 A[Catch: all -> 0x0117, TryCatch #12 {all -> 0x0117, blocks: (B:76:0x010c, B:78:0x0113, B:82:0x011d, B:83:0x0120), top: B:136:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:82:0x011d A[Catch: all -> 0x0117, TryCatch #12 {all -> 0x0117, blocks: (B:76:0x010c, B:78:0x0113, B:82:0x011d, B:83:0x0120), top: B:136:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0155 A[LOOP:1: B:92:0x014f->B:94:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b1  */
    static {
        char c;
        boolean z10;
        boolean z11;
        LinkedHashSet linkedHashSet;
        List<String> listUnmodifiableList;
        LinkedHashSet linkedHashSet2;
        Set<String> setUnmodifiableSet;
        InternalLogger internalLogger;
        char c10;
        long bio;
        SelfSignedCertificate selfSignedCertificate;
        char c11;
        boolean zBooleanValue = false;
        selfSignedCertificate = null;
        selfSignedCertificate = null;
        SelfSignedCertificate selfSignedCertificate2 = null;
        try {
            Class.forName("io.netty.internal.tcnative.SSL", false, OpenSsl.class.getClassLoader());
            th = null;
        } catch (ClassNotFoundException e10) {
            th = e10;
            logger.debug("netty-tcnative not in the classpath; OpenSslEngine will be unavailable.");
        }
        if (th == null) {
            try {
                loadTcNative();
            } catch (Throwable th) {
                th = th;
                logger.debug("Failed to load netty-tcnative; OpenSslEngine will be unavailable, unless the application has already loaded the symbols by some other means. See http://netty.io/wiki/forked-tomcat-native.html for more information.", (Throwable) th);
            }
            ClassNotFoundException classNotFoundException = th;
            try {
                initializeTcNative();
                th = null;
            } catch (Throwable th2) {
                if (classNotFoundException == null) {
                    classNotFoundException = th2;
                }
                logger.debug("Failed to initialize netty-tcnative; OpenSslEngine will be unavailable. See http://netty.io/wiki/forked-tomcat-native.html for more information.", (Throwable) th2);
                th = classNotFoundException;
            }
        }
        UNAVAILABILITY_CAUSE = th;
        if (th != null) {
            DEFAULT_CIPHERS = Collections.EMPTY_LIST;
            Set<String> set = Collections.EMPTY_SET;
            AVAILABLE_OPENSSL_CIPHER_SUITES = set;
            AVAILABLE_JAVA_CIPHER_SUITES = set;
            AVAILABLE_CIPHER_SUITES = set;
            SUPPORTS_KEYMANAGER_FACTORY = false;
            SUPPORTS_HOSTNAME_VALIDATION = false;
            USE_KEYMANAGER_FACTORY = false;
            SUPPORTED_PROTOCOLS_SET = set;
            SUPPORTS_OCSP = false;
            return;
        }
        logger.debug("netty-tcnative using native library: {}", SSL.versionString());
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet(128);
        try {
            try {
                long jMake = SSLContext.make(31, 1);
                try {
                    SSLContext.setCipherSuite(jMake, Rule.ALL);
                    long jNewSSL = SSL.newSSL(jMake, true);
                    try {
                        for (String str : SSL.getCiphers(jNewSSL)) {
                            try {
                                if (str != null && !str.isEmpty() && !linkedHashSet3.contains(str)) {
                                    linkedHashSet3.add(str);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c10 = 0;
                                bio = 0;
                                try {
                                    SSL.freeSSL(jNewSSL);
                                    if (bio != 0) {
                                        SSL.freeBIO(bio);
                                    }
                                    if (selfSignedCertificate2 != null) {
                                        selfSignedCertificate2.delete();
                                    }
                                    throw th;
                                } catch (Throwable th4) {
                                    th = th4;
                                    SSLContext.free(jMake);
                                    throw th;
                                }
                            }
                        }
                        try {
                            SSL.setHostNameValidation(jNewSSL, 0, "netty.io");
                            z10 = true;
                        } catch (Throwable unused) {
                            logger.debug("Hostname Verification not supported.");
                            z10 = false;
                        }
                        try {
                            selfSignedCertificate = new SelfSignedCertificate();
                            try {
                                bio = ReferenceCountedOpenSslContext.toBIO(selfSignedCertificate.cert());
                                try {
                                    SSL.setCertificateChainBio(jNewSSL, bio, false);
                                    try {
                                        try {
                                            zBooleanValue = ((Boolean) AccessController.doPrivileged(new PrivilegedAction<Boolean>() { // from class: io.netty.handler.ssl.OpenSsl.1
                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // java.security.PrivilegedAction
                                                public Boolean run() {
                                                    return Boolean.valueOf(SystemPropertyUtil.getBoolean("io.netty.handler.ssl.openssl.useKeyManagerFactory", true));
                                                }
                                            })).booleanValue();
                                        } catch (Throwable unused2) {
                                            logger.debug("Failed to get useKeyManagerFactory system property.");
                                            zBooleanValue = false;
                                        }
                                        c11 = 0;
                                        z11 = true;
                                    } catch (Throwable unused3) {
                                        selfSignedCertificate2 = selfSignedCertificate;
                                        z11 = true;
                                        try {
                                            c10 = 0;
                                            try {
                                                logger.debug("KeyManagerFactory not supported.");
                                                selfSignedCertificate = selfSignedCertificate2;
                                                zBooleanValue = false;
                                                c11 = c10;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                SSL.freeSSL(jNewSSL);
                                                if (bio != 0) {
                                                    SSL.freeBIO(bio);
                                                }
                                                if (selfSignedCertificate2 != null) {
                                                    selfSignedCertificate2.delete();
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            c10 = 0;
                                        }
                                    }
                                } catch (Throwable unused4) {
                                    selfSignedCertificate2 = selfSignedCertificate;
                                    z11 = false;
                                }
                            } catch (Throwable unused5) {
                                selfSignedCertificate2 = selfSignedCertificate;
                                z11 = false;
                                bio = 0;
                                c10 = 0;
                                logger.debug("KeyManagerFactory not supported.");
                                selfSignedCertificate = selfSignedCertificate2;
                                zBooleanValue = false;
                                c11 = c10;
                                SSL.freeSSL(jNewSSL);
                                if (bio != 0) {
                                    SSL.freeBIO(bio);
                                }
                                if (selfSignedCertificate != null) {
                                    selfSignedCertificate.delete();
                                }
                                SSLContext.free(jMake);
                                c = c11;
                                Set<String> setUnmodifiableSet2 = Collections.unmodifiableSet(linkedHashSet3);
                                AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet2;
                                linkedHashSet = new LinkedHashSet(setUnmodifiableSet2.size() * 2);
                                for (String str2 : setUnmodifiableSet2) {
                                    linkedHashSet.add(CipherSuiteConverter.toJava(str2, SSLSocketFactoryFactory.DEFAULT_PROTOCOL));
                                    linkedHashSet.add(CipherSuiteConverter.toJava(str2, "SSL"));
                                }
                                SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                                SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
                                listUnmodifiableList = Collections.unmodifiableList(arrayList);
                                DEFAULT_CIPHERS = listUnmodifiableList;
                                Set<String> setUnmodifiableSet3 = Collections.unmodifiableSet(linkedHashSet);
                                AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet3;
                                Set<String> set2 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                                LinkedHashSet linkedHashSet4 = new LinkedHashSet(setUnmodifiableSet3.size() + set2.size());
                                linkedHashSet4.addAll(set2);
                                linkedHashSet4.addAll(setUnmodifiableSet3);
                                AVAILABLE_CIPHER_SUITES = linkedHashSet4;
                                SUPPORTS_KEYMANAGER_FACTORY = z11;
                                SUPPORTS_HOSTNAME_VALIDATION = z10;
                                USE_KEYMANAGER_FACTORY = zBooleanValue;
                                linkedHashSet2 = new LinkedHashSet(6);
                                linkedHashSet2.add("SSLv2Hello");
                                if (doesSupportProtocol(1)) {
                                    linkedHashSet2.add("SSLv2");
                                }
                                if (doesSupportProtocol(2)) {
                                    linkedHashSet2.add("SSLv3");
                                }
                                if (doesSupportProtocol(4)) {
                                    linkedHashSet2.add("TLSv1");
                                }
                                if (doesSupportProtocol(8)) {
                                    linkedHashSet2.add("TLSv1.1");
                                }
                                if (doesSupportProtocol(16)) {
                                    linkedHashSet2.add("TLSv1.2");
                                }
                                setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
                                SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
                                SUPPORTS_OCSP = doesSupportOcsp();
                                internalLogger = logger;
                                if (internalLogger.isDebugEnabled()) {
                                    Set[] setArr = new Set[1];
                                    setArr[c] = setUnmodifiableSet;
                                    internalLogger.debug("Supported protocols (OpenSSL): {} ", Arrays.asList(setArr));
                                    internalLogger.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
                                }
                            }
                        } catch (Throwable unused6) {
                        }
                        try {
                            SSL.freeSSL(jNewSSL);
                            if (bio != 0) {
                                SSL.freeBIO(bio);
                            }
                            if (selfSignedCertificate != null) {
                                selfSignedCertificate.delete();
                            }
                            SSLContext.free(jMake);
                            c = c11;
                        } catch (Throwable th7) {
                            th = th7;
                            SSLContext.free(jMake);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        c10 = 0;
                        bio = 0;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Exception e11) {
                e = e11;
                c = 0;
                zBooleanValue = false;
                z10 = false;
                z11 = false;
                logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
            }
        } catch (Exception e12) {
            e = e12;
            logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
        }
        Set<String> setUnmodifiableSet4 = Collections.unmodifiableSet(linkedHashSet3);
        AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet4;
        linkedHashSet = new LinkedHashSet(setUnmodifiableSet4.size() * 2);
        while (r0.hasNext()) {
            linkedHashSet.add(CipherSuiteConverter.toJava(str2, SSLSocketFactoryFactory.DEFAULT_PROTOCOL));
            linkedHashSet.add(CipherSuiteConverter.toJava(str2, "SSL"));
        }
        SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
        SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
        listUnmodifiableList = Collections.unmodifiableList(arrayList);
        DEFAULT_CIPHERS = listUnmodifiableList;
        Set<String> setUnmodifiableSet5 = Collections.unmodifiableSet(linkedHashSet);
        AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet5;
        Set<String> set3 = AVAILABLE_OPENSSL_CIPHER_SUITES;
        LinkedHashSet linkedHashSet5 = new LinkedHashSet(setUnmodifiableSet5.size() + set3.size());
        linkedHashSet5.addAll(set3);
        linkedHashSet5.addAll(setUnmodifiableSet5);
        AVAILABLE_CIPHER_SUITES = linkedHashSet5;
        SUPPORTS_KEYMANAGER_FACTORY = z11;
        SUPPORTS_HOSTNAME_VALIDATION = z10;
        USE_KEYMANAGER_FACTORY = zBooleanValue;
        linkedHashSet2 = new LinkedHashSet(6);
        linkedHashSet2.add("SSLv2Hello");
        if (doesSupportProtocol(1)) {
            linkedHashSet2.add("SSLv2");
        }
        if (doesSupportProtocol(2)) {
            linkedHashSet2.add("SSLv3");
        }
        if (doesSupportProtocol(4)) {
            linkedHashSet2.add("TLSv1");
        }
        if (doesSupportProtocol(8)) {
            linkedHashSet2.add("TLSv1.1");
        }
        if (doesSupportProtocol(16)) {
            linkedHashSet2.add("TLSv1.2");
        }
        setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
        SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
        SUPPORTS_OCSP = doesSupportOcsp();
        internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            Set[] setArr2 = new Set[1];
            setArr2[c] = setUnmodifiableSet;
            internalLogger.debug("Supported protocols (OpenSSL): {} ", Arrays.asList(setArr2));
            internalLogger.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
        }
    }

    private OpenSsl() {
    }

    @Deprecated
    public static Set<String> availableCipherSuites() {
        return availableOpenSslCipherSuites();
    }

    public static Set<String> availableJavaCipherSuites() {
        return AVAILABLE_JAVA_CIPHER_SUITES;
    }

    public static Set<String> availableOpenSslCipherSuites() {
        return AVAILABLE_OPENSSL_CIPHER_SUITES;
    }

    private static boolean doesSupportOcsp() throws Throwable {
        long jMake;
        if (version() >= 268443648) {
            try {
                jMake = SSLContext.make(16, 1);
                try {
                    SSLContext.enableOcsp(jMake, false);
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    return true;
                } catch (Exception unused) {
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                jMake = -1;
            } catch (Throwable th2) {
                th = th2;
                jMake = -1;
            }
        }
        return false;
    }

    private static boolean doesSupportProtocol(int i3) {
        try {
            long jMake = SSLContext.make(i3, 2);
            if (jMake != -1) {
                SSLContext.free(jMake);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ensureAvailability() {
        Throwable th = UNAVAILABILITY_CAUSE;
        if (th != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th));
        }
    }

    private static boolean initializeTcNative() throws Exception {
        return Library.initialize();
    }

    public static boolean isAlpnSupported() {
        return ((long) version()) >= 268443648;
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    public static boolean isCipherSuiteAvailable(String str) {
        String openSsl = CipherSuiteConverter.toOpenSsl(str);
        if (openSsl != null) {
            str = openSsl;
        }
        return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(str);
    }

    public static boolean isOcspSupported() {
        return SUPPORTS_OCSP;
    }

    private static void loadTcNative() throws Exception {
        String strNormalizedOs = PlatformDependent.normalizedOs();
        String strNormalizedArch = PlatformDependent.normalizedArch();
        LinkedHashSet linkedHashSet = new LinkedHashSet(4);
        linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch);
        if ("linux".equalsIgnoreCase(strNormalizedOs)) {
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch + "_fedora");
        }
        linkedHashSet.add("netty_tcnative_" + strNormalizedArch);
        linkedHashSet.add("netty_tcnative");
        NativeLibraryLoader.loadFirstAvailable(SSL.class.getClassLoader(), (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
    }

    public static long memoryAddress(ByteBuf byteBuf) {
        return byteBuf.hasMemoryAddress() ? byteBuf.memoryAddress() : Buffer.address(byteBuf.nioBuffer());
    }

    public static void releaseIfNeeded(ReferenceCounted referenceCounted) {
        if (referenceCounted.refCnt() > 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
    }

    public static boolean supportsHostnameValidation() {
        return SUPPORTS_HOSTNAME_VALIDATION;
    }

    public static boolean supportsKeyManagerFactory() {
        return SUPPORTS_KEYMANAGER_FACTORY;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    public static boolean useKeyManagerFactory() {
        return USE_KEYMANAGER_FACTORY;
    }

    public static int version() {
        if (isAvailable()) {
            return SSL.version();
        }
        return -1;
    }

    public static String versionString() {
        if (isAvailable()) {
            return SSL.versionString();
        }
        return null;
    }
}
