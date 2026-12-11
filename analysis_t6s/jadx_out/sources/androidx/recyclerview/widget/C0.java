package androidx.recyclerview.widget;

import androidx.core.view.AbstractC0872f0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0 extends AbstractC0983h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f13280a;

    public C0(RecyclerView recyclerView) {
        this.f13280a = recyclerView;
    }

    public final void a() {
        RecyclerView recyclerView = this.f13280a;
        if (!recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            recyclerView.postOnAnimation(runnable);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0983h0
    public final void onChanged() {
        RecyclerView recyclerView = this.f13280a;
        recyclerView.assertNotInLayoutOrScroll(null);
        recyclerView.mState.f13317f = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (recyclerView.mAdapterHelper.g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC0983h0
    public final void onItemRangeChanged(int i3, int i10, Object obj) {
        RecyclerView recyclerView = this.f13280a;
        recyclerView.assertNotInLayoutOrScroll(null);
        C0970b c0970b = recyclerView.mAdapterHelper;
        ArrayList arrayList = c0970b.f13449b;
        if (i10 < 1) {
            return;
        }
        arrayList.add(c0970b.h(4, obj, i3, i10));
        c0970b.f13452f |= 4;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0983h0
    public final void onItemRangeInserted(int i3, int i10) {
        RecyclerView recyclerView = this.f13280a;
        recyclerView.assertNotInLayoutOrScroll(null);
        C0970b c0970b = recyclerView.mAdapterHelper;
        ArrayList arrayList = c0970b.f13449b;
        if (i10 < 1) {
            return;
        }
        arrayList.add(c0970b.h(1, null, i3, i10));
        c0970b.f13452f |= 1;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0983h0
    public final void onItemRangeMoved(int i3, int i10, int i11) {
        RecyclerView recyclerView = this.f13280a;
        recyclerView.assertNotInLayoutOrScroll(null);
        C0970b c0970b = recyclerView.mAdapterHelper;
        ArrayList arrayList = c0970b.f13449b;
        if (i3 == i10) {
            return;
        }
        if (i11 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        arrayList.add(c0970b.h(8, null, i3, i10));
        c0970b.f13452f |= 8;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0983h0
    public final void onItemRangeRemoved(int i3, int i10) {
        RecyclerView recyclerView = this.f13280a;
        recyclerView.assertNotInLayoutOrScroll(null);
        C0970b c0970b = recyclerView.mAdapterHelper;
        ArrayList arrayList = c0970b.f13449b;
        if (i10 < 1) {
            return;
        }
        arrayList.add(c0970b.h(2, null, i3, i10));
        c0970b.f13452f |= 2;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0983h0
    public final void onStateRestorationPolicyChanged() {
        AbstractC0979f0 abstractC0979f0;
        RecyclerView recyclerView = this.f13280a;
        if (recyclerView.mPendingSavedState == null || (abstractC0979f0 = recyclerView.mAdapter) == null || !abstractC0979f0.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }
}
