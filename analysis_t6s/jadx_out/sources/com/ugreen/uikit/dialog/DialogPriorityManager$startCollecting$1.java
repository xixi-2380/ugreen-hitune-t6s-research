package com.ugreen.uikit.dialog;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.uikit.dialog.DialogPriorityManager$startCollecting$1", f = "DialogPriorityManager.kt", l = {333}, m = "invokeSuspend")
final class DialogPriorityManager$startCollecting$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C1716o $request;
    int label;
    final /* synthetic */ C1718q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogPriorityManager$startCollecting$1(C1716o c1716o, C1718q c1718q, Continuation<? super DialogPriorityManager$startCollecting$1> continuation) {
        super(2, continuation);
        this.$request = c1716o;
        this.this$0 = c1718q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DialogPriorityManager$startCollecting$1(this.$request, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C1716o c1716o = this.$request;
            c1716o.f29774g = true;
            InterfaceC2082i interfaceC2082i = (InterfaceC2082i) c1716o.c.invoke();
            C1717p c1717p = new C1717p(this.this$0, this.$request);
            this.label = 1;
            if (interfaceC2082i.c(c1717p, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((DialogPriorityManager$startCollecting$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
