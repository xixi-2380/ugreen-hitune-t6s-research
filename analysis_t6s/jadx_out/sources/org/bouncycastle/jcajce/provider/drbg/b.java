package org.bouncycastle.jcajce.provider.drbg;

import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f36556b;

    public b(c cVar, int i3) {
        this.f36556b = cVar;
        this.f36555a = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3;
        int i10;
        c cVar = this.f36556b;
        DRBG$HybridSecureRandom dRBG$HybridSecureRandom = cVar.f36559d;
        String strA = f.a("org.bouncycastle.drbg.gather_pause_secs");
        long j = 5000;
        if (strA != null) {
            try {
                j = Long.parseLong(strA) * 1000;
            } catch (Exception unused) {
            }
        }
        int i11 = this.f36555a;
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (true) {
            i3 = cVar.f36557a;
            i10 = i3 / 8;
            if (i12 >= i10) {
                break;
            }
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
            byte[] bArrGenerateSeed = dRBG$HybridSecureRandom.baseRandom.generateSeed(8);
            System.arraycopy(bArrGenerateSeed, 0, bArr, i12 * 8, bArrGenerateSeed.length);
            i12++;
        }
        int i13 = i3 - (i10 * 8);
        if (i13 != 0) {
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused3) {
                Thread.currentThread().interrupt();
            }
            byte[] bArrGenerateSeed2 = dRBG$HybridSecureRandom.baseRandom.generateSeed(i13);
            System.arraycopy(bArrGenerateSeed2, 0, bArr, i11 - bArrGenerateSeed2.length, bArrGenerateSeed2.length);
        }
        cVar.f36558b.set(bArr);
        dRBG$HybridSecureRandom.seedAvailable.set(true);
    }
}
