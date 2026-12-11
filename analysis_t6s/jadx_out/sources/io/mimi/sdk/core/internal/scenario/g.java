package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.x;
import io.mimi.sdk.core.internal.usecase.y;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f31545a;

    public g(h hVar) {
        this.f31545a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.common.observable.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Oa.a aVar, Continuation continuation) {
        LoadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1 loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1;
        g gVar;
        if (continuation instanceof LoadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1) {
            loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1 = (LoadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1) continuation;
            int i3 = loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1 = new LoadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1(this, continuation);
            }
        } else {
            loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1 = new LoadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1(this, continuation);
        }
        Object obj = loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            MimiUser mimiUser = (MimiUser) aVar.f3916a;
            if (mimiUser != null) {
                h hVar = this.f31545a;
                if (hVar.f31548d != null && kotlin.jvm.internal.h.b(aVar.f3917b, Oa.b.f3918a)) {
                    MimiUser mimiUser2 = hVar.f31548d;
                    if (!kotlin.jvm.internal.h.b(mimiUser2 != null ? mimiUser2.getYearOfBirth() : null, mimiUser.getYearOfBirth())) {
                        x xVar = hVar.f31547b;
                        String str = hVar.c;
                        loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.L$0 = this;
                        loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.L$1 = aVar;
                        loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.label = 1;
                        if (((y) xVar).b(str, loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
            }
            gVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (Oa.a) loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.L$1;
            gVar = (g) loadPersonalizationVisualizationOnUserDateOfBirthChangedScenario$apply$2$emit$1.L$0;
            kotlin.f.b(obj);
        }
        gVar.f31545a.f31548d = (MimiUser) aVar.f3916a;
        return m.f33901a;
    }
}
