package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20081b;

    public /* synthetic */ C(Object obj, int i3) {
        this.f20080a = i3;
        this.f20081b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Z2.g gVar;
        int i3;
        p276x2.b bVar;
        int i10;
        boolean zQ;
        switch (this.f20080a) {
            case 0:
                F f10 = (F) this.f20081b;
                long jUptimeMillis = SystemClock.uptimeMillis();
                synchronized (f10) {
                    gVar = f10.f20086e;
                    i3 = f10.f20087f;
                    f10.f20086e = null;
                    f10.f20087f = 0;
                    f10.f20088g = JobScheduler$JobState.RUNNING;
                    f10.f20090i = jUptimeMillis;
                    break;
                }
                try {
                    if (F.d(gVar, i3)) {
                        f10.f20084b.a(gVar, i3);
                        break;
                    }
                    return;
                } finally {
                    Z2.g.c(gVar);
                    f10.b();
                }
            case 1:
                F f11 = (F) this.f20081b;
                f11.f20083a.execute(f11.c);
                return;
            default:
                synchronized (((T) this.f20081b)) {
                    T t3 = (T) this.f20081b;
                    bVar = t3.f20125g;
                    i10 = t3.f20126h;
                    t3.f20125g = null;
                    t3.f20127i = false;
                    break;
                }
                if (p276x2.b.v(bVar)) {
                    try {
                        T.m((T) this.f20081b, bVar, i10);
                        bVar.close();
                    } catch (Throwable th) {
                        p276x2.b.m(bVar);
                        throw th;
                    }
                }
                T t8 = (T) this.f20081b;
                synchronized (t8) {
                    t8.j = false;
                    zQ = t8.q();
                    break;
                }
                if (zQ) {
                    ((Executor) t8.k.f20204d).execute(new C(t8, 2));
                    return;
                }
                return;
        }
    }
}
