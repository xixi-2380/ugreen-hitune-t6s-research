package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: kotlinx.coroutines.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2054a extends p0 implements Continuation, B {
    public final kotlin.coroutines.h c;

    public AbstractC2054a(kotlin.coroutines.h hVar, boolean z10) {
        super(z10);
        U((InterfaceC2117g0) hVar.get(C2134x.f35418b));
        this.c = hVar.plus(this);
    }

    @Override // kotlinx.coroutines.p0
    public final String H() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.c;
    }

    @Override // kotlinx.coroutines.p0
    public final void T(CompletionHandlerException completionHandlerException) {
        D.u(completionHandlerException, this.c);
    }

    @Override // kotlinx.coroutines.p0
    public final void e0(Object obj) {
        if (!(obj instanceof C2130t)) {
            l0(obj);
        } else {
            C2130t c2130t = (C2130t) obj;
            k0(c2130t.f35411a, C2130t.f35410b.get(c2130t) != 0);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return this.c;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj);
        if (thM711exceptionOrNullimpl != null) {
            obj = new C2130t(thM711exceptionOrNullimpl, false);
        }
        Object objZ = Z(obj);
        if (objZ == D.f35044e) {
            return;
        }
        z(objZ);
    }

    public void l0(Object obj) {
    }

    public void k0(Throwable th, boolean z10) {
    }
}
