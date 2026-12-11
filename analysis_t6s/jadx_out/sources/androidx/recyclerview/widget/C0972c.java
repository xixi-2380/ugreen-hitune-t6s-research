package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0972c implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13455a;

    @Override // androidx.recyclerview.widget.Y
    public void a(int i3, int i10) {
        ((AbstractC0979f0) this.f13455a).notifyItemRangeInserted(i3, i10);
    }

    @Override // androidx.recyclerview.widget.Y
    public void b(int i3, int i10) {
        ((AbstractC0979f0) this.f13455a).notifyItemRangeRemoved(i3, i10);
    }

    @Override // androidx.recyclerview.widget.Y
    public void c(int i3, int i10, Object obj) {
        ((AbstractC0979f0) this.f13455a).notifyItemRangeChanged(i3, i10, obj);
    }

    @Override // androidx.recyclerview.widget.Y
    public void d(int i3, int i10) {
        ((AbstractC0979f0) this.f13455a).notifyItemMoved(i3, i10);
    }
}
