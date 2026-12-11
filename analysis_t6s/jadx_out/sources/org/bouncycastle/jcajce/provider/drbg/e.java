package org.bouncycastle.jcajce.provider.drbg;

import A.n;
import Dd.k;
import com.google.common.reflect.x;
import java.net.URL;
import java.security.AccessController;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.security.Security;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.util.f;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[][] f36563a = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    public static SP800SecureRandom a(boolean z10) {
        byte[] bArrF;
        byte[] bArrF2;
        int i3 = 256;
        if (f.a("org.bouncycastle.drbg.entropysource") == null) {
            DRBG$HybridSecureRandom dRBG$HybridSecureRandom = new DRBG$HybridSecureRandom();
            byte[] bArrGenerateSeed = dRBG$HybridSecureRandom.generateSeed(16);
            if (z10) {
                byte[] bArrB = h.b("Default");
                byte[] bArr = new byte[8];
                org.bouncycastle.util.d.s(0, Thread.currentThread().getId(), bArr);
                byte[] bArr2 = new byte[8];
                org.bouncycastle.util.d.s(0, System.currentTimeMillis(), bArr2);
                bArrF = org.bouncycastle.util.d.f(bArrB, bArrGenerateSeed, bArr, bArr2);
            } else {
                byte[] bArrB2 = h.b("Nonce");
                byte[] bArr3 = new byte[8];
                org.bouncycastle.util.d.t(0, Thread.currentThread().getId(), bArr3);
                byte[] bArr4 = new byte[8];
                org.bouncycastle.util.d.t(0, System.currentTimeMillis(), bArr4);
                bArrF = org.bouncycastle.util.d.f(bArrB2, bArrGenerateSeed, bArr3, bArr4);
            }
            Jd.a aVar = new Jd.a(dRBG$HybridSecureRandom);
            byte[] bArrB3 = org.bouncycastle.util.d.b(bArrF);
            return new SP800SecureRandom(dRBG$HybridSecureRandom, new n(aVar, i3, 5), new x(2, new k(), dRBG$HybridSecureRandom.generateSeed(32), bArrB3), z10);
        }
        Jd.a aVar2 = (Jd.a) AccessController.doPrivileged(new p121ie.b(f.a("org.bouncycastle.drbg.entropysource"), 1));
        aVar2.getClass();
        n nVar = new n(aVar2, 128, 5);
        if (z10) {
            byte[] bArrF3 = nVar.f();
            byte[] bArrB4 = h.b("Default");
            byte[] bArr5 = new byte[8];
            org.bouncycastle.util.d.s(0, Thread.currentThread().getId(), bArr5);
            byte[] bArr6 = new byte[8];
            org.bouncycastle.util.d.s(0, System.currentTimeMillis(), bArr6);
            bArrF2 = org.bouncycastle.util.d.f(bArrB4, bArrF3, bArr5, bArr6);
        } else {
            byte[] bArrF4 = nVar.f();
            byte[] bArrB5 = h.b("Nonce");
            byte[] bArr7 = new byte[8];
            org.bouncycastle.util.d.t(0, Thread.currentThread().getId(), bArr7);
            byte[] bArr8 = new byte[8];
            org.bouncycastle.util.d.t(0, System.currentTimeMillis(), bArr8);
            bArrF2 = org.bouncycastle.util.d.f(bArrB5, bArrF4, bArr7, bArr8);
        }
        byte[] bArrB6 = org.bouncycastle.util.d.b(bArrF2);
        return new SP800SecureRandom(null, new n(aVar2, i3, 5), new x(2, new k(), org.bouncycastle.util.d.d(nVar.f(), nVar.f()), bArrB6), z10);
    }

    public static SecureRandom b() {
        if (Security.getProperty("securerandom.source") == null) {
            final Object[] objArrC = c();
            return new SecureRandom(objArrC) { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG$CoreSecureRandom
                {
                    super((SecureRandomSpi) objArrC[1], (Provider) objArrC[0]);
                }
            };
        }
        try {
            return new DRBG$URLSeededSecureRandom(new URL(Security.getProperty("securerandom.source")));
        } catch (Exception unused) {
            final Object[] objArrC2 = c();
            return new SecureRandom(objArrC2) { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG$CoreSecureRandom
                {
                    super((SecureRandomSpi) objArrC2[1], (Provider) objArrC2[0]);
                }
            };
        }
    }

    public static final Object[] c() {
        char c = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            String[] strArr = f36563a[i3];
            try {
                return new Object[]{Class.forName(strArr[c]).newInstance(), Class.forName(strArr[1]).newInstance()};
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
