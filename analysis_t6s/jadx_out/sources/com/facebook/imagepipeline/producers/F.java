package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f20084b;
    public final C c = new C(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f20085d = new C(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z2.g f20086e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20087f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JobScheduler$JobState f20088g = JobScheduler$JobState.IDLE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f20089h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f20090i = 0;

    public F(Executor executor, E e10) {
        this.f20083a = executor;
        this.f20084b = e10;
    }

    public static boolean d(Z2.g gVar, int i3) {
        return AbstractC1079c.a(i3) || AbstractC1079c.l(i3, 4) || Z2.g.B(gVar);
    }

    public final void a(long j) {
        C c = this.f20085d;
        if (j <= 0) {
            c.run();
            return;
        }
        if (com.th3rdwave.safeareacontext.g.f26802i == null) {
            com.th3rdwave.safeareacontext.g.f26802i = Executors.newSingleThreadScheduledExecutor();
        }
        com.th3rdwave.safeareacontext.g.f26802i.schedule(c, j, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        long jMax;
        boolean z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f20088g == JobScheduler$JobState.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f20090i + ((long) 100), jUptimeMillis);
                    this.f20089h = jUptimeMillis;
                    this.f20088g = JobScheduler$JobState.QUEUED;
                    z10 = true;
                } else {
                    this.f20088g = JobScheduler$JobState.IDLE;
                    jMax = 0;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            a(jMax - jUptimeMillis);
        }
    }

    public final void c() {
        boolean z10;
        long j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (d(this.f20086e, this.f20087f)) {
                    int i3 = D.f20082a[this.f20088g.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 3) {
                            this.f20088g = JobScheduler$JobState.RUNNING_AND_PENDING;
                        }
                        j = 0;
                        z10 = false;
                    } else {
                        long jMax = Math.max(this.f20090i + ((long) 100), jUptimeMillis);
                        this.f20089h = jUptimeMillis;
                        this.f20088g = JobScheduler$JobState.QUEUED;
                        z10 = true;
                        j = jMax;
                    }
                    if (z10) {
                        a(j - jUptimeMillis);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(Z2.g gVar, int i3) {
        Z2.g gVar2;
        if (!d(gVar, i3)) {
            return false;
        }
        synchronized (this) {
            gVar2 = this.f20086e;
            this.f20086e = Z2.g.a(gVar);
            this.f20087f = i3;
        }
        Z2.g.c(gVar2);
        return true;
    }
}
