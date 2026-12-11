package io.mimi.sdk.profile.usecase;

import io.mimi.sdk.core.model.config.TestParadigm;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f32021a;

    public i(InterfaceC2084j interfaceC2084j) {
        this.f32021a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        GetPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1 getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1;
        if (continuation instanceof GetPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1) {
            getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1 = (GetPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1) continuation;
            int i3 = getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1 = new GetPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1 = new GetPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiTestResults mimiTestResults = (MimiTestResults) obj;
            MimiTestResults.MimiPTTTestResult ptt = null;
            if ((mimiTestResults != null ? mimiTestResults.latestTakenTestType() : null) != TestParadigm.PTT) {
                mimiTestResults = null;
            }
            if (mimiTestResults != null) {
                ptt = mimiTestResults.getPtt();
                kotlin.jvm.internal.h.e(ptt, "null cannot be cast to non-null type io.mimi.sdk.core.model.tests.MimiTestResults.MimiPTTTestResult");
            }
            getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1.label = 1;
            if (this.f32021a.emit(ptt, getPttTestResultIfLatestUseCaseImpl$invoke$$inlined$map$1$2$1) == coroutineSingletons) {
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
