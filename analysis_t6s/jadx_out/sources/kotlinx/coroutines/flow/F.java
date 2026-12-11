package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p051dc.o f35160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f35161b;

    public F(p051dc.o oVar, InterfaceC2084j interfaceC2084j) {
        this.f35160a = oVar;
        this.f35161b = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__EmittersKt$transform$1$1$emit$1 flowKt__EmittersKt$transform$1$1$emit$1;
        if (continuation instanceof FlowKt__EmittersKt$transform$1$1$emit$1) {
            flowKt__EmittersKt$transform$1$1$emit$1 = (FlowKt__EmittersKt$transform$1$1$emit$1) continuation;
            int i3 = flowKt__EmittersKt$transform$1$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$transform$1$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$transform$1$1$emit$1 = new FlowKt__EmittersKt$transform$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__EmittersKt$transform$1$1$emit$1 = new FlowKt__EmittersKt$transform$1$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__EmittersKt$transform$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__EmittersKt$transform$1$1$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            flowKt__EmittersKt$transform$1$1$emit$1.label = 1;
            if (this.f35160a.invoke(this.f35161b, obj, flowKt__EmittersKt$transform$1$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return kotlin.m.f33901a;
    }
}
