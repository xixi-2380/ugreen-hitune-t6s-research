package io.mimi.sdk.profile.cards;

import android.view.View;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.C2074e;
import p186ob.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.cards.YourAccountCardFragment$onViewCreated$1$1", f = "YourAccountCardFragment.kt", l = {43}, m = "invokeSuspend")
final class YourAccountCardFragment$onViewCreated$1$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ p $this_with;
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ YourAccountCardFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YourAccountCardFragment$onViewCreated$1$1(YourAccountCardFragment yourAccountCardFragment, View view, p pVar, Continuation<? super YourAccountCardFragment$onViewCreated$1$1> continuation) {
        super(1, continuation);
        this.this$0 = yourAccountCardFragment;
        this.$view = view;
        this.$this_with = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new YourAccountCardFragment$onViewCreated$1$1(this.this$0, this.$view, this.$this_with, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C2074e c2074e = ((io.mimi.sdk.profile.personalized.g) this.this$0.f31735b.getValue()).f31865l;
            j jVar = new j(1, this.$view, this.$this_with);
            this.label = 1;
            if (c2074e.c(jVar, this) == coroutineSingletons) {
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
        return ((YourAccountCardFragment$onViewCreated$1$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
