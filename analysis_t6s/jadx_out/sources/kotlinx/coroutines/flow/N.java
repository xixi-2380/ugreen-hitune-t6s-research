package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class N implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f35183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f35184b;
    public final /* synthetic */ Function2 c;

    public N(Ref$BooleanRef ref$BooleanRef, InterfaceC2084j interfaceC2084j, Function2 function2) {
        this.f35183a = ref$BooleanRef;
        this.f35184b = interfaceC2084j;
        this.c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        N n6;
        InterfaceC2084j interfaceC2084j;
        if (continuation instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) continuation;
            int i3 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
        }
        Object objInvoke = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.f.b(objInvoke);
                return mVar;
            }
            if (i10 == 2) {
                obj = flowKt__LimitKt$dropWhile$1$1$emit$1.L$1;
                n6 = (N) flowKt__LimitKt$dropWhile$1$1$emit$1.L$0;
                kotlin.f.b(objInvoke);
                if (!((Boolean) objInvoke).booleanValue()) {
                    n6.f35183a.element = true;
                    interfaceC2084j = n6.f35184b;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
                    if (interfaceC2084j.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objInvoke);
            }
            return mVar;
        }
        kotlin.f.b(objInvoke);
        if (this.f35183a.element) {
            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 1;
            if (this.f35184b.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) != coroutineSingletons) {
                return mVar;
            }
        } else {
            flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = this;
            flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = obj;
            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 2;
            objInvoke = this.c.invoke(obj, flowKt__LimitKt$dropWhile$1$1$emit$1);
            if (objInvoke != coroutineSingletons) {
                n6 = this;
                if (!((Boolean) objInvoke).booleanValue()) {
                    n6.f35183a.element = true;
                    interfaceC2084j = n6.f35184b;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
                    if (interfaceC2084j.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == coroutineSingletons) {
                    }
                }
                return mVar;
            }
        }
        return coroutineSingletons;
    }
}
