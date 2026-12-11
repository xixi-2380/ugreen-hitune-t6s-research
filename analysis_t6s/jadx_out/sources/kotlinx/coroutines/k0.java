package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends C2122k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p0 f35325i;

    public k0(p0 p0Var, Continuation continuation) {
        super(1, continuation);
        this.f35325i = p0Var;
    }

    @Override // kotlinx.coroutines.C2122k
    public final Throwable o(p0 p0Var) {
        Throwable thB;
        Object objR = this.f35325i.R();
        if (!(objR instanceof m0) || (thB = ((m0) objR).b()) == null) {
            return objR instanceof C2130t ? ((C2130t) objR).f35411a : p0Var.n();
        }
        return thB;
    }

    @Override // kotlinx.coroutines.C2122k
    public final String z() {
        return "AwaitContinuation";
    }
}
