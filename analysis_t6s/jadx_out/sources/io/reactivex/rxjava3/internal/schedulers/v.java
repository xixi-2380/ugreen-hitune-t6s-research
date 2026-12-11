package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f33069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f33070b;
    public final long c;

    public v(Runnable runnable, x xVar, long j) {
        this.f33069a = runnable;
        this.f33070b = xVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f33070b.f33076d) {
            return;
        }
        long jA = Nb.x.a(TimeUnit.MILLISECONDS);
        long j = this.c;
        if (j > jA) {
            try {
                Thread.sleep(j - jA);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
                return;
            }
        }
        if (this.f33070b.f33076d) {
            return;
        }
        this.f33069a.run();
    }
}
