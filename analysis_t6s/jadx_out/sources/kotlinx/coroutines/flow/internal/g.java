package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends f {
    public g(InterfaceC2082i interfaceC2082i, int i3, BufferOverflow bufferOverflow, int i10) {
        super(interfaceC2082i, EmptyCoroutineContext.INSTANCE, (i10 & 4) != 0 ? -3 : i3, (i10 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final d g(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return new g(this.f35231d, hVar, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final InterfaceC2082i h() {
        return this.f35231d;
    }

    @Override // kotlinx.coroutines.flow.internal.f
    public final Object j(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objC = this.f35231d.c(interfaceC2084j, continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }
}
