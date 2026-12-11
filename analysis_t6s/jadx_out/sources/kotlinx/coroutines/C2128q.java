package kotlinx.coroutines;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: renamed from: kotlinx.coroutines.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2128q extends p0 implements InterfaceC2127p {
    @Override // kotlinx.coroutines.G
    public final Object c() throws Throwable {
        Object objR = R();
        if (objR instanceof InterfaceC2057b0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objR instanceof C2130t) {
            throw ((C2130t) objR).f35411a;
        }
        return D.L(objR);
    }

    @Override // kotlinx.coroutines.G
    public final Object d(SuspendLambda suspendLambda) throws Throwable {
        Object objA = A(suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objA;
    }
}
