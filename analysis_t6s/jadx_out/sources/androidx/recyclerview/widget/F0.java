package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13285b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Interpolator f13287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13289g;

    public final void a(RecyclerView recyclerView) {
        int i3 = this.f13286d;
        if (i3 >= 0) {
            this.f13286d = -1;
            recyclerView.jumpToPositionForSmoothScroller(i3);
            this.f13288f = false;
            return;
        }
        if (!this.f13288f) {
            this.f13289g = 0;
            return;
        }
        Interpolator interpolator = this.f13287e;
        if (interpolator != null && this.c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i10 = this.c;
        if (i10 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.mViewFlinger.c(this.f13284a, this.f13285b, interpolator, i10);
        int i11 = this.f13289g + 1;
        this.f13289g = i11;
        if (i11 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f13288f = false;
    }
}
