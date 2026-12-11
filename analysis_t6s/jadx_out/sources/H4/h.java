package H4;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.d1;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollapsingToolbarLayout f2430a;

    public h(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f2430a = collapsingToolbarLayout;
    }

    @Override // H4.e
    public final void a(AppBarLayout appBarLayout, int i3) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.f2430a;
        com.google.android.material.internal.b bVar = collapsingToolbarLayout.k;
        collapsingToolbarLayout.f21031y = i3;
        L0 l3 = collapsingToolbarLayout.f21007A;
        int iD = l3 != null ? l3.d() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = collapsingToolbarLayout.getChildAt(i10);
            g gVar = (g) childAt.getLayoutParams();
            n nVarB = CollapsingToolbarLayout.b(childAt);
            int i11 = gVar.f2428a;
            if (i11 == 1) {
                nVarB.b(com.facebook.imagepipeline.nativecode.b.n(-i3, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).f2446b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((g) childAt.getLayoutParams())).bottomMargin));
            } else if (i11 == 2) {
                nVarB.b(Math.round((-i3) * gVar.f2429b));
            }
        }
        collapsingToolbarLayout.d();
        if (collapsingToolbarLayout.f21024p != null && iD > 0) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            collapsingToolbarLayout.postInvalidateOnAnimation();
        }
        int height = collapsingToolbarLayout.getHeight();
        WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
        int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iD;
        float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
        float f10 = minimumHeight;
        float fMin = Math.min(1.0f, scrimVisibleHeightTrigger / f10);
        bVar.f21275d = fMin;
        bVar.f21277e = d1.a(1.0f, fMin, 0.5f, fMin);
        bVar.f21279f = collapsingToolbarLayout.f21031y + minimumHeight;
        bVar.p(Math.abs(i3) / f10);
    }
}
