package androidx.fragment.app;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements p203q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12878b;

    public /* synthetic */ C(Object obj, int i3) {
        this.f12877a = i3;
        this.f12878b = obj;
    }

    @Override // p203q.a
    public final androidx.activity.result.k apply(Object obj) {
        switch (this.f12877a) {
            case 0:
                H h10 = (H) this.f12878b;
                Object obj2 = h10.mHost;
                return obj2 instanceof androidx.activity.result.l ? ((androidx.activity.result.l) obj2).getActivityResultRegistry() : h10.requireActivity().getActivityResultRegistry();
            default:
                return (androidx.activity.result.k) this.f12878b;
        }
    }
}
