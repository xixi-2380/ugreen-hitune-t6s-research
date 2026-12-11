package io.mimi.sdk.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.CoroutineUtilsKt$launchHandled$1", f = "CoroutineUtils.kt", l = {20}, m = "invokeSuspend")
final class CoroutineUtilsKt$launchHandled$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineUtilsKt$launchHandled$1(Function2 function2, Continuation<? super CoroutineUtilsKt$launchHandled$1> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        CoroutineUtilsKt$launchHandled$1 coroutineUtilsKt$launchHandled$1 = new CoroutineUtilsKt$launchHandled$1(this.$block, continuation);
        coroutineUtilsKt$launchHandled$1.L$0 = obj;
        return coroutineUtilsKt$launchHandled$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                B b10 = (B) this.L$0;
                Function2 function2 = this.$block;
                this.label = 1;
                if (function2.invoke(b10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof MimiCoreException)) {
                throw e10;
            }
            Za.a.f6800a.a().b(e10, null);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((CoroutineUtilsKt$launchHandled$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
