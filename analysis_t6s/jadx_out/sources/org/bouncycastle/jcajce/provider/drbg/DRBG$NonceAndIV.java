package org.bouncycastle.jcajce.provider.drbg;

import java.security.SecureRandom;
import java.security.SecureRandomSpi;

/* JADX INFO: loaded from: classes5.dex */
public class DRBG$NonceAndIV extends SecureRandomSpi {
    private static final SecureRandom random = e.a(false);

    @Override // java.security.SecureRandomSpi
    public byte[] engineGenerateSeed(int i3) {
        return random.generateSeed(i3);
    }

    @Override // java.security.SecureRandomSpi
    public void engineNextBytes(byte[] bArr) {
        random.nextBytes(bArr);
    }

    @Override // java.security.SecureRandomSpi
    public void engineSetSeed(byte[] bArr) {
        random.setSeed(bArr);
    }
}
