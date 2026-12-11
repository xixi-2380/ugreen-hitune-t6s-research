package ga;

import com.google.android.material.appbar.AppBarLayout;
import com.ugreen.uikit.widget.UPageTitleLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UPageTitleLayout f30646b;

    public /* synthetic */ e(UPageTitleLayout uPageTitleLayout, int i3) {
        this.f30645a = i3;
        this.f30646b = uPageTitleLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f30645a;
        UPageTitleLayout uPageTitleLayout = this.f30646b;
        switch (i3) {
            case 0:
                ((AppBarLayout) uPageTitleLayout.f29820a.f1400e).requestLayout();
                uPageTitleLayout.c();
                break;
            case 1:
                if (uPageTitleLayout.f29823e) {
                    ((AppBarLayout) uPageTitleLayout.f29820a.f1400e).f(false, false, true);
                    break;
                }
                break;
            case 2:
                int i10 = UPageTitleLayout.f29819n;
                uPageTitleLayout.c();
                break;
            default:
                int i11 = UPageTitleLayout.f29819n;
                uPageTitleLayout.b();
                break;
        }
    }
}
