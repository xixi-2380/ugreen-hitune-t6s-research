package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.recyclerview.widget.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1011w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13547b;

    public /* synthetic */ RunnableC1011w(Object obj, int i3) {
        this.f13546a = i3;
        this.f13547b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    @Override // java.lang.Runnable
    public final void run() {
        int iInterpolateOutOfBoundsScroll;
        int height;
        int i3 = this.f13546a;
        int iInterpolateOutOfBoundsScroll2 = 0;
        Object obj = this.f13547b;
        switch (i3) {
            case 0:
                C1017z c1017z = (C1017z) obj;
                ValueAnimator valueAnimator = c1017z.f13579z;
                int i10 = c1017z.f13557A;
                if (i10 == 1) {
                    valueAnimator.cancel();
                } else if (i10 != 2) {
                }
                c1017z.f13557A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), CropImageView.DEFAULT_ASPECT_RATIO);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            case 1:
                K k = (K) obj;
                if (k.c != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = k.f13327B;
                    long j2 = j == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j;
                    AbstractC1004s0 layoutManager = k.f13342r.getLayoutManager();
                    if (k.f13326A == null) {
                        k.f13326A = new Rect();
                    }
                    layoutManager.calculateItemDecorationsForChild(k.c.itemView, k.f13326A);
                    if (layoutManager.canScrollHorizontally()) {
                        int i11 = (int) (k.j + k.f13334h);
                        int paddingLeft = (i11 - k.f13326A.left) - k.f13342r.getPaddingLeft();
                        float f10 = k.f13334h;
                        if ((f10 >= CropImageView.DEFAULT_ASPECT_RATIO || paddingLeft >= 0) && (f10 <= CropImageView.DEFAULT_ASPECT_RATIO || (paddingLeft = ((k.c.itemView.getWidth() + i11) + k.f13326A.right) - (k.f13342r.getWidth() - k.f13342r.getPaddingRight())) <= 0)) {
                            iInterpolateOutOfBoundsScroll = 0;
                        } else {
                            iInterpolateOutOfBoundsScroll = paddingLeft;
                        }
                    } else {
                        iInterpolateOutOfBoundsScroll = 0;
                    }
                    if (layoutManager.canScrollVertically()) {
                        int i12 = (int) (k.k + k.f13335i);
                        int paddingTop = (i12 - k.f13326A.top) - k.f13342r.getPaddingTop();
                        float f11 = k.f13335i;
                        if (f11 < CropImageView.DEFAULT_ASPECT_RATIO && paddingTop < 0) {
                            iInterpolateOutOfBoundsScroll2 = paddingTop;
                        } else if (f11 > CropImageView.DEFAULT_ASPECT_RATIO && (height = ((k.c.itemView.getHeight() + i12) + k.f13326A.bottom) - (k.f13342r.getHeight() - k.f13342r.getPaddingBottom())) > 0) {
                            iInterpolateOutOfBoundsScroll2 = height;
                        }
                    }
                    if (iInterpolateOutOfBoundsScroll != 0) {
                        iInterpolateOutOfBoundsScroll = k.f13337m.interpolateOutOfBoundsScroll(k.f13342r, k.c.itemView.getWidth(), iInterpolateOutOfBoundsScroll, k.f13342r.getWidth(), j2);
                    }
                    int i13 = iInterpolateOutOfBoundsScroll;
                    if (iInterpolateOutOfBoundsScroll2 != 0) {
                        iInterpolateOutOfBoundsScroll2 = k.f13337m.interpolateOutOfBoundsScroll(k.f13342r, k.c.itemView.getHeight(), iInterpolateOutOfBoundsScroll2, k.f13342r.getHeight(), j2);
                    }
                    if (i13 == 0 && iInterpolateOutOfBoundsScroll2 == 0) {
                        k.f13327B = Long.MIN_VALUE;
                    } else {
                        if (k.f13327B == Long.MIN_VALUE) {
                            k.f13327B = jCurrentTimeMillis;
                        }
                        k.f13342r.scrollBy(i13, iInterpolateOutOfBoundsScroll2);
                        M0 m2 = k.c;
                        if (m2 != null) {
                            k.i(m2);
                        }
                        k.f13342r.removeCallbacks(k.f13343s);
                        RecyclerView recyclerView = k.f13342r;
                        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                        recyclerView.postOnAnimation(this);
                    }
                }
                break;
            default:
                ((StaggeredGridLayoutManager) obj).d();
                break;
        }
    }
}
