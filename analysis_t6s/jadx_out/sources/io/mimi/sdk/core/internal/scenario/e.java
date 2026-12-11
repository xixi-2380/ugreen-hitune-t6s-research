package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.x;
import io.mimi.sdk.core.internal.usecase.y;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f31541a;

    public e(f fVar) {
        this.f31541a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.common.observable.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Oa.a aVar, Continuation continuation) {
        LoadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1 loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1;
        e eVar;
        x xVar;
        String str;
        MimiTestResults.MimiPTTTestResult ptt;
        MimiTestResults.MimiMTTestResult mt;
        if (continuation instanceof LoadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1) {
            loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1 = (LoadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1) continuation;
            int i3 = loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1 = new LoadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1(this, continuation);
            }
        } else {
            loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1 = new LoadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1(this, continuation);
        }
        Object obj = loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            MimiTestResults mimiTestResults = (MimiTestResults) aVar.f3916a;
            f fVar = this.f31541a;
            String id2 = null;
            if (mimiTestResults == null || fVar.f31544d == null || !kotlin.jvm.internal.h.b(aVar.f3917b, Oa.b.f3918a)) {
                mimiTestResults = null;
            }
            if (mimiTestResults != null) {
                MimiTestResults.MimiMTTestResult mt2 = mimiTestResults.getMt();
                String id3 = mt2 != null ? mt2.getId() : null;
                MimiTestResults mimiTestResults2 = fVar.f31544d;
                if (kotlin.jvm.internal.h.b(id3, (mimiTestResults2 == null || (mt = mimiTestResults2.getMt()) == null) ? null : mt.getId())) {
                    MimiTestResults.MimiPTTTestResult ptt2 = mimiTestResults.getPtt();
                    String id4 = ptt2 != null ? ptt2.getId() : null;
                    MimiTestResults mimiTestResults3 = fVar.f31544d;
                    if (mimiTestResults3 != null && (ptt = mimiTestResults3.getPtt()) != null) {
                        id2 = ptt.getId();
                    }
                    if (!kotlin.jvm.internal.h.b(id4, id2)) {
                        xVar = fVar.f31543b;
                        str = fVar.c;
                        loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.L$0 = this;
                        loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.L$1 = aVar;
                        loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.label = 1;
                        if (((y) xVar).b(str, loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    xVar = fVar.f31543b;
                    str = fVar.c;
                    loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.L$0 = this;
                    loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.L$1 = aVar;
                    loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.label = 1;
                    if (((y) xVar).b(str, loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            eVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (Oa.a) loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.L$1;
            eVar = (e) loadPersonalizationVisualizationOnTestResultsChangeScenario$apply$2$emit$1.L$0;
            kotlin.f.b(obj);
        }
        eVar.f31541a.f31544d = (MimiTestResults) aVar.f3916a;
        return m.f33901a;
    }
}
