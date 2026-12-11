package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0976e extends AbstractC0974d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.D0 f13460d;

    public C0976e(androidx.fragment.app.D0 d10) {
        this.f13460d = d10;
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final boolean a(int i3, int i10) {
        androidx.fragment.app.D0 d10 = this.f13460d;
        Object obj = d10.c.get(i3);
        Object obj2 = d10.f12885d.get(i10);
        if (obj != null && obj2 != null) {
            return ((AbstractC0974d) ((C0980g) d10.f12887f).f13465b.c).b(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final boolean c(int i3, int i10) {
        androidx.fragment.app.D0 d10 = this.f13460d;
        Object obj = d10.c.get(i3);
        Object obj2 = d10.f12885d.get(i10);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        return ((AbstractC0974d) ((C0980g) d10.f12887f).f13465b.c).d(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final void i(int i3, int i10) {
        androidx.fragment.app.D0 d10 = this.f13460d;
        Object obj = d10.c.get(i3);
        Object obj2 = d10.f12885d.get(i10);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        Object obj3 = ((C0980g) d10.f12887f).f13465b.c;
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final int j() {
        return this.f13460d.f12885d.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final int k() {
        return this.f13460d.c.size();
    }
}
