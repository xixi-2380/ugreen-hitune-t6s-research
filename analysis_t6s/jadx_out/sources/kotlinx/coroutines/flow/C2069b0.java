package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2069b0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f35209a;

    public C2069b0(Ref$ObjectRef ref$ObjectRef) {
        this.f35209a = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.Object] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1;
        if (continuation instanceof FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1) {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1) continuation;
            int i3 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1(this, continuation);
        }
        Object obj2 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$0 = this;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$1 = obj;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label = 1;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r5 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$1;
        C2069b0 c2069b0 = (C2069b0) flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$0;
        kotlin.f.b(obj2);
        if (!((Boolean) obj2).booleanValue()) {
            return kotlin.m.f33901a;
        }
        c2069b0.f35209a.element = r5;
        throw new AbortFlowException(c2069b0);
    }
}
