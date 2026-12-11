package Nb;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f3831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SequentialDisposable f3832b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f3836g;

    public v(w wVar, long j, Runnable runnable, long j2, SequentialDisposable sequentialDisposable, long j3) {
        this.f3836g = wVar;
        this.f3831a = runnable;
        this.f3832b = sequentialDisposable;
        this.c = j3;
        this.f3834e = j2;
        this.f3835f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        this.f3831a.run();
        SequentialDisposable sequentialDisposable = this.f3832b;
        if (sequentialDisposable.isDisposed()) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        w wVar = this.f3836g;
        wVar.getClass();
        long jA = x.a(timeUnit);
        long j2 = x.f3838b;
        long j3 = jA + j2;
        long j9 = this.f3834e;
        long j10 = this.c;
        if (j3 < j9 || jA >= j9 + j10 + j2) {
            j = jA + j10;
            long j11 = this.f3833d + 1;
            this.f3833d = j11;
            this.f3835f = j - (j10 * j11);
        } else {
            long j12 = this.f3835f;
            long j13 = this.f3833d + 1;
            this.f3833d = j13;
            j = (j13 * j10) + j12;
        }
        this.f3834e = jA;
        sequentialDisposable.replace(wVar.b(this, j - jA, timeUnit));
    }
}
