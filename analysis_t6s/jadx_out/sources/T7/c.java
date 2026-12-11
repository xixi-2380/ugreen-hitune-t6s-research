package T7;

import android.view.View;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.D;
import com.swmansion.rnscreens.H;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4921a;

    public c(d dVar) {
        this.f4921a = dVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        h.g(animation, "animation");
        H fragment$react_native_screens_release = this.f4921a.getFragment$react_native_screens_release();
        fragment$react_native_screens_release.m(true);
        View view = fragment$react_native_screens_release.getView();
        ViewParent parent = view != null ? view.getParent() : null;
        if (parent instanceof D) {
            D d10 = (D) parent;
            if (!d10.f26067n) {
                d10.j();
            }
        }
        C1395n c1395nN = fragment$react_native_screens_release.n();
        if (c1395nN.f26185p) {
            c1395nN.f26185p = false;
            C1395n.b(c1395nN);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        h.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        h.g(animation, "animation");
        this.f4921a.getFragment$react_native_screens_release().m(false);
    }
}
