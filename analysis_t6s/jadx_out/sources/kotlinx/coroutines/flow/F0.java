package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F0 implements I0, InterfaceC2082i, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L0 f35162a;

    public F0(L0 l3) {
        this.f35162a = l3;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final InterfaceC2082i b(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return AbstractC2086k.o(this, hVar, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        return L0.l(this.f35162a, interfaceC2084j, continuation);
    }
}
