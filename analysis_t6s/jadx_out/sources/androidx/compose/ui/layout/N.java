package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N implements e0, InterfaceC0751h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N f11477b = new N(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11478a;

    public /* synthetic */ N(int i3) {
        this.f11478a = i3;
    }

    @Override // androidx.compose.ui.layout.InterfaceC0751h
    public long a(long j, long j2) {
        switch (this.f11478a) {
            case 1:
                float fMin = Math.min(F.f.d(j2) / F.f.d(j), F.f.b(j2) / F.f.b(j));
                return AbstractC0760q.a(fMin, fMin);
            default:
                if (F.f.d(j) <= F.f.d(j2) && F.f.b(j) <= F.f.b(j2)) {
                    return AbstractC0760q.a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(F.f.d(j2) / F.f.d(j), F.f.b(j2) / F.f.b(j));
                return AbstractC0760q.a(fMin2, fMin2);
        }
    }

    @Override // androidx.compose.ui.layout.e0
    public void d(d0 d0Var) {
        d0Var.clear();
    }

    @Override // androidx.compose.ui.layout.e0
    public boolean l(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f11478a) {
            case 3:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
