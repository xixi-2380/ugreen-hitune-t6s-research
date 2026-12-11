package io.mimi.sdk.profile.cards;

import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import io.mimi.sdk.testflow.activity.TestType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;", "visualization", "Lio/mimi/sdk/testflow/activity/TestType;", "latestTestType", "Lio/mimi/sdk/profile/cards/n;", "<anonymous>", "(Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;Lio/mimi/sdk/testflow/activity/TestType;)Lio/mimi/sdk/profile/cards/n;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.cards.YourPersonalizationCardViewModel$uiState$1", f = "YourPersonalizationCardViewModel.kt", l = {}, m = "invokeSuspend")
final class YourPersonalizationCardViewModel$uiState$1 extends SuspendLambda implements p051dc.o {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YourPersonalizationCardViewModel$uiState$1(o oVar, Continuation<? super YourPersonalizationCardViewModel$uiState$1> continuation) {
        super(3, continuation);
        this.this$0 = oVar;
    }

    @Override // p051dc.o
    public final Object invoke(PersonalizationVisualization personalizationVisualization, TestType testType, Continuation<? super n> continuation) {
        YourPersonalizationCardViewModel$uiState$1 yourPersonalizationCardViewModel$uiState$1 = new YourPersonalizationCardViewModel$uiState$1(this.this$0, continuation);
        yourPersonalizationCardViewModel$uiState$1.L$0 = personalizationVisualization;
        yourPersonalizationCardViewModel$uiState$1.L$1 = testType;
        return yourPersonalizationCardViewModel$uiState$1.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<PersonalizationLevelsItem> levels;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        PersonalizationVisualization personalizationVisualization = (PersonalizationVisualization) this.L$0;
        TestType testType = (TestType) this.L$1;
        o oVar = this.this$0;
        y[] yVarArr = o.f31761d;
        oVar.getClass();
        List<PersonalizationLevelsItem> list = null;
        if (personalizationVisualization != null && (levels = personalizationVisualization.getLevels()) != null && !levels.isEmpty()) {
            list = levels;
        }
        return (list == null || testType == TestType.PTT) ? l.f31759a : new m(list);
    }
}
