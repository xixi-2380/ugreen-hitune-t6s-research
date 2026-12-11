package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bg extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bf f26593a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f26598g;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26595d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26596e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26597f = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26594b = true;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
    }

    public final boolean a() {
        this.c = true;
        if (!isAlive()) {
            return false;
        }
        try {
            interrupt();
        } catch (Exception e10) {
            al.b(e10);
        }
        al.d("MainHandlerChecker is reset to null.", new Object[0]);
        this.f26593a = null;
        return true;
    }

    public final boolean b() {
        Handler handler = new Handler(Looper.getMainLooper());
        bf bfVar = this.f26593a;
        if (bfVar != null) {
            bfVar.f26588b = 5000L;
        } else {
            this.f26593a = new bf(handler, handler.getLooper().getThread().getName());
        }
        if (isAlive()) {
            return false;
        }
        try {
            start();
            return true;
        } catch (Exception e10) {
            al.b(e10);
            return false;
        }
    }

    public final synchronized void c() {
        this.f26595d = false;
        al.c("Record stack trace is disabled.", new Object[0]);
    }

    public final synchronized void d() {
        this.f26596e = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.c) {
            try {
                bf bfVar = this.f26593a;
                boolean z10 = false;
                if (bfVar == null) {
                    al.c("Main handler checker is null. Stop thread monitor.", new Object[0]);
                    return;
                }
                if (bfVar.c) {
                    bfVar.c = false;
                    bfVar.f26589d = SystemClock.uptimeMillis();
                    bfVar.f26587a.post(bfVar);
                }
                a(bfVar);
                if (this.f26594b && this.f26595d) {
                    long jB = bfVar.b();
                    if (jB > 1510 && jB < 199990) {
                        boolean z11 = true;
                        if (jB <= 5010) {
                            this.f26597f = 1;
                            al.c("timeSinceMsgSent in [2s, 5s], record stack", new Object[0]);
                        } else {
                            int i3 = this.f26597f;
                            int i10 = i3 + 1;
                            this.f26597f = i10;
                            if ((i3 & i10) != 0) {
                                z11 = false;
                            }
                            if (z11) {
                                al.c("timeSinceMsgSent in (5s, 200s), should record stack:true", new Object[0]);
                            }
                        }
                        z10 = z11;
                    }
                }
                if (z10) {
                    bfVar.d();
                }
                if (this.f26598g != null && this.f26595d) {
                    bfVar.a();
                    bfVar.b();
                }
                ap.b(500 - ((System.currentTimeMillis() - jCurrentTimeMillis) % 500));
            } catch (Exception e10) {
                al.b(e10);
            } catch (OutOfMemoryError e11) {
                al.b(e11);
            }
        }
    }

    private synchronized void a(bf bfVar) {
        if (this.f26595d) {
            return;
        }
        if (this.f26596e && !bfVar.a()) {
            al.c("Restart getting main stack trace.", new Object[0]);
            this.f26595d = true;
            this.f26596e = false;
        }
    }
}
