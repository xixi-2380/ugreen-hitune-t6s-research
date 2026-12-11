package org.bouncycastle.crypto.prng;

import Jd.b;
import Kd.c;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class SP800SecureRandom extends SecureRandom {
    private c drbg;
    private final b drbgProvider;
    private final Jd.c entropySource;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    public SP800SecureRandom(SecureRandom secureRandom, Jd.c cVar, b bVar, boolean z10) {
        this.randomSource = secureRandom;
        this.entropySource = cVar;
        this.drbgProvider = bVar;
        this.predictionResistant = z10;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i3) {
        Jd.c cVar = this.entropySource;
        byte[] bArr = new byte[i3];
        if (i3 * 8 <= cVar.j()) {
            System.arraycopy(cVar.f(), 0, bArr, 0, i3);
            return bArr;
        }
        int iJ = cVar.j() / 8;
        for (int i10 = 0; i10 < i3; i10 += iJ) {
            byte[] bArrF = cVar.f();
            int i11 = i3 - i10;
            if (bArrF.length <= i11) {
                System.arraycopy(bArrF, 0, bArr, i10, bArrF.length);
            } else {
                System.arraycopy(bArrF, 0, bArr, i10, i11);
            }
        }
        return bArr;
    }

    @Override // java.security.SecureRandom
    public String getAlgorithm() {
        return this.drbgProvider.getAlgorithm();
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.drbg == null) {
                    this.drbg = this.drbgProvider.d(this.entropySource);
                }
                if (this.drbg.a(bArr, this.predictionResistant) < 0) {
                    this.drbg.b(null);
                    this.drbg.a(bArr, this.predictionResistant);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void reseed(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.drbg == null) {
                    this.drbg = this.drbgProvider.d(this.entropySource);
                }
                this.drbg.b(bArr);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void setSeed(long j) {
        synchronized (this) {
            try {
                SecureRandom secureRandom = this.randomSource;
                if (secureRandom != null) {
                    secureRandom.setSeed(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.SecureRandom
    public void setSeed(byte[] bArr) {
        synchronized (this) {
            try {
                SecureRandom secureRandom = this.randomSource;
                if (secureRandom != null) {
                    secureRandom.setSeed(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
