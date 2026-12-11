package J4;

import D1.e;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.unisdk.h6magic.utlis.f;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import p060e5.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends g {
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2902l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f2903m;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f2903m = swipeDismissBehavior;
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int B(View view) {
        return view.getWidth();
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void J(int i3, View view) {
        this.f2902l = i3;
        this.k = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f2903m;
            swipeDismissBehavior.f21055d = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f21055d = false;
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void K(int i3) {
        f fVar = this.f2903m.f21054b;
        if (fVar != null) {
            d dVar = ((p060e5.f) fVar.f29946b).f30238t;
            if (i3 == 0) {
                e.D().M(dVar);
            } else if (i3 == 1 || i3 == 2) {
                e.D().K(dVar);
            }
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void L(View view, int i3, int i10, int i11, int i12) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f2903m;
        float f10 = width * swipeDismissBehavior.f21057f;
        float width2 = view.getWidth() * swipeDismissBehavior.f21058g;
        float fAbs = Math.abs(i3 - this.k);
        if (fAbs <= f10) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            view.setAlpha(Math.min(Math.max(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f - ((fAbs - f10) / (width2 - f10))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // com.th3rdwave.safeareacontext.g
    public final void M(float f10, float f11, View view) {
        int i3;
        int left;
        int i10;
        f fVar;
        this.f2902l = -1;
        int width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f2903m;
        boolean z10 = true;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            boolean z11 = view.getLayoutDirection() == 1;
            int i11 = swipeDismissBehavior.f21056e;
            if (i11 != 2 && (i11 != 0 ? i11 != 1 || (!z11 ? f10 < CropImageView.DEFAULT_ASPECT_RATIO : f10 > CropImageView.DEFAULT_ASPECT_RATIO) : !z11 ? f10 > CropImageView.DEFAULT_ASPECT_RATIO : f10 < CropImageView.DEFAULT_ASPECT_RATIO)) {
                i3 = this.k;
                z10 = false;
            } else if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                left = view.getLeft();
                i10 = this.k;
                if (left < i10) {
                    i3 = this.k - width;
                } else {
                    i3 = i10 + width;
                }
            } else {
                i3 = this.k - width;
            }
        } else {
            if (Math.abs(view.getLeft() - this.k) < Math.round(view.getWidth() * 0.5f)) {
                i3 = this.k;
                z10 = false;
            } else if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                left = view.getLeft();
                i10 = this.k;
                if (left < i10) {
                    i3 = this.k - width;
                } else {
                    i3 = i10 + width;
                }
            } else {
                i3 = this.k - width;
            }
        }
        if (swipeDismissBehavior.f21053a.r(i3, view.getTop())) {
            c cVar = new c(swipeDismissBehavior, 0, view, z10);
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            view.postOnAnimation(cVar);
        } else {
            if (!z10 || (fVar = swipeDismissBehavior.f21054b) == null) {
                return;
            }
            fVar.o(view);
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final boolean a0(int i3, View view) {
        int i10 = this.f2902l;
        return (i10 == -1 || i10 == i3) && this.f2903m.w(view);
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int f(View view, int i3, int i10) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        boolean z10 = view.getLayoutDirection() == 1;
        int i11 = this.f2903m.f21056e;
        if (i11 == 0) {
            if (z10) {
                width = this.k - view.getWidth();
                width2 = this.k;
            } else {
                width = this.k;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i11 != 1) {
            width = this.k - view.getWidth();
            width2 = view.getWidth() + this.k;
        } else if (z10) {
            width = this.k;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.k - view.getWidth();
            width2 = this.k;
        }
        return Math.min(Math.max(width, i3), width2);
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int g(int i3, View view) {
        return view.getTop();
    }
}
