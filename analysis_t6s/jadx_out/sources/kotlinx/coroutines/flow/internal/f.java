package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC2082i f35231d;

    public f(InterfaceC2082i interfaceC2082i, kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        super(hVar, i3, bufferOverflow);
        this.f35231d = interfaceC2082i;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e A[RETURN] */
    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objC;
        if (this.f35230b == -3) {
            kotlin.coroutines.h context = continuation.getContext();
            kotlin.coroutines.h hVarB = D.B(context, this.f35229a);
            if (kotlin.jvm.internal.h.b(hVarB, context)) {
                Object objJ = j(interfaceC2084j, continuation);
                if (objJ == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objJ;
                }
            } else {
                kotlin.coroutines.c cVar = kotlin.coroutines.c.f33864a;
                if (kotlin.jvm.internal.h.b(hVarB.get(cVar), context.get(cVar))) {
                    kotlin.coroutines.h context2 = continuation.getContext();
                    if (!(interfaceC2084j instanceof u ? true : interfaceC2084j instanceof r)) {
                        interfaceC2084j = new x(interfaceC2084j, context2);
                    }
                    Object objB = b.b(hVarB, interfaceC2084j, kotlinx.coroutines.internal.u.b(hVarB), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), continuation);
                    if (objB == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return objB;
                    }
                } else {
                    objC = super.c(interfaceC2084j, continuation);
                    if (objC == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return objC;
                    }
                }
            }
        } else {
            objC = super.c(interfaceC2084j, continuation);
            if (objC == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objC;
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.p pVar, Continuation continuation) {
        Object objJ = j(new u(pVar), continuation);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : kotlin.m.f33901a;
    }

    public abstract Object j(InterfaceC2084j interfaceC2084j, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.d
    public final String toString() {
        return this.f35231d + " -> " + super.toString();
    }
}
