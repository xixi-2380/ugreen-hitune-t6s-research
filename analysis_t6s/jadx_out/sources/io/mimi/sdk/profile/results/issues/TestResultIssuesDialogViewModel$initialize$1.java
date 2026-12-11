package io.mimi.sdk.profile.results.issues;

import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.results.issues.TestResultIssuesDialogViewModel$initialize$1", f = "TestResultIssuesDialogViewModel.kt", l = {58}, m = "invokeSuspend")
final class TestResultIssuesDialogViewModel$initialize$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<TestResultIssueUiData> $resultIssues;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TestResultIssuesDialogViewModel$initialize$1(f fVar, List<? extends TestResultIssueUiData> list, Continuation<? super TestResultIssuesDialogViewModel$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$resultIssues = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TestResultIssuesDialogViewModel$initialize$1(this.this$0, this.$resultIssues, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            f fVar = this.this$0;
            fVar.f31944e = this.$resultIssues;
            L0 l3 = fVar.f31945f;
            this.label = 1;
            if (l3.emit(c.f31940a, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        f fVar2 = this.this$0;
        U0 u3 = fVar2.f31947h;
        Boolean boolValueOf = Boolean.valueOf(!fVar2.f31944e.isEmpty());
        u3.getClass();
        u3.l(null, boolValueOf);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TestResultIssuesDialogViewModel$initialize$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
