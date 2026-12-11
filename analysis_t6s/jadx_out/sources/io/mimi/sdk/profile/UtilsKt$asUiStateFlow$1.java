package io.mimi.sdk.profile;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "it", "Lkotlin/m;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.UtilsKt$asUiStateFlow$1", f = "Utils.kt", l = {}, m = "invokeSuspend")
final class UtilsKt$asUiStateFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Qa.b $log;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$asUiStateFlow$1(Qa.b bVar, Continuation<? super UtilsKt$asUiStateFlow$1> continuation) {
        super(2, continuation);
        this.$log = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        UtilsKt$asUiStateFlow$1 utilsKt$asUiStateFlow$1 = new UtilsKt$asUiStateFlow$1(this.$log, continuation);
        utilsKt$asUiStateFlow$1.L$0 = obj;
        return utilsKt$asUiStateFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Object obj2 = this.L$0;
        Qa.b.a(this.$log, "Emitting uiState: " + obj2);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super kotlin.m> continuation) {
        return ((UtilsKt$asUiStateFlow$1) create(obj, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
