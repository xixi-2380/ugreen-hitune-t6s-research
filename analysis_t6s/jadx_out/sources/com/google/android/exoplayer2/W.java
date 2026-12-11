package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1135d f20702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1152v f20703b;
    public final C4.A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f20706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20709i;

    public W(C1152v c1152v, AbstractC1135d abstractC1135d, i0 i0Var, int i3, C4.A a2, Looper looper) {
        this.f20703b = c1152v;
        this.f20702a = abstractC1135d;
        this.f20706f = looper;
        this.c = a2;
    }

    public final synchronized void a(long j) {
        boolean z10;
        AbstractC0166a.i(this.f20707g);
        AbstractC0166a.i(this.f20706f.getThread() != Thread.currentThread());
        this.c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        while (true) {
            z10 = this.f20709i;
            if (z10 || j <= 0) {
                break;
            }
            this.c.getClass();
            wait(j);
            this.c.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z10) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z10) {
        this.f20708h = z10 | this.f20708h;
        this.f20709i = true;
        notifyAll();
    }

    public final void c() {
        AbstractC0166a.i(!this.f20707g);
        this.f20707g = true;
        C1152v c1152v = this.f20703b;
        synchronized (c1152v) {
            if (!c1152v.x && c1152v.f20914h.isAlive()) {
                c1152v.f20913g.a(14, this).b();
                return;
            }
            Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }
}
