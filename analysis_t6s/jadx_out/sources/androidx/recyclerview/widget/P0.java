package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P0 extends AbstractC1014x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13375a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q0 f13376b;

    public P0(Q0 q3) {
        this.f13376b = q3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrollStateChanged(RecyclerView recyclerView, int i3) {
        if (i3 == 0 && this.f13375a) {
            this.f13375a = false;
            this.f13376b.snapToTargetExistingView();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrolled(RecyclerView recyclerView, int i3, int i10) {
        if (i3 == 0 && i10 == 0) {
            return;
        }
        this.f13375a = true;
    }
}
