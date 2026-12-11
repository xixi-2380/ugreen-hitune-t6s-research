package H9;

import androidx.viewpager2.widget.ViewPager2;
import com.ugreen.iot.ui.view.PTZSheetTabLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PTZSheetTabLayout f2527a;

    public g(PTZSheetTabLayout pTZSheetTabLayout) {
        this.f2527a = pTZSheetTabLayout;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i3, float f10, int i10) {
        f5.g gVar;
        PTZSheetTabLayout pTZSheetTabLayout = this.f2527a;
        f5.f fVarE = pTZSheetTabLayout.e(i3);
        if (fVarE == null || (gVar = fVarE.f30326e) == null) {
            return;
        }
        f5.f fVarE2 = pTZSheetTabLayout.e(i3 + 1);
        f5.g gVar2 = fVarE2 != null ? fVarE2.f30326e : null;
        float right = (((((gVar2 != null ? gVar2.getRight() : gVar.getRight()) - gVar.getRight()) * f10) + gVar.getRight()) + ((((gVar2 != null ? gVar2.getLeft() : gVar.getLeft()) - gVar.getLeft()) * f10) + gVar.getLeft())) / 2;
        float f11 = pTZSheetTabLayout.f29068P / 2;
        pTZSheetTabLayout.f29069Q = right - f11;
        pTZSheetTabLayout.f29070R = right + f11;
        pTZSheetTabLayout.invalidate();
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i3) {
    }
}
