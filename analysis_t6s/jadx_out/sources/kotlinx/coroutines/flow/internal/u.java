package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.s f35251a;

    public u(kotlinx.coroutines.channels.p pVar) {
        this.f35251a = pVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Object objS = this.f35251a.s(obj, continuation);
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : kotlin.m.f33901a;
    }
}
