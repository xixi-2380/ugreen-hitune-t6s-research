package androidx.p011lifecycle;

import Ac.e;
import android.os.Handler;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements C {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V f13169i = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13171b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f13173e;
    public boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13172d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E f13174f = new E(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S f13175g = new Runnable() { // from class: androidx.lifecycle.S
        @Override // java.lang.Runnable
        public final void run() {
            V v3 = this.f13168a;
            E e10 = v3.f13174f;
            if (v3.f13171b == 0) {
                v3.c = true;
                e10.f(Lifecycle$Event.ON_PAUSE);
            }
            if (v3.f13170a == 0 && v3.c) {
                e10.f(Lifecycle$Event.ON_STOP);
                v3.f13172d = true;
            }
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f13176h = new e(this, 25);

    public final void a() {
        int i3 = this.f13171b + 1;
        this.f13171b = i3;
        if (i3 == 1) {
            if (this.c) {
                this.f13174f.f(Lifecycle$Event.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.f13173e;
                h.d(handler);
                handler.removeCallbacks(this.f13175g);
            }
        }
    }

    @Override // androidx.p011lifecycle.C
    public final AbstractC0960s getLifecycle() {
        return this.f13174f;
    }
}
