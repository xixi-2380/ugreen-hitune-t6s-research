package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.x;
import io.mimi.sdk.core.internal.usecase.y;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f31549a;

    public i(h hVar) {
        this.f31549a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.common.observable.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Oa.a aVar, Continuation continuation) {
        LoadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1 loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1;
        i iVar;
        if (continuation instanceof LoadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1) {
            loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1 = (LoadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1) continuation;
            int i3 = loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1 = new LoadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1(this, continuation);
            }
        } else {
            loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1 = new LoadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1(this, continuation);
        }
        Object obj = loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            h hVar = this.f31549a;
            if (p095h3.d.G(aVar, hVar.f31548d) || p095h3.d.H(aVar, hVar.f31548d)) {
                x xVar = hVar.f31547b;
                String str = hVar.c;
                loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.L$0 = this;
                loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.L$1 = aVar;
                loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.label = 1;
                if (((y) xVar).b(str, loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            iVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (Oa.a) loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.L$1;
            iVar = (i) loadPersonalizationVisualizationOnUserLoginScenario$apply$2$emit$1.L$0;
            kotlin.f.b(obj);
        }
        iVar.f31549a.f31548d = (MimiUser) aVar.f3916a;
        return m.f33901a;
    }
}
