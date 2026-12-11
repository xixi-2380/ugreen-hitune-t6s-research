package io.mimi.sdk.profile.processing.usecase;

import io.mimi.sdk.profile.processing.PresetType;
import io.mimi.sdk.profile.processing.p;
import io.mimi.sdk.profile.processing.r;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31914a;

    public d(InterfaceC2084j interfaceC2084j) {
        this.f31914a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        GetFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1 getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1;
        if (continuation instanceof GetFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1) {
            getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1 = (GetFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1) continuation;
            int i3 = getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1 = new GetFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1 = new GetFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            p pVar = (p) obj;
            r rVar = pVar.f31896b;
            PresetType presetType = pVar.f31895a;
            if (presetType == null) {
                presetType = PresetType.RECOMMENDED;
            }
            io.mimi.sdk.profile.processing.a aVar = new io.mimi.sdk.profile.processing.a(rVar, presetType);
            getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label = 1;
            if (this.f31914a.emit(aVar, getFineTuningEventFlowUseCaseImpl$invoke$$inlined$map$1$2$1) == coroutineSingletons) {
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
