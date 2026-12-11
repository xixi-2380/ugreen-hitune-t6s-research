package S7;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.swmansion.rnscreens.ScreenFragment;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScreenFragment f4688a;

    public a(ScreenFragment mFragment) {
        h.g(mFragment, "mFragment");
        this.f4688a = mFragment;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation t3) {
        h.g(t3, "t");
        super.applyTransformation(f10, t3);
        ScreenFragment screenFragment = this.f4688a;
        screenFragment.l(f10, !screenFragment.isResumed());
    }
}
