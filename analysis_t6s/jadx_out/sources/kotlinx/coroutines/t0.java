package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends kotlin.coroutines.a implements InterfaceC2117g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0 f35412b = new t0(C2134x.f35418b);

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final N C(Function1 function1) {
        return u0.f35413a;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final kotlin.sequences.j getChildren() {
        return kotlin.sequences.g.f34985a;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final InterfaceC2117g0 getParent() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final Object l(ContinuationImpl continuationImpl) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final N m(boolean z10, boolean z11, Function1 function1) {
        return u0.f35413a;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final CancellationException n() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final InterfaceC2125n r(p0 p0Var) {
        return u0.f35413a;
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.InterfaceC2117g0, kotlinx.coroutines.channels.r
    public final void a(CancellationException cancellationException) {
    }
}
