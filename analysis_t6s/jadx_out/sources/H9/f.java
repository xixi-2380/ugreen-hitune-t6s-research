package H9;

import Ba.l;
import android.view.View;
import androidx.core.view.D;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.C0973c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends C0973c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2520b = R.dimen.dp_16;
    public final float c = 0.75f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2521d = 0.5f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f2522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC0979f0 f2523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f2526i;
    public final a j;

    public f(int i3) {
        this.f2519a = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException("itemWidthPx must be greater than 0");
        }
        this.f2526i = new e(this, 0);
        this.j = new a(this);
    }

    public static final boolean e(f fVar, RecyclerView recyclerView, int i3) {
        if (fVar.f2522e == recyclerView && i3 == fVar.f2525h) {
            AbstractC0979f0 adapter = recyclerView.getAdapter();
            if ((adapter != null ? adapter.getItemCount() : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    public static final void f(f fVar, RecyclerView recyclerView) {
        if (recyclerView.getWidth() <= 0) {
            return;
        }
        int iMax = Math.max(recyclerView.getResources().getDimensionPixelSize(fVar.f2520b), (recyclerView.getWidth() - fVar.f2519a) / 2);
        if (recyclerView.getPaddingStart() == iMax && recyclerView.getPaddingEnd() == iMax) {
            return;
        }
        recyclerView.setPaddingRelative(iMax, 0, iMax, 0);
    }

    public static final void g(f fVar, RecyclerView recyclerView) {
        float width = recyclerView.getWidth() / 2.0f;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            float fO = p000a.a.o(Math.abs(((childAt.getRight() + childAt.getLeft()) / 2.0f) - width) / fVar.f2519a, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            float f10 = 1.0f - ((1.0f - fVar.c) * fO);
            childAt.setScaleX(f10);
            childAt.setScaleY(f10);
            childAt.setAlpha(1.0f - ((1.0f - fVar.f2521d) * fO));
        }
    }

    @Override // androidx.recyclerview.widget.Q0
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        AbstractC0979f0 adapter;
        if (this.f2522e == recyclerView) {
            return;
        }
        if (recyclerView != null) {
            AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null || linearLayoutManager.getOrientation() != 0) {
                throw new IllegalArgumentException("CarouselPagerSnapHelper requires a horizontal LinearLayoutManager");
            }
            adapter = recyclerView.getAdapter();
            if (adapter == null) {
                throw new IllegalArgumentException("Set the RecyclerView adapter before attaching CarouselPagerSnapHelper");
            }
        } else {
            adapter = null;
        }
        AbstractC0979f0 abstractC0979f0 = this.f2523f;
        a aVar = this.j;
        if (abstractC0979f0 != null) {
            abstractC0979f0.unregisterAdapterDataObserver(aVar);
        }
        this.f2523f = null;
        RecyclerView recyclerView2 = this.f2522e;
        e eVar = this.f2526i;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(eVar);
        }
        super.attachToRecyclerView(recyclerView);
        this.f2522e = recyclerView;
        this.f2524g = false;
        this.f2525h++;
        if (recyclerView == null) {
            return;
        }
        if (adapter == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        adapter.registerAdapterDataObserver(aVar);
        this.f2523f = adapter;
        recyclerView.addOnScrollListener(eVar);
        if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new b(this, recyclerView));
        } else {
            f(this, recyclerView);
        }
        h();
    }

    public final void h() {
        RecyclerView recyclerView = this.f2522e;
        if (recyclerView == null) {
            return;
        }
        AbstractC0979f0 adapter = recyclerView.getAdapter();
        if ((adapter != null ? adapter.getItemCount() : 0) == 0) {
            this.f2525h++;
            this.f2524g = false;
            return;
        }
        if (this.f2524g) {
            int i3 = this.f2525h + 1;
            this.f2525h = i3;
            D.a(recyclerView, new d(recyclerView, this, recyclerView, i3, 1));
            return;
        }
        recyclerView.setVisibility(4);
        int i10 = this.f2525h + 1;
        this.f2525h = i10;
        if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new c(this, recyclerView, i10));
        } else {
            f(this, recyclerView);
            recyclerView.post(new l(this, recyclerView, i10, 1));
        }
    }
}
