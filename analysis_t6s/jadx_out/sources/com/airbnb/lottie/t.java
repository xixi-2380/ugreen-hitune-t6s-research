package com.airbnb.lottie;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f14667b;

    public /* synthetic */ t(w wVar, int i3) {
        this.f14666a = i3;
        this.f14667b = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14666a) {
            case 0:
                Drawable drawable = this.f14667b;
                Drawable.Callback callback = drawable.getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(drawable);
                    return;
                }
                return;
            default:
                w wVar = this.f14667b;
                Semaphore semaphore = wVar.f14687P;
                F1.d dVar = wVar.f14706r;
                if (dVar == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    dVar.q(wVar.f14693b.e());
                    if (w.f14670U && wVar.f14685N) {
                        if (wVar.f14688Q == null) {
                            wVar.f14688Q = new Handler(Looper.getMainLooper());
                            wVar.f14689R = new t(wVar, 0);
                        }
                        wVar.f14688Q.post(wVar.f14689R);
                    }
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
        }
    }
}
