package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.selects.f f35335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f35336g;

    public /* synthetic */ n0(p0 p0Var, kotlinx.coroutines.selects.f fVar, int i3) {
        this.f35334e = i3;
        this.f35336g = p0Var;
        this.f35335f = fVar;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        switch (this.f35334e) {
            case 0:
                p0 p0Var = this.f35336g;
                Object objR = p0Var.R();
                if (!(objR instanceof C2130t)) {
                    objR = D.L(objR);
                }
                this.f35335f.e(p0Var, objR);
                break;
            default:
                this.f35335f.e(this.f35336g, kotlin.m.f33901a);
                break;
        }
    }
}
