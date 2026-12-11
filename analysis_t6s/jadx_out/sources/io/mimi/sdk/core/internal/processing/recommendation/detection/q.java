package io.mimi.sdk.core.internal.processing.recommendation.detection;

import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31492a;

    public q(InterfaceC2084j interfaceC2084j, s sVar) {
        this.f31492a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        UserTestResultsChangedDetector$detect$$inlined$map$1$2$1 userTestResultsChangedDetector$detect$$inlined$map$1$2$1;
        Object mVar;
        if (continuation instanceof UserTestResultsChangedDetector$detect$$inlined$map$1$2$1) {
            userTestResultsChangedDetector$detect$$inlined$map$1$2$1 = (UserTestResultsChangedDetector$detect$$inlined$map$1$2$1) continuation;
            int i3 = userTestResultsChangedDetector$detect$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userTestResultsChangedDetector$detect$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userTestResultsChangedDetector$detect$$inlined$map$1$2$1 = new UserTestResultsChangedDetector$detect$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            userTestResultsChangedDetector$detect$$inlined$map$1$2$1 = new UserTestResultsChangedDetector$detect$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = userTestResultsChangedDetector$detect$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userTestResultsChangedDetector$detect$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiTestResults mimiTestResults = (MimiTestResults) obj;
            if (mimiTestResults == null) {
                mVar = n.f31489a;
            } else if (mimiTestResults.getMt() == null && mimiTestResults.getPtt() == null) {
                mVar = l.f31487a;
            } else {
                MimiTestResults.MimiMTTestResult mt = mimiTestResults.getMt();
                String id2 = mt != null ? mt.getId() : null;
                MimiTestResults.MimiPTTTestResult ptt = mimiTestResults.getPtt();
                mVar = new m(androidx.compose.foundation.text.o.g('|', id2, ptt != null ? ptt.getId() : null));
            }
            userTestResultsChangedDetector$detect$$inlined$map$1$2$1.label = 1;
            if (this.f31492a.emit(mVar, userTestResultsChangedDetector$detect$$inlined$map$1$2$1) == coroutineSingletons) {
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
