package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class O extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f35058f;

    public /* synthetic */ O(Object obj, int i3) {
        this.f35057e = i3;
        this.f35058f = obj;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        switch (this.f35057e) {
            case 0:
                ((N) this.f35058f).dispose();
                break;
            case 1:
                ((InterfaceC2063e0) this.f35058f).a(th);
                break;
            case 2:
                k0 k0Var = (k0) this.f35058f;
                Object objR = i().R();
                if (!(objR instanceof C2130t)) {
                    k0Var.resumeWith(Result.m708constructorimpl(D.L(objR)));
                } else {
                    k0Var.resumeWith(Result.m708constructorimpl(kotlin.f.a(((C2130t) objR).f35411a)));
                }
                break;
            default:
                ((C2122k) this.f35058f).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                break;
        }
    }
}
