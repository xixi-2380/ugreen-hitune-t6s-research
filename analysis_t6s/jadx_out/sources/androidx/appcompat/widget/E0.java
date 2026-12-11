package androidx.appcompat.widget;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G0 f7630a;

    public E0(G0 g3) {
        this.f7630a = g3;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i3) {
        G0 g3 = this.f7630a;
        C0 c10 = g3.f7654r;
        B b10 = g3.f7660z;
        if (i3 != 1 || b10.getInputMethodMode() == 2 || b10.getContentView() == null) {
            return;
        }
        g3.f7658v.removeCallbacks(c10);
        c10.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i3, int i10, int i11) {
    }
}
