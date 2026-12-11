package io.mimi.sdk.testflow.steps.setup.headphones;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$loadHeadphones$1", f = "SetUpHeadphonesSelectionStep.kt", l = {193, 200}, m = "invokeSuspend")
final class SetUpHeadphonesSelectionStep$loadHeadphones$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $delayLoadingStateOnError;
    Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetUpHeadphonesSelectionStep$loadHeadphones$1(g gVar, boolean z10, Continuation<? super SetUpHeadphonesSelectionStep$loadHeadphones$1> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$delayLoadingStateOnError = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new SetUpHeadphonesSelectionStep$loadHeadphones$1(this.this$0, this.$delayLoadingStateOnError, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b7, code lost:
    
        if (kotlinx.coroutines.D.m(1000, r8) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesSelectionStep$loadHeadphones$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((SetUpHeadphonesSelectionStep$loadHeadphones$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
