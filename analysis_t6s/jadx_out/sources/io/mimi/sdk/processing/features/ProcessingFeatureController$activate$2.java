package io.mimi.sdk.processing.features;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "T", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.processing.features.ProcessingFeatureController$activate$2", f = "ProcessingFeatureController.kt", l = {85, 87}, m = "invokeSuspend")
final class ProcessingFeatureController$activate$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingFeatureController$activate$2(e eVar, Continuation<? super ProcessingFeatureController$activate$2> continuation) {
        super(1, continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new ProcessingFeatureController$activate$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            this.this$0.getClass();
            this.label = 1;
            throw null;
        }
        if (i3 == 1) {
            f.b(obj);
            c cVar = (c) obj;
            if (!(cVar instanceof a)) {
                if (!(cVar instanceof b)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.getClass();
                this.label = 2;
                throw null;
            }
            objM708constructorimpl = Result.m708constructorimpl(f.a(((a) cVar).f31665a));
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            Object value = ((Result) obj).getValue();
            e eVar = this.this$0;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
            if (thM711exceptionOrNullimpl == null) {
                objM708constructorimpl = Result.m708constructorimpl(value);
            } else {
                eVar.getClass();
                objM708constructorimpl = Result.m708constructorimpl(f.a(new Exception("Failed to fetch feature state when activating (null)", thM711exceptionOrNullimpl)));
            }
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Result<Object>> continuation) {
        return ((ProcessingFeatureController$activate$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
