package org.bouncycastle.jcajce.provider.drbg;

import Dd.k;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes5.dex */
class DRBG$HybridSecureRandom extends SecureRandom {
    private final SecureRandom baseRandom;
    private final SP800SecureRandom drbg;
    private final AtomicInteger samples;
    private final AtomicBoolean seedAvailable;

    public DRBG$HybridSecureRandom() {
        super(null, new DRBG$HybridRandomProvider());
        this.seedAvailable = new AtomicBoolean(false);
        this.samples = new AtomicInteger(0);
        SecureRandom secureRandomB = ((Boolean) AccessController.doPrivileged(new a(0))).booleanValue() ? (SecureRandom) AccessController.doPrivileged(new a(1)) : e.b();
        this.baseRandom = secureRandomB;
        this.drbg = new SP800SecureRandom(null, new c(this, 256), new com.ugreen.unisdk.h6magic.jl.operate.c(1, new Hd.a(new k()), secureRandomB.generateSeed(32), org.bouncycastle.util.d.b(h.b("Bouncy Castle Hybrid Entropy Source"))), false);
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i3) {
        byte[] bArr = new byte[i3];
        if (this.samples.getAndIncrement() > 20 && this.seedAvailable.getAndSet(false)) {
            this.samples.set(0);
            this.drbg.reseed(null);
        }
        this.drbg.nextBytes(bArr);
        return bArr;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void setSeed(long j) {
        SP800SecureRandom sP800SecureRandom = this.drbg;
        if (sP800SecureRandom != null) {
            sP800SecureRandom.setSeed(j);
        }
    }

    @Override // java.security.SecureRandom
    public void setSeed(byte[] bArr) {
        SP800SecureRandom sP800SecureRandom = this.drbg;
        if (sP800SecureRandom != null) {
            sP800SecureRandom.setSeed(bArr);
        }
    }
}
