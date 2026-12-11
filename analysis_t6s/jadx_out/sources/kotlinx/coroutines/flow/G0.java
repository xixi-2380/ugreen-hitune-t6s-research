package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G0 implements T0, InterfaceC2082i, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0 f35163a;

    public G0(E0 e10) {
        this.f35163a = e10;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final InterfaceC2082i b(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return (((i3 < 0 || i3 >= 2) && i3 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? AbstractC2086k.o(this, hVar, i3, bufferOverflow) : this;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        return this.f35163a.c(interfaceC2084j, continuation);
    }

    @Override // kotlinx.coroutines.flow.T0
    public final Object getValue() {
        return this.f35163a.getValue();
    }
}
