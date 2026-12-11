package io.mimi.sdk.profile.usecase;

import io.mimi.sdk.core.model.config.TestParadigm;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.testflow.activity.TestType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f32018a;

    public g(InterfaceC2084j interfaceC2084j) {
        this.f32018a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        GetLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1 getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1;
        if (continuation instanceof GetLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1) {
            getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1 = (GetLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1) continuation;
            int i3 = getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1 = new GetLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1 = new GetLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiTestResults mimiTestResults = (MimiTestResults) obj;
            TestType testType = null;
            TestParadigm testParadigmLatestTakenTestType = mimiTestResults != null ? mimiTestResults.latestTakenTestType() : null;
            int i11 = testParadigmLatestTakenTestType == null ? -1 : f.f32017a[testParadigmLatestTakenTestType.ordinal()];
            if (i11 != -1) {
                if (i11 == 1) {
                    testType = TestType.MT;
                } else if (i11 == 2) {
                    testType = TestType.PTT;
                } else if (i11 != 3 && i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1.label = 1;
            if (this.f32018a.emit(testType, getLatestTestResultsTypeFlowUseCaseImpl$invoke$$inlined$map$1$2$1) == coroutineSingletons) {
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
