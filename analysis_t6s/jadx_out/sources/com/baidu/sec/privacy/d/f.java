package com.baidu.sec.privacy.d;

import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static byte[] a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr);
            } catch (Throwable th) {
                c.a(th);
            }
        }
        return null;
    }
}
