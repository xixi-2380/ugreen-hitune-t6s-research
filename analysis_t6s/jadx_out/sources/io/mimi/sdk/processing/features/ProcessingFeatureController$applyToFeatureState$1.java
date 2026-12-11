package io.mimi.sdk.processing.features;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.processing.features.ProcessingFeatureController", f = "ProcessingFeatureController.kt", l = {127, 128, 130, 135}, m = "applyToFeatureState")
final class ProcessingFeatureController$applyToFeatureState$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingFeatureController$applyToFeatureState$1(e eVar, Continuation<? super ProcessingFeatureController$applyToFeatureState$1> continuation) {
        super(continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProcessingFeatureController$applyToFeatureState$1 processingFeatureController$applyToFeatureState$1;
        e eVar;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        e eVar2 = this.this$0;
        eVar2.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            processingFeatureController$applyToFeatureState$1 = this;
        } else {
            processingFeatureController$applyToFeatureState$1 = new ProcessingFeatureController$applyToFeatureState$1(eVar2, this);
        }
        Object objInvoke = processingFeatureController$applyToFeatureState$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingFeatureController$applyToFeatureState$1.label;
        if (i10 == 0) {
            f.b(objInvoke);
            processingFeatureController$applyToFeatureState$1.L$0 = eVar2;
            processingFeatureController$applyToFeatureState$1.L$1 = null;
            processingFeatureController$applyToFeatureState$1.label = 1;
            new ProcessingFeatureController$setLoadingInProgress$2(null);
            throw null;
        }
        if (i10 == 1) {
            Function1 function1 = (Function1) processingFeatureController$applyToFeatureState$1.L$1;
            e eVar3 = (e) processingFeatureController$applyToFeatureState$1.L$0;
            f.b(objInvoke);
            processingFeatureController$applyToFeatureState$1.L$0 = eVar3;
            processingFeatureController$applyToFeatureState$1.L$1 = null;
            processingFeatureController$applyToFeatureState$1.label = 2;
            objInvoke = function1.invoke(processingFeatureController$applyToFeatureState$1);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            eVar = eVar3;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    f.b(objInvoke);
                    return b.f31666a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Exception exc = (Exception) processingFeatureController$applyToFeatureState$1.L$0;
                f.b(objInvoke);
                return new a(exc);
            }
            eVar = (e) processingFeatureController$applyToFeatureState$1.L$0;
            f.b(objInvoke);
        }
        Object value = ((Result) objInvoke).getValue();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
        if (thM711exceptionOrNullimpl == null) {
            processingFeatureController$applyToFeatureState$1.L$0 = null;
            processingFeatureController$applyToFeatureState$1.label = 3;
            eVar.getClass();
            new ProcessingFeatureController$commitValue$2(value, null);
            throw null;
        }
        Exception exc2 = thM711exceptionOrNullimpl instanceof Exception ? (Exception) thM711exceptionOrNullimpl : null;
        if (exc2 == null) {
            exc2 = new Exception(thM711exceptionOrNullimpl);
        }
        processingFeatureController$applyToFeatureState$1.L$0 = exc2;
        processingFeatureController$applyToFeatureState$1.label = 4;
        eVar.getClass();
        new ProcessingFeatureController$setLoadingFailure$2(exc2, null);
        throw null;
    }
}
