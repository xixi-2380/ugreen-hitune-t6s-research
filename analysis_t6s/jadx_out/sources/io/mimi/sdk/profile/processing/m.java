package io.mimi.sdk.profile.processing;

import io.mimi.sdk.processing.model.Personalization;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31890a;

    public m(InterfaceC2084j interfaceC2084j) {
        this.f31890a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        FineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1 fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1;
        if (continuation instanceof FineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1) {
            fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1 = (FineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1) continuation;
            int i3 = fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1 = new FineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1 = new FineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            Personalization.PersonalizationPreset personalizationPreset = (Personalization.PersonalizationPreset) ((io.mimi.sdk.processing.j) obj).f31680a;
            i iVar = new i(personalizationPreset != null ? personalizationPreset.getPayload() : null);
            fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1.label = 1;
            if (this.f31890a.emit(iVar, fineTuningPresetRepositoryImpl$presetPayloadFlow$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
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
