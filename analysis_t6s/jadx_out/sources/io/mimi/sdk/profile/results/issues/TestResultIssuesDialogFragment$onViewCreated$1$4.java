package io.mimi.sdk.profile.results.issues;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.flow.F0;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment$onViewCreated$1$4", f = "TestResultIssuesDialogFragment.kt", l = {100}, m = "invokeSuspend")
final class TestResultIssuesDialogFragment$onViewCreated$1$4 extends SuspendLambda implements Function1 {
    final /* synthetic */ p186ob.c $this_with;
    int label;
    final /* synthetic */ TestResultIssuesDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestResultIssuesDialogFragment$onViewCreated$1$4(TestResultIssuesDialogFragment testResultIssuesDialogFragment, p186ob.c cVar, Continuation<? super TestResultIssuesDialogFragment$onViewCreated$1$4> continuation) {
        super(1, continuation);
        this.this$0 = testResultIssuesDialogFragment;
        this.$this_with = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new TestResultIssuesDialogFragment$onViewCreated$1$4(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            F0 f10 = this.this$0.m().f31946g;
            io.mimi.sdk.common.observable.a aVar = new io.mimi.sdk.common.observable.a(1, this.this$0, this.$this_with);
            this.label = 1;
            if (L0.l(f10.f35162a, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((TestResultIssuesDialogFragment$onViewCreated$1$4) create(continuation)).invokeSuspend(m.f33901a);
    }
}
