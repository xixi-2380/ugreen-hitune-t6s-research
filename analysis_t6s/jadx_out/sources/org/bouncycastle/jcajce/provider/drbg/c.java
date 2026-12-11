package org.bouncycastle.jcajce.provider.drbg;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Jd.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f36558b = new AtomicReference();
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DRBG$HybridSecureRandom f36559d;

    public c(DRBG$HybridSecureRandom dRBG$HybridSecureRandom, int i3) {
        this.f36559d = dRBG$HybridSecureRandom;
        this.f36557a = (i3 + 7) / 8;
    }

    @Override // Jd.c
    public final byte[] f() {
        byte[] bArrGenerateSeed = (byte[]) this.f36558b.getAndSet(null);
        AtomicBoolean atomicBoolean = this.c;
        int i3 = this.f36557a;
        if (bArrGenerateSeed == null || bArrGenerateSeed.length != i3) {
            bArrGenerateSeed = this.f36559d.baseRandom.generateSeed(i3);
        } else {
            atomicBoolean.set(false);
        }
        if (!atomicBoolean.getAndSet(true)) {
            Thread thread = new Thread(new b(this, i3));
            thread.setDaemon(true);
            thread.start();
        }
        return bArrGenerateSeed;
    }

    @Override // Jd.c
    public final int j() {
        return this.f36557a * 8;
    }
}
