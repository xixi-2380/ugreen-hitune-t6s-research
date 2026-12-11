package com.ugreen.iot.ui.dialog;

import com.ugreen.iot.viewModel.AbstractC1637v;
import com.ugreen.iot.viewModel.C1636u;
import com.ugreen.uikit.dialog.UActionSheet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/v;", "effect", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/v;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dialog.EnvDialogController$show$1$2", f = "EnvDialogController.kt", l = {}, m = "invokeSuspend")
final class EnvDialogController$show$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ UActionSheet $actionSheet;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvDialogController$show$1$2(u uVar, UActionSheet uActionSheet, Continuation<? super EnvDialogController$show$1$2> continuation) {
        super(2, continuation);
        this.this$0 = uVar;
        this.$actionSheet = uActionSheet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        EnvDialogController$show$1$2 envDialogController$show$1$2 = new EnvDialogController$show$1$2(this.this$0, this.$actionSheet, continuation);
        envDialogController$show$1$2.L$0 = obj;
        return envDialogController$show$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1637v abstractC1637v, Continuation<? super kotlin.m> continuation) {
        return ((EnvDialogController$show$1$2) create(abstractC1637v, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        if (!(((AbstractC1637v) this.L$0) instanceof C1636u)) {
            throw new NoWhenBranchMatchedException();
        }
        com.ugreen.iot.base.f fVar = this.this$0.f28648a;
        com.ugreen.iot.base.f.i();
        this.this$0.f28649b.invoke();
        this.$actionSheet.dismiss();
        return kotlin.m.f33901a;
    }
}
