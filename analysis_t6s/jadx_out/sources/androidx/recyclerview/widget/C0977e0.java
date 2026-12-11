package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import androidx.core.view.InterfaceC0879j;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0977e0 implements InterfaceC0879j, Z0, InterfaceC0991l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f13461a;

    public /* synthetic */ C0977e0(RecyclerView recyclerView) {
        this.f13461a = recyclerView;
    }

    public void a(C0968a c0968a) {
        int i3 = c0968a.f13441a;
        RecyclerView recyclerView = this.f13461a;
        if (i3 == 1) {
            recyclerView.mLayout.onItemsAdded(recyclerView, c0968a.f13442b, c0968a.f13443d);
            return;
        }
        if (i3 == 2) {
            recyclerView.mLayout.onItemsRemoved(recyclerView, c0968a.f13442b, c0968a.f13443d);
        } else if (i3 == 4) {
            recyclerView.mLayout.onItemsUpdated(recyclerView, c0968a.f13442b, c0968a.f13443d, c0968a.c);
        } else {
            if (i3 != 8) {
                return;
            }
            recyclerView.mLayout.onItemsMoved(recyclerView, c0968a.f13442b, c0968a.f13443d, 1);
        }
    }

    public M0 b(int i3) {
        RecyclerView recyclerView = this.f13461a;
        M0 m0FindViewHolderForPosition = recyclerView.findViewHolderForPosition(i3, true);
        if (m0FindViewHolderForPosition != null) {
            C0984i c0984i = recyclerView.mChildHelper;
            if (!c0984i.c.contains(m0FindViewHolderForPosition.itemView)) {
                return m0FindViewHolderForPosition;
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
        }
        return null;
    }

    @Override // androidx.core.view.InterfaceC0879j
    public boolean c(float f10) {
        int i3;
        int i10;
        RecyclerView recyclerView = this.f13461a;
        if (recyclerView.mLayout.canScrollVertically()) {
            i10 = (int) f10;
            i3 = 0;
        } else if (recyclerView.mLayout.canScrollHorizontally()) {
            i3 = (int) f10;
            i10 = 0;
        } else {
            i3 = 0;
            i10 = 0;
        }
        if (i3 == 0 && i10 == 0) {
            return false;
        }
        recyclerView.stopScroll();
        return recyclerView.flingNoThresholdCheck(i3, i10);
    }

    @Override // androidx.core.view.InterfaceC0879j
    public float d() {
        float f10;
        RecyclerView recyclerView = this.f13461a;
        if (recyclerView.mLayout.canScrollVertically()) {
            f10 = recyclerView.mScaledVerticalScrollFactor;
        } else {
            if (!recyclerView.mLayout.canScrollHorizontally()) {
                return CropImageView.DEFAULT_ASPECT_RATIO;
            }
            f10 = recyclerView.mScaledHorizontalScrollFactor;
        }
        return -f10;
    }

    public void e(int i3) {
        RecyclerView recyclerView = this.f13461a;
        View childAt = recyclerView.getChildAt(i3);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i3);
    }

    @Override // androidx.core.view.InterfaceC0879j
    public void f() {
        this.f13461a.stopScroll();
    }
}
