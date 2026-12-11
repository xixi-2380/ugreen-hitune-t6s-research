package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {
        public static String a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb2 = new StringBuilder(bArr.length * 2);
            for (int i3 = 0; i3 < bArr.length; i3++) {
                sb2.append(cArr[(bArr[i3] & Mmi.AU_MMI_START_ROLESWAP) >> 4]);
                sb2.append(cArr[bArr[i3] & 15]);
            }
            return sb2.toString();
        }
    }

    public static String a(Context context) {
        String packageName = context.getPackageName();
        return androidx.compose.foundation.text.o.o(a(context, packageName), ";", packageName);
    }

    public static String[] b(Context context) {
        String packageName = context.getPackageName();
        String[] strArrB = b(context, packageName);
        if (strArrB == null || strArrB.length <= 0) {
            return null;
        }
        int length = strArrB.length;
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = androidx.compose.foundation.text.o.u(new StringBuilder(), strArrB[i3], ";", packageName);
            if (b.f16000a) {
                b.a("mcode" + strArr[i3]);
            }
        }
        return strArr;
    }

    private static String a(Context context, String str) {
        String strA;
        Signature[] signingCertificateHistory;
        SigningInfo signingInfo;
        try {
            if (Build.VERSION.SDK_INT < 28 || (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) == null) {
                signingCertificateHistory = context.getPackageManager().getPackageInfo(str, 64).signatures;
            } else if (signingInfo.hasMultipleSigners()) {
                signingCertificateHistory = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners();
            } else {
                signingCertificateHistory = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            }
            strA = a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signingCertificateHistory[0].toByteArray())));
        } catch (PackageManager.NameNotFoundException e10) {
            b.a("getFingerPrint：" + e10.toString());
            strA = "";
        } catch (CertificateException e11) {
            b.a("getFingerPrint：" + e11.toString());
            strA = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strA != null) {
            for (int i3 = 0; i3 < strA.length(); i3++) {
                stringBuffer.append(strA.charAt(i3));
                if (i3 > 0 && i3 % 2 == 1 && i3 < strA.length() - 1) {
                    stringBuffer.append(":");
                }
            }
        }
        return stringBuffer.toString();
    }

    private static String[] b(Context context, String str) {
        String[] strArr;
        Signature[] signingCertificateHistory;
        SigningInfo signingInfo;
        String[] strArr2 = null;
        try {
            if (Build.VERSION.SDK_INT < 28 || (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) == null) {
                signingCertificateHistory = context.getPackageManager().getPackageInfo(str, 64).signatures;
            } else if (signingInfo.hasMultipleSigners()) {
                signingCertificateHistory = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners();
            } else {
                signingCertificateHistory = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            }
            if (signingCertificateHistory == null || signingCertificateHistory.length <= 0) {
                strArr = null;
            } else {
                strArr = new String[signingCertificateHistory.length];
                for (int i3 = 0; i3 < signingCertificateHistory.length; i3++) {
                    try {
                        strArr[i3] = a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signingCertificateHistory[i3].toByteArray())));
                    } catch (PackageManager.NameNotFoundException e10) {
                        e = e10;
                        b.a("getFingerPrint：" + e.toString());
                    } catch (CertificateException e11) {
                        e = e11;
                        b.a("getFingerPrint：" + e.toString());
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e12) {
            e = e12;
            strArr = null;
        } catch (CertificateException e13) {
            e = e13;
            strArr = null;
        }
        if (strArr != null && strArr.length > 0) {
            strArr2 = new String[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i11 = 0; i11 < strArr[i10].length(); i11++) {
                    stringBuffer.append(strArr[i10].charAt(i11));
                    if (i11 > 0 && i11 % 2 == 1 && i11 < strArr[i10].length() - 1) {
                        stringBuffer.append(":");
                    }
                }
                strArr2[i10] = stringBuffer.toString();
            }
        }
        return strArr2;
    }

    public static String a(X509Certificate x509Certificate) {
        try {
            return a.a(a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e10) {
            b.a("getFingerprintAs：" + e10.toString());
            return null;
        }
    }

    public static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            b.a("generateSHA1：" + e10.toString());
            return null;
        }
    }

    public static String a() {
        return Locale.getDefault().getLanguage();
    }
}
