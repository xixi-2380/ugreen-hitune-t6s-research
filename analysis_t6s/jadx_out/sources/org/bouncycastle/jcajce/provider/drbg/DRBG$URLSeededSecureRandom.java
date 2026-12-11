package org.bouncycastle.jcajce.provider.drbg;

import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
class DRBG$URLSeededSecureRandom extends SecureRandom {
    private final InputStream seedStream;

    public DRBG$URLSeededSecureRandom(URL url) {
        super(null, new DRBG$HybridRandomProvider());
        this.seedStream = (InputStream) AccessController.doPrivileged(new p121ie.a(1, url));
    }

    private int privilegedRead(byte[] bArr, int i3, int i10) {
        return ((Integer) AccessController.doPrivileged(new d(this, bArr, i3, i10))).intValue();
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i3) {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = new byte[i3];
                int i10 = 0;
                while (i10 != i3) {
                    int iPrivilegedRead = privilegedRead(bArr, i10, i3 - i10);
                    if (iPrivilegedRead <= -1) {
                        break;
                    }
                    i10 += iPrivilegedRead;
                }
                if (i10 != i3) {
                    throw new InternalError("unable to fully read random source");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void setSeed(long j) {
    }

    @Override // java.security.SecureRandom
    public void setSeed(byte[] bArr) {
    }
}
