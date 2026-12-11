package z7;

import C4.C0171f;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.viewpager2.widget.ViewPager2;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f39593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f39594b;
    public View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f39595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f39596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39597f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39598g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39599h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0171f f39600i;

    public a(View view) {
        C0171f c0171f = new C0171f(17, false);
        c0171f.f600b = true;
        this.f39600i = c0171f;
        this.c = view;
        this.f39594b = view;
        this.f39593a = view;
    }

    public static View c(View view, PointF pointF, View view2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (y7.a.f(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager2) && y7.a.d(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewC = c(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewC;
                }
            }
        }
        return view2;
    }

    public final boolean a() {
        if (!this.f39599h) {
            return false;
        }
        View view = this.f39593a;
        C0171f c0171f = this.f39600i;
        return y7.a.a(view, (PointF) c0171f.c, c0171f.f600b);
    }

    public final boolean b() {
        return this.f39598g && y7.a.b(this.f39593a, (PointF) this.f39600i.c);
    }

    public final void d(int i3, int i10, int i11) {
        boolean z10;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z11 = true;
        View view = this.f39594b;
        if (i10 == -1 || (viewFindViewById2 = view.findViewById(i10)) == null) {
            z10 = false;
        } else if (i3 > 0) {
            viewFindViewById2.setTranslationY(i3);
            z10 = true;
        } else {
            if (viewFindViewById2.getTranslationY() > CropImageView.DEFAULT_ASPECT_RATIO) {
                viewFindViewById2.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            z10 = false;
        }
        if (i11 == -1 || (viewFindViewById = view.findViewById(i11)) == null) {
            z11 = z10;
        } else if (i3 < 0) {
            viewFindViewById.setTranslationY(i3);
        } else {
            if (viewFindViewById.getTranslationY() < CropImageView.DEFAULT_ASPECT_RATIO) {
                viewFindViewById.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            z11 = z10;
        }
        if (z11) {
            view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            view.setTranslationY(i3);
        }
        View view2 = this.f39595d;
        if (view2 != null) {
            view2.setTranslationY(Math.max(0, i3));
        }
        View view3 = this.f39596e;
        if (view3 != null) {
            view3.setTranslationY(Math.min(0, i3));
        }
    }

    public final a e(int i3) {
        View view = this.c;
        if (view == null || i3 == 0) {
            return null;
        }
        if ((i3 >= 0 || !view.canScrollVertically(1)) && (i3 <= 0 || !this.c.canScrollVertically(-1))) {
            return null;
        }
        this.f39597f = i3;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f39597f) * this.c.getScaleY();
            View view = this.c;
            if (view instanceof AbsListView) {
                float f10 = y7.a.f39364a;
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f39597f = iIntValue;
    }
}
