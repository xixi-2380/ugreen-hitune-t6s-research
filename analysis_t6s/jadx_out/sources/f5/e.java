package f5;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.internal.k;
import com.google.android.material.tabs.TabLayout;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends LinearLayout {
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f30321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TabLayout f30322b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TabLayout tabLayout, Context context) {
        super(context);
        this.f30322b = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i3) {
        androidx.core.util.e eVar = TabLayout.f21360N;
        TabLayout tabLayout = this.f30322b;
        tabLayout.getClass();
        View childAt = getChildAt(i3);
        p183o6.a aVar = tabLayout.f21368H;
        Drawable drawable = tabLayout.f21385o;
        aVar.getClass();
        RectF rectFB = p183o6.a.b(tabLayout, childAt);
        drawable.setBounds((int) rectFB.left, drawable.getBounds().top, (int) rectFB.right, drawable.getBounds().bottom);
        tabLayout.f21374a = i3;
    }

    public final void b(int i3) {
        TabLayout tabLayout = this.f30322b;
        Rect bounds = tabLayout.f21385o.getBounds();
        tabLayout.f21385o.setBounds(bounds.left, 0, bounds.right, i3);
        requestLayout();
    }

    public final void c(View view, View view2, float f10) {
        TabLayout tabLayout = this.f30322b;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f21385o;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f21385o.getBounds().bottom);
        } else {
            tabLayout.f21368H.g(tabLayout, view, view2, f10, tabLayout.f21385o);
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        postInvalidateOnAnimation();
    }

    public final void d(int i3, int i10, boolean z10) {
        TabLayout tabLayout = this.f30322b;
        if (tabLayout.f21374a == i3) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i3);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.f21374a = i3;
        d dVar = new d(this, childAt, childAt2);
        if (!z10) {
            this.f30321a.removeAllUpdateListeners();
            this.f30321a.addUpdateListener(dVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f30321a = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.f21369I);
        valueAnimator.setDuration(i10);
        valueAnimator.setFloatValues(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimator.addUpdateListener(dVar);
        valueAnimator.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f30322b;
        int iHeight = tabLayout.f21385o.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f21385o.getIntrinsicHeight();
        }
        int i3 = tabLayout.f21361A;
        if (i3 == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i3 != 1) {
            height = 0;
            if (i3 != 2) {
                iHeight = i3 != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (tabLayout.f21385o.getBounds().width() > 0) {
            Rect bounds = tabLayout.f21385o.getBounds();
            tabLayout.f21385o.setBounds(bounds.left, height, bounds.right, iHeight);
            tabLayout.f21385o.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        ValueAnimator valueAnimator = this.f30321a;
        TabLayout tabLayout = this.f30322b;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.f21374a == -1) {
            tabLayout.f21374a = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.f21374a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f30322b;
        boolean z10 = true;
        if (tabLayout.f21393y == 1 || tabLayout.f21362B == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) k.e(16, getContext())) * 2)) {
                boolean z11 = false;
                for (int i12 = 0; i12 < childCount; i12++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i12).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != CropImageView.DEFAULT_ASPECT_RATIO) {
                        layoutParams.width = iMax;
                        layoutParams.weight = CropImageView.DEFAULT_ASPECT_RATIO;
                        z11 = true;
                    }
                }
                z10 = z11;
            } else {
                tabLayout.f21393y = 0;
                tabLayout.j(false);
            }
            if (z10) {
                super.onMeasure(i3, i10);
            }
        }
    }
}
