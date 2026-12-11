package io.mimi.sdk.testflow.steps.hearingtest.practice;

import Wb.c;
import com.alibaba.fastjson.asm.Opcodes;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import io.mimi.sdk.ux.widget.StyledTextView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@c(c = "io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeHteStep$updateUiForState$2", f = "PracticeHteStep.kt", l = {Opcodes.ARETURN}, m = "invokeSuspend")
final class PracticeHteStep$updateUiForState$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PracticeHteStep$updateUiForState$2(b bVar, Continuation<? super PracticeHteStep$updateUiForState$2> continuation) {
        super(1, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new PracticeHteStep$updateUiForState$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        if (i3 == 0) {
            f.b(obj);
            PracticeContentSection practiceContentSection = this.this$0.f32313R;
            if (practiceContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            this.label = 1;
            Eb.a aVar = practiceContentSection.c;
            if (aVar == null) {
                h.n("binding");
                throw null;
            }
            ((StyledTextView) aVar.f1355d).setVisibility(0);
            Object objE = practiceContentSection.e(ActivityIndicator$State.FAILURE, this);
            if (objE != coroutineSingletons) {
                objE = mVar;
            }
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        PracticeContentSection practiceContentSection2 = this.this$0.f32313R;
        if (practiceContentSection2 != null) {
            practiceContentSection2.c(true);
            return mVar;
        }
        h.n("contentSection");
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((PracticeHteStep$updateUiForState$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
