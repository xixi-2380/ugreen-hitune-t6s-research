package H4;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.appbar.AppBarLayout;
import io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView;
import java.util.Iterator;
import p107i.M;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2421b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i3, Object obj, Object obj2) {
        this.f2420a = i3;
        this.f2421b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        int i3 = this.f2420a;
        Object obj = this.c;
        Object obj2 = this.f2421b;
        switch (i3) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                int i10 = AppBarLayout.f20983z;
                float fFloatValue = ((Float) it.getAnimatedValue()).floatValue();
                ((p031c5.g) obj).j(fFloatValue);
                Drawable drawable = appBarLayout.f21002v;
                if (drawable instanceof p031c5.g) {
                    ((p031c5.g) drawable).j(fFloatValue);
                }
                Iterator it2 = appBarLayout.f20998r.iterator();
                if (it2.hasNext()) {
                    throw AbstractC1141j.j(it2);
                }
                return;
            case 1:
                ((View) ((M) ((com.ugreen.unisdk.h6magic.utlis.g) obj2).f29948b).f30892d.getParent()).invalidate();
                return;
            default:
                SoundLevelBarsView this$0 = (SoundLevelBarsView) obj2;
                int i11 = SoundLevelBarsView.f31962l;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                kotlin.jvm.internal.h.g(it, "it");
                Object animatedValue = ((ValueAnimator) obj).getAnimatedValue();
                kotlin.jvm.internal.h.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                this$0.k = ((Float) animatedValue).floatValue();
                this$0.invalidate();
                return;
        }
    }
}
