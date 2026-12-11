package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Z implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f35205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f35206b;

    public Z(Function2 function2, Ref$ObjectRef ref$ObjectRef) {
        this.f35205a = function2;
        this.f35206b = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__ReduceKt$first$$inlined$collectWhile$2$1 flowKt__ReduceKt$first$$inlined$collectWhile$2$1;
        Z z10;
        T t3;
        if (continuation instanceof FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) {
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) continuation;
            int i3 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, continuation);
        }
        Object objInvoke = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(objInvoke);
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0 = this;
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1 = obj;
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = 1;
            objInvoke = this.f35205a.invoke(obj, flowKt__ReduceKt$first$$inlined$collectWhile$2$1);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            z10 = this;
            t3 = obj;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1;
            z10 = (Z) flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0;
            kotlin.f.b(objInvoke);
            t3 = obj2;
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return kotlin.m.f33901a;
        }
        z10.f35206b.element = t3;
        throw new AbortFlowException(z10);
    }
}
