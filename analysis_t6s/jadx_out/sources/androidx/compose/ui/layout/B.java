package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f11453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11454b;

    public B(C c, Object obj) {
        this.f11453a = c;
        this.f11454b = obj;
    }

    @Override // androidx.compose.ui.layout.a0
    public final int a() {
        androidx.compose.ui.node.B b10 = (androidx.compose.ui.node.B) this.f11453a.j.get(this.f11454b);
        if (b10 != null) {
            return ((androidx.compose.runtime.collection.a) b10.l()).f10714a.c;
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.a0
    public final void b(int i3, long j) {
        C c = this.f11453a;
        androidx.compose.ui.node.B b10 = (androidx.compose.ui.node.B) c.j.get(this.f11454b);
        if (b10 == null || !b10.A()) {
            return;
        }
        int i10 = ((androidx.compose.runtime.collection.a) b10.l()).f10714a.c;
        if (i3 < 0 || i3 >= i10) {
            throw new IndexOutOfBoundsException("Index (" + i3 + ") is out of bound of [0, " + i10 + ')');
        }
        if (b10.B()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        androidx.compose.ui.node.B b11 = c.f11455a;
        b11.f11566m = true;
        ((androidx.compose.ui.platform.r) androidx.compose.ui.node.E.B(b10)).s((androidx.compose.ui.node.B) ((androidx.compose.runtime.collection.a) b10.l()).get(i3), j);
        b11.f11566m = false;
    }

    @Override // androidx.compose.ui.layout.a0
    public final void dispose() {
        C c = this.f11453a;
        androidx.compose.ui.node.B b10 = c.f11455a;
        c.d();
        androidx.compose.ui.node.B b11 = (androidx.compose.ui.node.B) c.j.remove(this.f11454b);
        if (b11 != null) {
            if (c.f11466o <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            int i3 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.i(b11);
            int i10 = ((androidx.compose.runtime.collection.a) b10.n()).f10714a.c;
            int i11 = c.f11466o;
            if (i3 < i10 - i11) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            c.f11465n++;
            c.f11466o = i11 - 1;
            int i12 = (((androidx.compose.runtime.collection.a) b10.n()).f10714a.c - c.f11466o) - c.f11465n;
            b10.f11566m = true;
            b10.E(i3, i12, 1);
            b10.f11566m = false;
            c.c(i12);
        }
    }
}
