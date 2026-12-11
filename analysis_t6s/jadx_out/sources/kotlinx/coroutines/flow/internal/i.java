package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SuspendLambda f35235e;

    /* JADX WARN: Multi-variable type inference failed */
    public i(p051dc.o oVar, InterfaceC2082i interfaceC2082i, kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        super(interfaceC2082i, hVar, i3, bufferOverflow);
        this.f35235e = (SuspendLambda) oVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [dc.o, kotlin.coroutines.jvm.internal.SuspendLambda] */
    @Override // kotlinx.coroutines.flow.internal.d
    public final d g(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return new i(this.f35235e, this.f35231d, hVar, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.f
    public final Object j(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objL = D.l(new ChannelFlowTransformLatest$flowCollect$3(this, interfaceC2084j, null), continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }
}
