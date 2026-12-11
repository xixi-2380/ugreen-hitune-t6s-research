package K4;

import Qa.b;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AbstractC0319c1;
import androidx.appcompat.widget.C1;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.core.widget.NestedScrollView;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.onboarding.OnboardingFragment;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3061b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f3060a = i3;
        this.f3061b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        I4.a aVar;
        boolean z10;
        int i17 = this.f3060a;
        Object obj = this.f3061b;
        switch (i17) {
            case 0:
                throw null;
            case 1:
                L4.a aVar2 = (L4.a) obj;
                ImageView imageView = aVar2.f5690n;
                if (imageView.getVisibility() != 0 || (aVar = aVar2.f5679F) == null) {
                    return;
                }
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.k(imageView, null);
                return;
            case 2:
                AbstractC0319c1 abstractC0319c1 = (AbstractC0319c1) obj;
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = abstractC0319c1.f7833p;
                View view2 = abstractC0319c1.x;
                if (view2.getWidth() > 1) {
                    Resources resources = abstractC0319c1.getContext().getResources();
                    int paddingLeft = abstractC0319c1.f7835r.getPaddingLeft();
                    Rect rect2 = new Rect();
                    boolean z11 = C1.f7615a;
                    z10 = abstractC0319c1.getLayoutDirection() == 1;
                    int dimensionPixelSize = abstractC0319c1.f7816O ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchView$SearchAutoComplete.getDropDownBackground().getPadding(rect2);
                    searchView$SearchAutoComplete.setDropDownHorizontalOffset(z10 ? -rect2.left : paddingLeft - (rect2.left + dimensionPixelSize));
                    searchView$SearchAutoComplete.setDropDownWidth((((view2.getWidth() + rect2.left) + rect2.right) + dimensionPixelSize) - paddingLeft);
                    return;
                }
                return;
            default:
                view.removeOnLayoutChangeListener(this);
                OnboardingFragment onboardingFragment = (OnboardingFragment) obj;
                y[] yVarArr = OnboardingFragment.k;
                NestedScrollView nestedScrollView = onboardingFragment.l().c;
                z10 = nestedScrollView.getChildAt(0).getHeight() > nestedScrollView.getHeight();
                e eVar = b.f4319b;
                e.t(e.y(onboardingFragment, OnboardingFragment.k[0]).f4320a, 3, "OnboardingFragment: useScrollableBehavior: " + z10, null);
                if (z10) {
                    OnboardingFragment.k(onboardingFragment);
                    return;
                } else {
                    OnboardingFragment.i(onboardingFragment);
                    return;
                }
        }
    }
}
