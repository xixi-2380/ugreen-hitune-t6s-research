package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.CertificateRequestedCallback;
import io.netty.internal.tcnative.SSL;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.X509KeyManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class OpenSslKeyMaterialManager {
    private static final Map<String, String> KEY_TYPES;
    static final String KEY_TYPE_DH_RSA = "DH_RSA";
    static final String KEY_TYPE_EC = "EC";
    static final String KEY_TYPE_EC_EC = "EC_EC";
    static final String KEY_TYPE_EC_RSA = "EC_RSA";
    static final String KEY_TYPE_RSA = "RSA";
    private final X509KeyManager keyManager;
    private final String password;

    static {
        HashMap map = new HashMap();
        KEY_TYPES = map;
        map.put(KEY_TYPE_RSA, KEY_TYPE_RSA);
        map.put("DHE_RSA", KEY_TYPE_RSA);
        map.put("ECDHE_RSA", KEY_TYPE_RSA);
        map.put("ECDHE_ECDSA", KEY_TYPE_EC);
        map.put("ECDH_RSA", KEY_TYPE_EC_RSA);
        map.put("ECDH_ECDSA", KEY_TYPE_EC_EC);
        map.put(KEY_TYPE_DH_RSA, KEY_TYPE_DH_RSA);
    }

    public OpenSslKeyMaterialManager(X509KeyManager x509KeyManager, String str) {
        this.keyManager = x509KeyManager;
        this.password = str;
    }

    public String chooseClientAlias(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String[] strArr, X500Principal[] x500PrincipalArr) {
        return this.keyManager.chooseClientAlias(strArr, x500PrincipalArr, null);
    }

    public String chooseServerAlias(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String str) {
        return this.keyManager.chooseServerAlias(str, null, null);
    }

    public CertificateRequestedCallback.KeyMaterial keyMaterial(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String[] strArr, X500Principal[] x500PrincipalArr) throws Throwable {
        long bio;
        long x509Chain;
        long j;
        long j2;
        long privateKey;
        long bio2;
        String strChooseClientAlias = chooseClientAlias(referenceCountedOpenSslEngine, strArr, x500PrincipalArr);
        long j3 = 0;
        try {
            try {
                X509Certificate[] certificateChain = this.keyManager.getCertificateChain(strChooseClientAlias);
                if (certificateChain != null && certificateChain.length != 0) {
                    PrivateKey privateKey2 = this.keyManager.getPrivateKey(strChooseClientAlias);
                    bio = ReferenceCountedOpenSslContext.toBIO(certificateChain);
                    try {
                        x509Chain = SSL.parseX509Chain(bio);
                        if (privateKey2 != null) {
                            try {
                                bio2 = ReferenceCountedOpenSslContext.toBIO(privateKey2);
                                try {
                                    privateKey = SSL.parsePrivateKey(bio2, this.password);
                                } catch (SSLException e10) {
                                    e = e10;
                                    throw e;
                                } catch (Exception e11) {
                                    e = e11;
                                    throw new SSLException(e);
                                } catch (Throwable th) {
                                    th = th;
                                    privateKey = 0;
                                    j3 = bio2;
                                    ReferenceCountedOpenSslContext.freeBio(j3);
                                    ReferenceCountedOpenSslContext.freeBio(bio);
                                    SSL.freePrivateKey(privateKey);
                                    SSL.freeX509Chain(x509Chain);
                                    throw th;
                                }
                            } catch (SSLException e12) {
                                throw e12;
                            } catch (Exception e13) {
                                e = e13;
                                throw new SSLException(e);
                            } catch (Throwable th2) {
                                th = th2;
                                privateKey = 0;
                                ReferenceCountedOpenSslContext.freeBio(j3);
                                ReferenceCountedOpenSslContext.freeBio(bio);
                                SSL.freePrivateKey(privateKey);
                                SSL.freeX509Chain(x509Chain);
                                throw th;
                            }
                        } else {
                            bio2 = 0;
                            privateKey = 0;
                        }
                        try {
                            CertificateRequestedCallback.KeyMaterial keyMaterial = new CertificateRequestedCallback.KeyMaterial(x509Chain, privateKey);
                            ReferenceCountedOpenSslContext.freeBio(bio2);
                            ReferenceCountedOpenSslContext.freeBio(bio);
                            SSL.freePrivateKey(0L);
                            SSL.freeX509Chain(0L);
                            return keyMaterial;
                        } catch (SSLException e14) {
                            e = e14;
                            throw e;
                        } catch (Exception e15) {
                            e = e15;
                            throw new SSLException(e);
                        } catch (Throwable th3) {
                            th = th3;
                            j3 = bio2;
                            ReferenceCountedOpenSslContext.freeBio(j3);
                            ReferenceCountedOpenSslContext.freeBio(bio);
                            SSL.freePrivateKey(privateKey);
                            SSL.freeX509Chain(x509Chain);
                            throw th;
                        }
                    } catch (SSLException e16) {
                        e = e16;
                        j2 = 0;
                        throw e;
                    } catch (Exception e17) {
                        e = e17;
                        j = 0;
                        throw new SSLException(e);
                    } catch (Throwable th4) {
                        th = th4;
                        x509Chain = 0;
                        privateKey = x509Chain;
                        ReferenceCountedOpenSslContext.freeBio(j3);
                        ReferenceCountedOpenSslContext.freeBio(bio);
                        SSL.freePrivateKey(privateKey);
                        SSL.freeX509Chain(x509Chain);
                        throw th;
                    }
                }
                ReferenceCountedOpenSslContext.freeBio(0L);
                ReferenceCountedOpenSslContext.freeBio(0L);
                SSL.freePrivateKey(0L);
                SSL.freeX509Chain(0L);
                return null;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (SSLException e18) {
            e = e18;
            j2 = 0;
        } catch (Exception e19) {
            e = e19;
            j = 0;
        } catch (Throwable th6) {
            th = th6;
            bio = 0;
            x509Chain = 0;
        }
    }

    public void setKeyMaterial(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) throws Throwable {
        String strChooseServerAlias;
        long jSslPointer = referenceCountedOpenSslEngine.sslPointer();
        String[] strArrAuthenticationMethods = SSL.authenticationMethods(jSslPointer);
        HashSet hashSet = new HashSet(strArrAuthenticationMethods.length);
        for (String str : strArrAuthenticationMethods) {
            String str2 = KEY_TYPES.get(str);
            if (str2 != null && (strChooseServerAlias = chooseServerAlias(referenceCountedOpenSslEngine, str2)) != null && hashSet.add(strChooseServerAlias)) {
                setKeyMaterial(jSslPointer, strChooseServerAlias);
            }
        }
    }

    private void setKeyMaterial(long j, String str) throws Throwable {
        long j2;
        long bio;
        long bio2 = 0;
        try {
            try {
                X509Certificate[] certificateChain = this.keyManager.getCertificateChain(str);
                if (certificateChain != null && certificateChain.length != 0) {
                    PrivateKey privateKey = this.keyManager.getPrivateKey(str);
                    ByteBufAllocator byteBufAllocator = ByteBufAllocator.DEFAULT;
                    PemEncoded pem = PemX509Certificate.toPEM(byteBufAllocator, true, certificateChain);
                    try {
                        bio = ReferenceCountedOpenSslContext.toBIO(byteBufAllocator, pem.retain());
                        try {
                            long bio3 = ReferenceCountedOpenSslContext.toBIO(byteBufAllocator, pem.retain());
                            if (privateKey != null) {
                                try {
                                    bio2 = ReferenceCountedOpenSslContext.toBIO(privateKey);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        pem.release();
                                        throw th;
                                    } catch (SSLException e10) {
                                        throw e10;
                                    } catch (Exception e11) {
                                        e = e11;
                                        throw new SSLException(e);
                                    }
                                }
                            }
                            long j3 = bio2;
                            try {
                                bio2 = bio3;
                                try {
                                    SSL.setCertificateBio(j, bio, j3, this.password);
                                    SSL.setCertificateChainBio(j, bio2, true);
                                    try {
                                        pem.release();
                                        ReferenceCountedOpenSslContext.freeBio(j3);
                                        ReferenceCountedOpenSslContext.freeBio(bio);
                                    } catch (SSLException e12) {
                                        throw e12;
                                    } catch (Exception e13) {
                                        e = e13;
                                        throw new SSLException(e);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j2 = bio2;
                                        bio2 = j3;
                                        ReferenceCountedOpenSslContext.freeBio(bio2);
                                        ReferenceCountedOpenSslContext.freeBio(bio);
                                        ReferenceCountedOpenSslContext.freeBio(j2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    pem.release();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } else {
                    ReferenceCountedOpenSslContext.freeBio(0L);
                    ReferenceCountedOpenSslContext.freeBio(0L);
                }
                ReferenceCountedOpenSslContext.freeBio(bio2);
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (SSLException e14) {
        } catch (Exception e15) {
            e = e15;
        } catch (Throwable th8) {
            th = th8;
            j2 = 0;
            bio = 0;
        }
    }
}
