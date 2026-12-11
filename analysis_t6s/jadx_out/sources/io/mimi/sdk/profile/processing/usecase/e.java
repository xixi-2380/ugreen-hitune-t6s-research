package io.mimi.sdk.profile.processing.usecase;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31915a;

    public e(InterfaceC2084j interfaceC2084j) {
        this.f31915a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        GetIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1 getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1;
        if (continuation instanceof GetIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1) {
            getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1 = (GetIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1) continuation;
            int i3 = getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1 = new GetIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1(this, continuation);
            }
        } else {
            getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1 = new GetIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1(this, continuation);
        }
        Object obj2 = getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            if (!(((io.mimi.sdk.processing.j) obj).f31681b instanceof io.mimi.sdk.processing.l)) {
                getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1.label = 1;
                if (this.f31915a.emit(obj, getIntensityParameterEventFlowUseCaseImpl$invoke$lambda$3$$inlined$filterNot$1$2$1) == coroutineSingletons) {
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
