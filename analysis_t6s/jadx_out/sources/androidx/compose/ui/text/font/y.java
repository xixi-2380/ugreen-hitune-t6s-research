package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.google.android.exoplayer2.AbstractC1141j;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements x {
    public static Typeface a(String str, s sVar, int i3) {
        if (i3 == 0 && kotlin.jvm.internal.h.b(sVar, s.c) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), sVar.f12268a, i3 == 1);
    }

    @Override // androidx.compose.ui.text.font.x
    public Typeface b(t tVar, s sVar, int i3) {
        tVar.getClass();
        return a("sans-serif", sVar, i3);
    }

    public String c(String str) {
        try {
            SecretKey secretKeyD = d();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeyD);
            byte[] bytes = str.getBytes(kotlin.text.c.f35000a);
            kotlin.jvm.internal.h.f(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            byte[] iv = cipher.getIV();
            byte[] bArr = new byte[iv.length + 1 + bArrDoFinal.length];
            bArr[0] = (byte) iv.length;
            System.arraycopy(iv, 0, bArr, 1, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr, iv.length + 1, bArrDoFinal.length);
            return Base64.encodeToString(bArr, 2);
        } catch (Exception e10) {
            boolean z10 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("encrypt failed: ", e10.getMessage(), "SecureCryptoManager");
            return null;
        }
    }

    public SecretKey d() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("ugreen_ai_license_aes256gcm_key", null);
        if (entry != null) {
            SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            kotlin.jvm.internal.h.f(secretKey, "getSecretKey(...)");
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        KeyGenParameterSpec.Builder randomizedEncryptionRequired = new KeyGenParameterSpec.Builder("ugreen_ai_license_aes256gcm_key", 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(true);
        kotlin.jvm.internal.h.f(randomizedEncryptionRequired, "setRandomizedEncryptionRequired(...)");
        try {
            randomizedEncryptionRequired.setIsStrongBoxBacked(true);
            keyGenerator.init(randomizedEncryptionRequired.build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            kotlin.jvm.internal.h.f(secretKeyGenerateKey, "generateKey(...)");
            return secretKeyGenerateKey;
        } catch (Exception unused) {
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("ugreen_ai_license_aes256gcm_key", 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(true).build();
            kotlin.jvm.internal.h.f(keyGenParameterSpecBuild, "build(...)");
            keyGenerator.init(keyGenParameterSpecBuild);
            SecretKey secretKeyGenerateKey2 = keyGenerator.generateKey();
            kotlin.jvm.internal.h.f(secretKeyGenerateKey2, "generateKey(...)");
            return secretKeyGenerateKey2;
        }
    }

    @Override // androidx.compose.ui.text.font.x
    public Typeface k(s sVar, int i3) {
        return a(null, sVar, i3);
    }
}
