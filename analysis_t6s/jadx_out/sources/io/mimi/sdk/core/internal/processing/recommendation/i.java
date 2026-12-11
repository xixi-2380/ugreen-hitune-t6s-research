package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31504a;

    public i(j jVar) {
        this.f31504a = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object emit(q qVar, Continuation continuation) {
        RecommendationEngine$startImpl$1$1$emit$1 recommendationEngine$startImpl$1$1$emit$1;
        q qVar2;
        j jVar;
        long j;
        if (continuation instanceof RecommendationEngine$startImpl$1$1$emit$1) {
            recommendationEngine$startImpl$1$1$emit$1 = (RecommendationEngine$startImpl$1$1$emit$1) continuation;
            int i3 = recommendationEngine$startImpl$1$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationEngine$startImpl$1$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommendationEngine$startImpl$1$1$emit$1 = new RecommendationEngine$startImpl$1$1$emit$1(this, continuation);
            }
        } else {
            recommendationEngine$startImpl$1$1$emit$1 = new RecommendationEngine$startImpl$1$1$emit$1(this, continuation);
        }
        Object obj = recommendationEngine$startImpl$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = recommendationEngine$startImpl$1$1$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            j jVar2 = this.f31504a;
            l lVar = jVar2.f31509e;
            if (lVar != null) {
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(jVar2, j.f31505f[0]).f4320a, 3, "----> Processing Recommendation Trigger: " + qVar, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                recommendationEngine$startImpl$1$1$emit$1.L$0 = qVar;
                recommendationEngine$startImpl$1$1$emit$1.L$1 = jVar2;
                recommendationEngine$startImpl$1$1$emit$1.J$0 = jCurrentTimeMillis;
                recommendationEngine$startImpl$1$1$emit$1.label = 1;
                if (lVar.b(qVar, recommendationEngine$startImpl$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                qVar2 = qVar;
                jVar = jVar2;
                j = jCurrentTimeMillis;
            }
            return kotlin.m.f33901a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = recommendationEngine$startImpl$1$1$emit$1.J$0;
        jVar = (j) recommendationEngine$startImpl$1$1$emit$1.L$1;
        qVar2 = (q) recommendationEngine$startImpl$1$1$emit$1.L$0;
        kotlin.f.b(obj);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        y[] yVarArr = j.f31505f;
        jVar.getClass();
        p031c5.e eVar2 = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(jVar, j.f31505f[0]).f4320a, 3, "<---- Processed Recommendation Trigger: " + qVar2 + ", took: " + jCurrentTimeMillis2 + "ms ", null);
        return kotlin.m.f33901a;
    }
}
