package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.d1;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I {
    private static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
    public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
    public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 250;
    private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000;
    static final int RELATIVE_DIR_FLAGS = 3158064;
    private static final Interpolator sDragScrollInterpolator = new H(0);
    private static final Interpolator sDragViewScrollCapInterpolator = new H(1);
    private int mCachedMaxScrollSpeed = -1;

    public static int convertToRelativeDirection(int i3, int i10) {
        int i11;
        int i12 = i3 & ABS_HORIZONTAL_DIR_FLAGS;
        if (i12 == 0) {
            return i3;
        }
        int i13 = i3 & (~i12);
        if (i10 == 0) {
            i11 = i12 << 2;
        } else {
            int i14 = i12 << 1;
            i13 |= (-789517) & i14;
            i11 = (i14 & ABS_HORIZONTAL_DIR_FLAGS) << 2;
        }
        return i13 | i11;
    }

    public static L getDefaultUIUtil() {
        return M.f13355a;
    }

    public static int makeFlag(int i3, int i10) {
        return i10 << (i3 * 8);
    }

    public static int makeMovementFlags(int i3, int i10) {
        return makeFlag(2, i3) | makeFlag(1, i10) | makeFlag(0, i10 | i3);
    }

    public boolean canDropOver(RecyclerView recyclerView, M0 m2, M0 m3) {
        return true;
    }

    @SuppressLint({"UnknownNullness"})
    public M0 chooseDropTarget(M0 m2, List<M0> list, int i3, int i10) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        int width = m2.itemView.getWidth() + i3;
        int height = m2.itemView.getHeight() + i10;
        int left2 = i3 - m2.itemView.getLeft();
        int top2 = i10 - m2.itemView.getTop();
        int size = list.size();
        M0 m3 = null;
        int i11 = -1;
        for (int i12 = 0; i12 < size; i12++) {
            M0 m10 = list.get(i12);
            if (left2 > 0 && (right = m10.itemView.getRight() - width) < 0 && m10.itemView.getRight() > m2.itemView.getRight() && (iAbs4 = Math.abs(right)) > i11) {
                m3 = m10;
                i11 = iAbs4;
            }
            if (left2 < 0 && (left = m10.itemView.getLeft() - i3) > 0 && m10.itemView.getLeft() < m2.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i11) {
                m3 = m10;
                i11 = iAbs3;
            }
            if (top2 < 0 && (top = m10.itemView.getTop() - i10) > 0 && m10.itemView.getTop() < m2.itemView.getTop() && (iAbs2 = Math.abs(top)) > i11) {
                m3 = m10;
                i11 = iAbs2;
            }
            if (top2 > 0 && (bottom = m10.itemView.getBottom() - height) < 0 && m10.itemView.getBottom() > m2.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i11) {
                m3 = m10;
                i11 = iAbs;
            }
        }
        return m3;
    }

    public void clearView(RecyclerView recyclerView, M0 m2) {
        View view = m2.itemView;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            androidx.core.view.W.k(view, fFloatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
        view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public int convertToAbsoluteDirection(int i3, int i10) {
        int i11;
        int i12 = i3 & RELATIVE_DIR_FLAGS;
        if (i12 == 0) {
            return i3;
        }
        int i13 = i3 & (~i12);
        if (i10 == 0) {
            i11 = i12 >> 2;
        } else {
            int i14 = i12 >> 1;
            i13 |= (-3158065) & i14;
            i11 = (i14 & RELATIVE_DIR_FLAGS) >> 2;
        }
        return i13 | i11;
    }

    public final int getAbsoluteMovementFlags(RecyclerView recyclerView, M0 m2) {
        return convertToAbsoluteDirection(getMovementFlags(recyclerView, m2), recyclerView.getLayoutDirection());
    }

    public long getAnimationDuration(RecyclerView recyclerView, int i3, float f10, float f11) {
        AbstractC0995n0 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator == null) {
            return i3 == 8 ? 200L : 250L;
        }
        return i3 == 8 ? itemAnimator.f13503e : itemAnimator.f13502d;
    }

    public int getBoundingBoxMargin() {
        return 0;
    }

    public float getMoveThreshold(M0 m2) {
        return 0.5f;
    }

    public abstract int getMovementFlags(RecyclerView recyclerView, M0 m2);

    public float getSwipeThreshold(M0 m2) {
        return 0.5f;
    }

    public boolean hasDragFlag(RecyclerView recyclerView, M0 m2) {
        return (getAbsoluteMovementFlags(recyclerView, m2) & 16711680) != 0;
    }

    public boolean hasSwipeFlag(RecyclerView recyclerView, M0 m2) {
        return (getAbsoluteMovementFlags(recyclerView, m2) & 65280) != 0;
    }

    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i3, int i10, int i11, long j) {
        if (this.mCachedMaxScrollSpeed == -1) {
            this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        int interpolation = (int) (sDragScrollInterpolator.getInterpolation(j <= DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS ? j / 2000.0f : 1.0f) * ((int) (sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i10) * 1.0f) / i3)) * ((int) Math.signum(i10)) * this.mCachedMaxScrollSpeed)));
        if (interpolation == 0) {
            return i10 > 0 ? 1 : -1;
        }
        return interpolation;
    }

    public boolean isItemViewSwipeEnabled() {
        return true;
    }

    public abstract boolean isLongPressDragEnabled();

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, M0 m2, float f10, float f11, int i3, boolean z10) {
        View view = m2.itemView;
        if (z10 && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            Float fValueOf = Float.valueOf(androidx.core.view.W.e(view));
            int childCount = recyclerView.getChildCount();
            float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = recyclerView.getChildAt(i10);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                    float fE = androidx.core.view.W.e(childAt);
                    if (fE > f12) {
                        f12 = fE;
                    }
                }
            }
            androidx.core.view.W.k(view, f12 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f10);
        view.setTranslationY(f11);
    }

    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) M0 m2, float f10, float f11, int i3, boolean z10) {
        View view = m2.itemView;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, M0 m2, List<G> list, int i3, float f10, float f11) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            G g3 = list.get(i10);
            M0 m3 = g3.f13293e;
            float f12 = g3.f13290a;
            float f13 = g3.c;
            if (f12 == f13) {
                g3.f13297i = m3.itemView.getTranslationX();
            } else {
                g3.f13297i = d1.a(f13, f12, g3.f13299m, f12);
            }
            float f14 = g3.f13291b;
            float f15 = g3.f13292d;
            if (f14 == f15) {
                g3.j = m3.itemView.getTranslationY();
            } else {
                g3.j = d1.a(f15, f14, g3.f13299m, f14);
            }
            int iSave = canvas.save();
            onChildDraw(canvas, recyclerView, g3.f13293e, g3.f13297i, g3.j, g3.f13294f, false);
            canvas.restoreToCount(iSave);
        }
        if (m2 != null) {
            int iSave2 = canvas.save();
            onChildDraw(canvas, recyclerView, m2, f10, f11, i3, true);
            canvas.restoreToCount(iSave2);
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, M0 m2, List<G> list, int i3, float f10, float f11) {
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            G g3 = list.get(i10);
            int iSave = canvas.save();
            onChildDrawOver(canvas, recyclerView, g3.f13293e, g3.f13297i, g3.j, g3.f13294f, false);
            canvas.restoreToCount(iSave);
        }
        if (m2 != null) {
            int iSave2 = canvas.save();
            onChildDrawOver(canvas, recyclerView, m2, f10, f11, i3, true);
            canvas.restoreToCount(iSave2);
        }
        for (int i11 = size - 1; i11 >= 0; i11--) {
            G g10 = list.get(i11);
            boolean z11 = g10.f13298l;
            if (z11 && !g10.f13296h) {
                list.remove(i11);
            } else if (!z11) {
                z10 = true;
            }
        }
        if (z10) {
            recyclerView.invalidate();
        }
    }

    public abstract boolean onMove(RecyclerView recyclerView, M0 m2, M0 m3);

    public void onMoved(RecyclerView recyclerView, M0 m2, int i3, M0 m3, int i10, int i11, int i12) {
        AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).prepareForDrop(m2.itemView, m3.itemView, i11, i12);
            return;
        }
        if (layoutManager.canScrollHorizontally()) {
            if (layoutManager.getDecoratedLeft(m3.itemView) <= recyclerView.getPaddingLeft()) {
                recyclerView.scrollToPosition(i10);
            }
            if (layoutManager.getDecoratedRight(m3.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.scrollToPosition(i10);
            }
        }
        if (layoutManager.canScrollVertically()) {
            if (layoutManager.getDecoratedTop(m3.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.scrollToPosition(i10);
            }
            if (layoutManager.getDecoratedBottom(m3.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.scrollToPosition(i10);
            }
        }
    }

    public abstract void onSelectedChanged(M0 m2, int i3);

    public abstract void onSwiped(M0 m2, int i3);

    public float getSwipeEscapeVelocity(float f10) {
        return f10;
    }

    public float getSwipeVelocityThreshold(float f10) {
        return f10;
    }
}
