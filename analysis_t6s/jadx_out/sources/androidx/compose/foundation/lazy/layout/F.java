package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import androidx.compose.runtime.InterfaceC0710u0;
import androidx.compose.ui.layout.a0;
import androidx.compose.ui.layout.b0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements InterfaceC0710u0, Runnable, Choreographer.FrameCallback {
    public static long k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f8924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f8925b;
    public final s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f8926d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8930h;
    public boolean j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f8927e = new androidx.compose.runtime.collection.d(new E[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Choreographer f8931i = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public F(D d10, b0 b0Var, s sVar, View view) {
        float refreshRate;
        this.f8924a = d10;
        this.f8925b = b0Var;
        this.c = sVar;
        this.f8926d = view;
        if (k == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            k = (long) (1000000000 / refreshRate);
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
        this.f8924a.f8920a = this;
        this.j = true;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        this.j = false;
        this.f8924a.f8920a = null;
        this.f8926d.removeCallbacks(this);
        this.f8931i.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.j) {
            this.f8926d.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.compose.runtime.collection.d dVar = this.f8927e;
        if (!dVar.j() && this.f8930h && this.j) {
            View view = this.f8926d;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime()) + k;
                boolean z10 = System.nanoTime() > nanos;
                boolean z11 = false;
                while (dVar.k() && !z11) {
                    E e10 = (E) dVar.f10719a[0];
                    s sVar = this.c;
                    u uVar = (u) sVar.f8962b.invoke();
                    boolean z12 = e10.f8923d;
                    int i3 = e10.f8921a;
                    if (!z12) {
                        int iA = uVar.a();
                        if (i3 >= 0 && i3 < iA) {
                            if (e10.c == null) {
                                Trace.beginSection("compose:lazylist:prefetch:compose");
                                try {
                                    long jNanoTime = System.nanoTime();
                                    boolean z13 = z11;
                                    if ((jNanoTime + this.f8928f < nanos) || z10) {
                                        Object objD = uVar.d(i3);
                                        e10.c = this.f8925b.a().f(objD, sVar.a(i3, objD, uVar.c(i3)));
                                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                                        long j = this.f8928f;
                                        if (j != 0) {
                                            long j2 = 4;
                                            jNanoTime2 = (jNanoTime2 / j2) + ((j / j2) * ((long) 3));
                                        }
                                        this.f8928f = jNanoTime2;
                                        z10 = false;
                                        z11 = z13;
                                    } else {
                                        z11 = true;
                                    }
                                    Trace.endSection();
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                            } else {
                                boolean z14 = z11;
                                Trace.beginSection("compose:lazylist:prefetch:measure");
                                try {
                                    long jNanoTime3 = System.nanoTime();
                                    if ((this.f8929g + jNanoTime3 < nanos) || z10) {
                                        a0 a0Var = e10.c;
                                        kotlin.jvm.internal.h.d(a0Var);
                                        int iA2 = a0Var.a();
                                        for (int i10 = 0; i10 < iA2; i10++) {
                                            a0Var.b(i10, e10.f8922b);
                                        }
                                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                                        long j3 = this.f8929g;
                                        if (j3 != 0) {
                                            long j9 = 4;
                                            jNanoTime4 = (jNanoTime4 / j9) + ((j3 / j9) * ((long) 3));
                                        }
                                        this.f8929g = jNanoTime4;
                                        dVar.m(0);
                                        z10 = false;
                                        z11 = z14;
                                    } else {
                                        z11 = true;
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                    }
                    dVar.m(0);
                    z11 = z11;
                }
                if (z11) {
                    this.f8931i.postFrameCallback(this);
                    return;
                } else {
                    this.f8930h = false;
                    return;
                }
            }
        }
        this.f8930h = false;
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
    }
}
