package com.ugreen.uikit.dialog;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "D", "Lkotlinx/coroutines/flow/j;", "Lcom/ugreen/uikit/dialog/z;", "result", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Lcom/ugreen/uikit/dialog/z;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.uikit.dialog.BaseDialogFragmentKt$completeAfterDismiss$1", f = "BaseDialogFragment.kt", l = {399}, m = "invokeSuspend")
final class BaseDialogFragmentKt$completeAfterDismiss$1 extends SuspendLambda implements p051dc.o {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public BaseDialogFragmentKt$completeAfterDismiss$1(Continuation<? super BaseDialogFragmentKt$completeAfterDismiss$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbstractC1726z abstractC1726z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            InterfaceC2084j interfaceC2084j = (InterfaceC2084j) this.L$0;
            AbstractC1726z abstractC1726z2 = (AbstractC1726z) this.L$1;
            this.L$0 = abstractC1726z2;
            this.label = 1;
            if (interfaceC2084j.emit(abstractC1726z2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            abstractC1726z = abstractC1726z2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC1726z = (AbstractC1726z) this.L$0;
            kotlin.f.b(obj);
        }
        abstractC1726z.getClass();
        return Boolean.valueOf(!(abstractC1726z instanceof C1723w));
    }

    @Override // p051dc.o
    public final Object invoke(InterfaceC2084j interfaceC2084j, AbstractC1726z abstractC1726z, Continuation<? super Boolean> continuation) {
        BaseDialogFragmentKt$completeAfterDismiss$1 baseDialogFragmentKt$completeAfterDismiss$1 = new BaseDialogFragmentKt$completeAfterDismiss$1(continuation);
        baseDialogFragmentKt$completeAfterDismiss$1.L$0 = interfaceC2084j;
        baseDialogFragmentKt$completeAfterDismiss$1.L$1 = abstractC1726z;
        return baseDialogFragmentKt$completeAfterDismiss$1.invokeSuspend(kotlin.m.f33901a);
    }
}
