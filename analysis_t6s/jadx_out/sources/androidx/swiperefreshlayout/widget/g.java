package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13720b;
    public final /* synthetic */ SwipeRefreshLayout c;

    public g(SwipeRefreshLayout swipeRefreshLayout, int i3, int i10) {
        this.c = swipeRefreshLayout;
        this.f13719a = i3;
        this.f13720b = i10;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        e eVar = this.c.mProgress;
        int i3 = this.f13719a;
        eVar.setAlpha((int) (((this.f13720b - i3) * f10) + i3));
    }
}
