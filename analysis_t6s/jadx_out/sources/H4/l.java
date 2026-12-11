package H4;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends m {
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2442f;

    public l() {
        this.c = new Rect();
        this.f2440d = new Rect();
        this.f2441e = 0;
    }

    @Override // p026c0.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i3, int i10, int i11) {
        AppBarLayout appBarLayoutZ;
        L0 lastWindowInsets;
        int i12 = view.getLayoutParams().height;
        if ((i12 != -1 && i12 != -2) || (appBarLayoutZ = AppBarLayout.ScrollingViewBehavior.z(coordinatorLayout.d(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i11);
        if (size > 0) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (appBarLayoutZ.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int totalScrollRange = appBarLayoutZ.getTotalScrollRange() + size;
        int measuredHeight = appBarLayoutZ.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.l(view, i3, i10, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i12 == -1 ? Pow2.MAX_POW2 : Integer.MIN_VALUE));
        return true;
    }

    @Override // H4.m
    public final void x(CoordinatorLayout coordinatorLayout, View view, int i3) {
        AppBarLayout appBarLayoutZ = AppBarLayout.ScrollingViewBehavior.z(coordinatorLayout.d(view));
        if (appBarLayoutZ == null) {
            coordinatorLayout.k(i3, view);
            this.f2441e = 0;
            return;
        }
        p026c0.e eVar = (p026c0.e) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int bottom = appBarLayoutZ.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int bottom2 = ((appBarLayoutZ.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
        Rect rect = this.c;
        rect.set(paddingLeft, bottom, width, bottom2);
        L0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i10 = eVar.c;
        if (i10 == 0) {
            i10 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f2440d;
        Gravity.apply(i10, measuredWidth, measuredHeight, rect, rect2, i3);
        int iY = y(appBarLayoutZ);
        view.layout(rect2.left, rect2.top - iY, rect2.right, rect2.bottom - iY);
        this.f2441e = rect2.top - appBarLayoutZ.getBottom();
    }

    public final int y(View view) {
        int i3;
        if (this.f2442f == 0) {
            return 0;
        }
        boolean z10 = view instanceof AppBarLayout;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (z10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            p026c0.b bVar = ((p026c0.e) appBarLayout.getLayoutParams()).f13951a;
            int iY = bVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) bVar).y() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iY > downNestedPreScrollRange) && (i3 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f10 = (iY / i3) + 1.0f;
            }
        }
        int i10 = this.f2442f;
        return com.facebook.imagepipeline.nativecode.b.n((int) (f10 * i10), 0, i10);
    }

    public l(int i3) {
        super(0);
        this.c = new Rect();
        this.f2440d = new Rect();
        this.f2441e = 0;
    }
}
