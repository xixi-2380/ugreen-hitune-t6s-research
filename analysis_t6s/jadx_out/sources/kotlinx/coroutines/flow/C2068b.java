package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2068b extends C2074e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SuspendLambda f35208e;

    /* JADX WARN: Multi-variable type inference failed */
    public C2068b(Function2 function2, kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        super(function2, hVar, i3, bufferOverflow);
        this.f35208e = (SuspendLambda) function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.C2074e, kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.p pVar, Continuation continuation) {
        CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1;
        if (continuation instanceof CallbackFlowBuilder$collectTo$1) {
            callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo$1) continuation;
            int i3 = callbackFlowBuilder$collectTo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                callbackFlowBuilder$collectTo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, continuation);
            }
        } else {
            callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, continuation);
        }
        Object obj = callbackFlowBuilder$collectTo$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = callbackFlowBuilder$collectTo$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            callbackFlowBuilder$collectTo$1.L$0 = pVar;
            callbackFlowBuilder$collectTo$1.label = 1;
            if (super.f(pVar, callbackFlowBuilder$collectTo$1) == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pVar = (kotlinx.coroutines.channels.p) callbackFlowBuilder$collectTo$1.L$0;
            kotlin.f.b(obj);
        }
        if (pVar.t()) {
            return kotlin.m.f33901a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.C2074e, kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.flow.internal.d g(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return new C2068b(this.f35208e, hVar, i3, bufferOverflow);
    }
}
