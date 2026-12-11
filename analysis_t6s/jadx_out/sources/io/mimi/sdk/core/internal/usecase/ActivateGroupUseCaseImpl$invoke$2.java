package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.model.group.MimiGroup;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\"\u0010\u0003\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/sdk/core/model/group/MimiGroup;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.ActivateGroupUseCaseImpl$invoke$2", f = "ActivateGroupUseCase.kt", l = {}, m = "invokeSuspend")
final class ActivateGroupUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiGroup $mimiGroup;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC1839a this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.ActivateGroupUseCaseImpl$invoke$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/group/MimiGroup;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function1 {
        final /* synthetic */ MimiGroup $mimiGroup;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MimiGroup mimiGroup) {
            super(1);
            this.$mimiGroup = mimiGroup;
        }

        @Override // kotlin.jvm.functions.Function1
        public final MimiGroup invoke(MimiGroup mimiGroup) {
            return this.$mimiGroup;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivateGroupUseCaseImpl$invoke$2(AbstractC1839a abstractC1839a, MimiGroup mimiGroup, Continuation<? super ActivateGroupUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = abstractC1839a;
        this.$mimiGroup = mimiGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ActivateGroupUseCaseImpl$invoke$2 activateGroupUseCaseImpl$invoke$2 = new ActivateGroupUseCaseImpl$invoke$2(this.this$0, this.$mimiGroup, continuation);
        activateGroupUseCaseImpl$invoke$2.L$0 = obj;
        return activateGroupUseCaseImpl$invoke$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
        return ((ActivateGroupUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
