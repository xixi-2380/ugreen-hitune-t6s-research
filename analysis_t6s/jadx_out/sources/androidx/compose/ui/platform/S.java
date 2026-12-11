package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlinx.coroutines.AbstractC2133w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractC2133w {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Lazy f11865m = kotlin.d.b(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2
        @Override // p051dc.a
        public final kotlin.coroutines.h invoke() {
            Choreographer choreographer;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                choreographer = Choreographer.getInstance();
            } else {
                Zc.e eVar = kotlinx.coroutines.L.f35054a;
                choreographer = (Choreographer) kotlinx.coroutines.D.F(kotlinx.coroutines.internal.m.f35302a, new AndroidUiDispatcher$Companion$Main$2$dispatcher$1(null));
            }
            S s10 = new S(choreographer, com.bumptech.glide.d.u(Looper.getMainLooper()));
            return G2.a.H(s10.f11873l, s10);
        }
    });

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final I1.k f11866n = new I1.k(4);
    public final Choreographer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f11867d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11872i;
    public boolean j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final T f11873l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f11868e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.collections.o f11869f = new kotlin.collections.o();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f11870g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f11871h = new ArrayList();
    public final Q k = new Q(this);

    public S(Choreographer choreographer, Handler handler) {
        this.c = choreographer;
        this.f11867d = handler;
        this.f11873l = new T(choreographer, this);
    }

    public static final void g0(S s10) {
        Runnable runnable;
        boolean z10;
        do {
            synchronized (s10.f11868e) {
                kotlin.collections.o oVar = s10.f11869f;
                runnable = (Runnable) (oVar.isEmpty() ? null : oVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (s10.f11868e) {
                    kotlin.collections.o oVar2 = s10.f11869f;
                    runnable = (Runnable) (oVar2.isEmpty() ? null : oVar2.removeFirst());
                }
            }
            synchronized (s10.f11868e) {
                if (s10.f11869f.isEmpty()) {
                    z10 = false;
                    s10.f11872i = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        synchronized (this.f11868e) {
            this.f11869f.addLast(runnable);
            if (!this.f11872i) {
                this.f11872i = true;
                this.f11867d.post(this.k);
                if (!this.j) {
                    this.j = true;
                    this.c.postFrameCallback(this.k);
                }
            }
        }
    }
}
