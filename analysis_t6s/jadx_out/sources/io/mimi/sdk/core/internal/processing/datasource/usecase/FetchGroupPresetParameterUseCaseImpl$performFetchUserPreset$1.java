package io.mimi.sdk.core.internal.processing.datasource.usecase;

import Wb.c;
import com.ugreen.unisdk.h6magic.custom.ota.e;
import io.mimi.sdk.core.model.MimiPersonalizationRoute;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@c(c = "io.mimi.sdk.core.internal.processing.datasource.usecase.FetchGroupPresetParameterUseCaseImpl", f = "FetchGroupPresetParameterUseCase.kt", l = {41}, m = "performFetchUserPreset")
final class FetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1(a aVar, Continuation<? super FetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1 fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        a aVar = this.this$0;
        aVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1 = this;
        } else {
            fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1 = new FetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1(aVar, this);
        }
        Object objJ = fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1.label;
        if (i10 == 0) {
            f.b(objJ);
            e eVar = aVar.f31458b;
            MimiPersonalizationRoute.Profile profile = new MimiPersonalizationRoute.Profile(null, null, 3, null);
            fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1.label = 1;
            objJ = eVar.j(profile, fetchGroupPresetParameterUseCaseImpl$performFetchUserPreset$1);
            if (objJ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objJ);
        }
        return ((Personalization) objJ).getPreset();
    }
}
