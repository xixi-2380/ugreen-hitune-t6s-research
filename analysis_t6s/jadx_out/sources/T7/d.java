package T7;

import J7.f;
import android.content.Context;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.C1396o;
import com.swmansion.rnscreens.C1401u;
import com.swmansion.rnscreens.D;
import com.swmansion.rnscreens.H;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends CoordinatorLayout implements ReactPointerEventsView {
    public final H x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f4922y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f4923z;

    public d(Context context, H h10) {
        f fVar = new f(2);
        super(context, null);
        this.x = h10;
        this.f4922y = fVar;
        this.f4923z = new c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        if (getVisibility() != 4) {
            super.clearFocus();
        }
    }

    public final H getFragment$react_native_screens_release() {
        return this.x;
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return (PointerEvents) this.f4922y.f2948b;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        h.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        H h10 = this.x;
        if (p289y3.a.P(h10.n())) {
            C1395n c1395nN = h10.n();
            if (p289y3.a.P(c1395nN) && (c1395nN.f26178g instanceof D)) {
                if (z10) {
                    c1395nN.a(c1395nN.getWidth(), c1395nN.getHeight(), c1395nN.getTop());
                }
                C1401u c1401u = c1395nN.f26193z;
                if (c1401u != null) {
                    c1395nN.getLeft();
                    c1395nN.getTop();
                    c1395nN.getRight();
                    c1395nN.getBottom();
                    C1396o c1396o = c1395nN.f26178g;
                    h.d(c1396o);
                    c1401u.e(c1396o.getHeight());
                }
            }
        }
    }

    @Override // android.view.View
    public final void startAnimation(Animation animation) {
        h.g(animation, "animation");
        H h10 = this.x;
        S7.a aVar = new S7.a(h10);
        aVar.setDuration(animation.getDuration());
        boolean z10 = animation instanceof AnimationSet;
        c cVar = this.f4923z;
        if (z10 && !h10.isRemoving()) {
            AnimationSet animationSet = (AnimationSet) animation;
            animationSet.addAnimation(aVar);
            animationSet.setAnimationListener(cVar);
            super.startAnimation(animationSet);
            return;
        }
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(animation);
        animationSet2.addAnimation(aVar);
        animationSet2.setAnimationListener(cVar);
        super.startAnimation(animationSet2);
    }
}
