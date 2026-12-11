package org.springframework.security.crypto.encrypt;

import Ce.a;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import p031c5.e;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'GCM' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class AesBytesEncryptor$CipherAlgorithm {
    private static final /* synthetic */ AesBytesEncryptor$CipherAlgorithm[] $VALUES;
    public static final AesBytesEncryptor$CipherAlgorithm CBC;
    public static final AesBytesEncryptor$CipherAlgorithm GCM;
    private a ivGenerator;
    private String name;

    static {
        AesBytesEncryptor$CipherAlgorithm aesBytesEncryptor$CipherAlgorithm = new AesBytesEncryptor$CipherAlgorithm("CBC", 0, "AES/CBC/PKCS5Padding", Be.a.f512a);
        CBC = aesBytesEncryptor$CipherAlgorithm;
        e eVar = new e();
        new SecureRandom();
        AesBytesEncryptor$CipherAlgorithm aesBytesEncryptor$CipherAlgorithm2 = new AesBytesEncryptor$CipherAlgorithm("GCM", 1, "AES/GCM/NoPadding", eVar);
        GCM = aesBytesEncryptor$CipherAlgorithm2;
        $VALUES = new AesBytesEncryptor$CipherAlgorithm[]{aesBytesEncryptor$CipherAlgorithm, aesBytesEncryptor$CipherAlgorithm2};
    }

    private AesBytesEncryptor$CipherAlgorithm(String str, int i3, String str2, a aVar) {
        super(str, i3);
        this.name = str2;
        this.ivGenerator = aVar;
    }

    public static AesBytesEncryptor$CipherAlgorithm valueOf(String str) {
        return (AesBytesEncryptor$CipherAlgorithm) Enum.valueOf(AesBytesEncryptor$CipherAlgorithm.class, str);
    }

    public static AesBytesEncryptor$CipherAlgorithm[] values() {
        return (AesBytesEncryptor$CipherAlgorithm[]) $VALUES.clone();
    }

    public Cipher createCipher() {
        try {
            return Cipher.getInstance(toString());
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalArgumentException("Not a valid encryption algorithm", e10);
        } catch (NoSuchPaddingException e11) {
            throw new IllegalStateException("Should not happen", e11);
        }
    }

    public a defaultIvGenerator() {
        return this.ivGenerator;
    }

    public AlgorithmParameterSpec getParameterSpec(byte[] bArr) {
        return this != CBC ? new GCMParameterSpec(128, bArr) : new IvParameterSpec(bArr);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
