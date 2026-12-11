package com.baidu.mshield.b.f;

import android.content.pm.Signature;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static Certificate[] a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(jarFile.getInputStream(jarEntry));
            do {
                try {
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        com.baidu.mshield.b.c.a.a(th);
                        return new Certificate[0];
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                    }
                }
            } while (bufferedInputStream2.read(bArr, 0, bArr.length) != -1);
            Certificate[] certificates = jarEntry != null ? jarEntry.getCertificates() : null;
            try {
                bufferedInputStream2.close();
            } catch (IOException unused2) {
            }
            return certificates;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static PublicKey a(Signature signature) {
        ByteArrayInputStream byteArrayInputStream;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
            try {
                PublicKey publicKey = certificateFactory.generateCertificate(byteArrayInputStream).getPublicKey();
                try {
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return publicKey;
            } catch (Throwable th) {
                th = th;
                try {
                    com.baidu.mshield.b.c.a.a(th);
                    return null;
                } finally {
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
    }

    public static PublicKey a(String str) {
        JarFile jarFile;
        int i3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArr = new byte[8192];
            jarFile = new JarFile(str);
            try {
                Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                Certificate[] certificateArr = null;
                loop0: while (true) {
                    if (enumerationEntries.hasMoreElements()) {
                        JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                        if (!jarEntryNextElement.isDirectory() && !jarEntryNextElement.getName().startsWith("META-INF/")) {
                            Certificate[] certificateArrA = a(jarFile, jarEntryNextElement, bArr);
                            if (certificateArrA != null && certificateArrA.length != 0) {
                                if (certificateArr == null) {
                                    certificateArr = certificateArrA;
                                } else {
                                    for (Certificate certificate : certificateArr) {
                                        while (true) {
                                            if (i3 >= certificateArrA.length) {
                                                break loop0;
                                            }
                                            i3 = (certificate == null || !certificate.equals(certificateArrA[i3])) ? i3 + 1 : 0;
                                        }
                                        if (certificateArr.length != certificateArrA.length) {
                                            break loop0;
                                        }
                                    }
                                }
                            }
                            jarFile.close();
                            try {
                                jarFile.close();
                            } catch (IOException unused) {
                            }
                            return null;
                        }
                    } else {
                        if (certificateArr == null || certificateArr.length <= 0) {
                            try {
                                jarFile.close();
                            } catch (IOException unused2) {
                            }
                            return null;
                        }
                        PublicKey publicKey = certificateArr[0].getPublicKey();
                        try {
                            jarFile.close();
                        } catch (IOException unused3) {
                        }
                        return publicKey;
                    }
                }
                jarFile.close();
                try {
                    jarFile.close();
                } catch (IOException unused4) {
                }
                return null;
            } catch (Throwable unused5) {
                if (jarFile != null) {
                    try {
                        jarFile.close();
                    } catch (IOException unused6) {
                    }
                }
                return null;
            }
        } catch (Throwable unused7) {
            jarFile = null;
        }
    }
}
