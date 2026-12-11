package L4;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p167n.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends X4.e {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f3193H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f3194I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f3195J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f3196K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f3197L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final ArrayList f3198M;

    public b(Context context) {
        super(context);
        this.f3198M = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f3193H = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.f3194I = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.f3195J = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.f3196K = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int i13 = i11 - i3;
        int i14 = i12 - i10;
        int measuredWidth = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                if (getLayoutDirection() == 1) {
                    int i16 = i13 - measuredWidth;
                    childAt.layout(i16 - childAt.getMeasuredWidth(), 0, i16, i14);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i14);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        int i11;
        int iMin;
        int i12;
        int i13;
        int i14;
        j menu = getMenu();
        int size = View.MeasureSpec.getSize(i3);
        int size2 = menu.l().size();
        int childCount = getChildCount();
        ArrayList arrayList = this.f3198M;
        arrayList.clear();
        int size3 = View.MeasureSpec.getSize(i10);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, Pow2.MAX_POW2);
        int labelVisibilityMode = getLabelVisibilityMode();
        int i15 = this.f3195J;
        if (labelVisibilityMode != -1 ? labelVisibilityMode != 0 : size2 <= 3) {
            iMin = Math.min(size / (size2 != 0 ? size2 : 1), i15);
            i12 = size - (size2 * iMin);
            for (i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).getVisibility() != 8) {
                    i14 = 0;
                } else if (i12 > 0) {
                    i14 = iMin + 1;
                    i12--;
                } else {
                    i14 = iMin;
                }
                arrayList.add(Integer.valueOf(i14));
            }
        } else if (this.f3197L) {
            View childAt = getChildAt(getSelectedItemPosition());
            int visibility = childAt.getVisibility();
            int iMax = this.f3196K;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i16 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin2 = Math.min(size - (this.f3194I * i16), Math.min(iMax, i15));
            int i17 = size - iMin2;
            int iMin3 = Math.min(i17 / (i16 != 0 ? i16 : 1), this.f3193H);
            int i18 = i17 - (i16 * iMin3);
            int i19 = 0;
            while (i19 < childCount) {
                if (getChildAt(i19).getVisibility() != 8) {
                    i11 = i19 == getSelectedItemPosition() ? iMin2 : iMin3;
                    if (i18 > 0) {
                        i11++;
                        i18--;
                    }
                } else {
                    i11 = 0;
                }
                arrayList.add(Integer.valueOf(i11));
                i19++;
            }
        } else {
            iMin = Math.min(size / (size2 != 0 ? size2 : 1), i15);
            i12 = size - (size2 * iMin);
            while (i13 < childCount) {
                if (getChildAt(i13).getVisibility() != 8) {
                    i14 = 0;
                } else if (i12 > 0) {
                    i14 = iMin + 1;
                    i12--;
                } else {
                    i14 = iMin;
                }
                arrayList.add(Integer.valueOf(i14));
            }
        }
        int measuredWidth = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i20)).intValue(), Pow2.MAX_POW2), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth = childAt2.getMeasuredWidth() + measuredWidth;
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.f3197L = z10;
    }
}
