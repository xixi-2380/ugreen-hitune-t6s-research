package io.mimi.sdk.core.internal.processing.datasource.usecase;

import Wb.c;
import io.mimi.sdk.core.internal.usecase.u;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@c(c = "io.mimi.sdk.core.internal.processing.datasource.usecase.FetchGroupPresetParameterUseCaseImpl", f = "FetchGroupPresetParameterUseCase.kt", l = {38}, m = "performFetchGroupPreset")
final class FetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1(a aVar, Continuation<? super FetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        FetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1 fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        a aVar = this.this$0;
        aVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1 = this;
        } else {
            fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1 = new FetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1(aVar, this);
        }
        Object objA = fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1.label;
        if (i10 == 0) {
            f.b(objA);
            u uVar = aVar.f31457a;
            fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1.label = 1;
            objA = uVar.a(null, fetchGroupPresetParameterUseCaseImpl$performFetchGroupPreset$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objA);
        }
        return ((Personalization) objA).getPreset();
    }
}
