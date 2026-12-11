package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC1001q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13262b;
    public int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13263d;

    public final void a(int i3, int i10) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i11 = this.f13263d;
        int i12 = i11 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i12 >= iArr.length) {
            int[] iArr3 = new int[i11 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i12] = i3;
        iArr4[i12 + 1] = i10;
        this.f13263d++;
    }

    public final void b(RecyclerView recyclerView, boolean z10) {
        this.f13263d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC1004s0 abstractC1004s0 = recyclerView.mLayout;
        if (recyclerView.mAdapter == null || abstractC1004s0 == null || !abstractC1004s0.isItemPrefetchEnabled()) {
            return;
        }
        if (z10) {
            if (!recyclerView.mAdapterHelper.g()) {
                abstractC1004s0.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
            }
        } else if (!recyclerView.hasPendingAdapterUpdates()) {
            abstractC1004s0.collectAdjacentPrefetchPositions(this.f13261a, this.f13262b, recyclerView.mState, this);
        }
        int i3 = this.f13263d;
        if (i3 > abstractC1004s0.mPrefetchMaxCountObserved) {
            abstractC1004s0.mPrefetchMaxCountObserved = i3;
            abstractC1004s0.mPrefetchMaxObservedInInitialPrefetch = z10;
            recyclerView.mRecycler.n();
        }
    }
}
