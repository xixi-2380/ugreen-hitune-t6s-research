package J7;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.C1395n;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends M4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1395n f2940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2941b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ValueAnimator f2944f;

    public d(C1395n c1395n, a viewToAnimate, float f10) {
        kotlin.jvm.internal.h.g(viewToAnimate, "viewToAnimate");
        this.f2940a = c1395n;
        this.f2941b = viewToAnimate;
        this.c = d(c1395n.getSheetLargestUndimmedDetentIndex());
        float fD = d(p000a.a.p(c1395n.getSheetLargestUndimmedDetentIndex() + 1, 0, c1395n.getSheetDetents().size() - 1));
        this.f2942d = fD;
        this.f2943e = fD - this.c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, f10);
        valueAnimatorOfFloat.setDuration(1L);
        valueAnimatorOfFloat.addUpdateListener(new c(this, 0));
        this.f2944f = valueAnimatorOfFloat;
    }

    @Override // M4.a
    public final void b(View view, float f10) {
        float f11 = this.c;
        if (f11 >= f10 || f10 >= this.f2942d) {
            return;
        }
        this.f2944f.setCurrentFraction((f10 - f11) / this.f2943e);
    }

    @Override // M4.a
    public final void c(int i3, View view) {
        if (i3 == 1 || i3 == 2) {
            C1395n c1395n = this.f2940a;
            this.c = d(c1395n.getSheetLargestUndimmedDetentIndex());
            float fD = d(p000a.a.p(c1395n.getSheetLargestUndimmedDetentIndex() + 1, 0, c1395n.getSheetDetents().size() - 1));
            this.f2942d = fD;
            this.f2943e = fD - this.c;
        }
    }

    public final float d(int i3) {
        C1395n c1395n = this.f2940a;
        int size = c1395n.getSheetDetents().size();
        if (size == 1) {
            return (i3 == -1 || i3 != 0) ? -1.0f : 1.0f;
        }
        if (size == 2) {
            if (i3 == -1) {
                return -1.0f;
            }
            if (i3 != 0) {
                return i3 != 1 ? -1.0f : 1.0f;
            }
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (size != 3 || i3 == -1) {
            return -1.0f;
        }
        if (i3 == 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (i3 != 1) {
            return i3 != 2 ? -1.0f : 1.0f;
        }
        BottomSheetBehavior<C1395n> sheetBehavior = c1395n.getSheetBehavior();
        kotlin.jvm.internal.h.d(sheetBehavior);
        return sheetBehavior.f21065F;
    }
}
