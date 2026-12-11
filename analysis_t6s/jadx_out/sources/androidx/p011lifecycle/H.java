package androidx.p011lifecycle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends I implements InterfaceC0966y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C f13155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J f13156f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(J j, C c, O o3) {
        super(j, o3);
        this.f13156f = j;
        this.f13155e = c;
    }

    @Override // androidx.p011lifecycle.I
    public final void e() {
        this.f13155e.getLifecycle().c(this);
    }

    @Override // androidx.p011lifecycle.I
    public final boolean f(C c) {
        return this.f13155e == c;
    }

    @Override // androidx.p011lifecycle.I
    public final boolean g() {
        return this.f13155e.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED);
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        C c10 = this.f13155e;
        Lifecycle$State lifecycle$StateB = c10.getLifecycle().b();
        if (lifecycle$StateB == Lifecycle$State.DESTROYED) {
            this.f13156f.g(this.f13157a);
            return;
        }
        Lifecycle$State lifecycle$State = null;
        while (lifecycle$State != lifecycle$StateB) {
            b(g());
            lifecycle$State = lifecycle$StateB;
            lifecycle$StateB = c10.getLifecycle().b();
        }
    }
}
