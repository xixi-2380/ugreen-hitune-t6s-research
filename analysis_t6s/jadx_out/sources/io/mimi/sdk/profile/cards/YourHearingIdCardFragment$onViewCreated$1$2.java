package io.mimi.sdk.profile.cards;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.C2074e;
import p186ob.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.cards.YourHearingIdCardFragment$onViewCreated$1$2", f = "YourHearingIdCardFragment.kt", l = {48}, m = "invokeSuspend")
final class YourHearingIdCardFragment$onViewCreated$1$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ q $this_with;
    int label;
    final /* synthetic */ YourHearingIdCardFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YourHearingIdCardFragment$onViewCreated$1$2(YourHearingIdCardFragment yourHearingIdCardFragment, q qVar, Continuation<? super YourHearingIdCardFragment$onViewCreated$1$2> continuation) {
        super(1, continuation);
        this.this$0 = yourHearingIdCardFragment;
        this.$this_with = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new YourHearingIdCardFragment$onViewCreated$1$2(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C2074e c2074e = ((io.mimi.sdk.profile.personalized.g) this.this$0.c.getValue()).f31865l;
            c cVar = new c(this.$this_with, 6);
            this.label = 1;
            if (c2074e.c(cVar, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((YourHearingIdCardFragment$onViewCreated$1$2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
