package ga;

import com.google.android.material.appbar.AppBarLayout;
import com.ugreen.uikit.widget.UPageTitleLayout;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements H4.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30648b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f30647a = i3;
        this.f30648b = obj;
    }

    @Override // H4.e
    public final void a(AppBarLayout appBarLayout, int i3) {
        switch (this.f30647a) {
            case 0:
                UPageTitleLayout uPageTitleLayout = (UPageTitleLayout) this.f30648b;
                boolean z10 = uPageTitleLayout.f29823e;
                float fO = CropImageView.DEFAULT_ASPECT_RATIO;
                float fO2 = (!z10 || appBarLayout.getTotalScrollRange() <= 0) ? 0.0f : p000a.a.o((-i3) / appBarLayout.getTotalScrollRange(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                int iMin = Math.min(uPageTitleLayout.f29828l, appBarLayout.getTotalScrollRange());
                if (uPageTitleLayout.f29823e && iMin > 0) {
                    fO = p000a.a.o((-i3) / iMin, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                }
                uPageTitleLayout.d(fO2, fO);
                break;
            default:
                z7.a aVar = (z7.a) this.f30648b;
                boolean z11 = i3 >= 0;
                boolean z12 = appBarLayout.getTotalScrollRange() + i3 <= 0;
                aVar.f39598g = z11;
                aVar.f39599h = z12;
                break;
        }
    }
}
