package io.mimi.sdk.profile.usecase;

import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f32013a;

    public b(InterfaceC2084j interfaceC2084j) {
        this.f32013a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        GetLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1 getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1;
        List<PersonalizationLevelsItem> levels;
        if (continuation instanceof GetLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1) {
            getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1 = (GetLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1) continuation;
            int i3 = getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1 = new GetLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1(this, continuation);
            }
        } else {
            getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1 = new GetLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1(this, continuation);
        }
        Object obj2 = getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            PersonalizationVisualization personalizationVisualization = (PersonalizationVisualization) ((Oa.a) obj).f3916a;
            if (personalizationVisualization != null && (levels = personalizationVisualization.getLevels()) != null && (!levels.isEmpty())) {
                getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1.label = 1;
                if (this.f32013a.emit(obj, getLatestPersonalizationVisualizationFlowUseCaseImpl$invoke$$inlined$filter$2$2$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return kotlin.m.f33901a;
    }
}
