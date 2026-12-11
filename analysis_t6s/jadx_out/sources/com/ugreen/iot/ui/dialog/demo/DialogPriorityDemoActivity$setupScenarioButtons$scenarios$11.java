package com.ugreen.iot.ui.dialog.demo;

import com.jieli.lib.gif.GifError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/ugreen/iot/ui/dialog/demo/DialogPriorityDemoActivity;", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/ui/dialog/demo/DialogPriorityDemoActivity;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11", f = "DialogPriorityDemoActivity.kt", l = {GifError.ERR_D_DATA_TOO_BIG}, m = "invokeSuspend")
final class DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    public DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11(Continuation<? super DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11 dialogPriorityDemoActivity$setupScenarioButtons$scenarios$11 = new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11(continuation);
        dialogPriorityDemoActivity$setupScenarioButtons$scenarios$11.L$0 = obj;
        return dialogPriorityDemoActivity$setupScenarioButtons$scenarios$11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(DialogPriorityDemoActivity dialogPriorityDemoActivity, Continuation<? super m> continuation) {
        return ((DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11) create(dialogPriorityDemoActivity, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            DialogPriorityDemoActivity dialogPriorityDemoActivity = (DialogPriorityDemoActivity) this.L$0;
            this.label = 1;
            if (DialogPriorityDemoActivity.E(dialogPriorityDemoActivity, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }
}
