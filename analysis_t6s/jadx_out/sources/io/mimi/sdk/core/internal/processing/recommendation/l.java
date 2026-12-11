package io.mimi.sdk.core.internal.processing.recommendation;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31516d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(l.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f31517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f31518b;
    public e c;

    public l(c cVar, t transitionRegistry) {
        kotlin.jvm.internal.h.g(transitionRegistry, "transitionRegistry");
        this.f31517a = transitionRegistry;
        p031c5.e eVar = Qa.b.f4319b;
        this.f31518b = new kotlinx.coroutines.sync.d();
        this.c = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(e eVar, q qVar, ContinuationImpl continuationImpl) {
        RecommendationStateMachineImpl$processTrigger$3 recommendationStateMachineImpl$processTrigger$3;
        String strConcat;
        if (continuationImpl instanceof RecommendationStateMachineImpl$processTrigger$3) {
            recommendationStateMachineImpl$processTrigger$3 = (RecommendationStateMachineImpl$processTrigger$3) continuationImpl;
            int i3 = recommendationStateMachineImpl$processTrigger$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationStateMachineImpl$processTrigger$3.label = i3 - Integer.MIN_VALUE;
            } else {
                recommendationStateMachineImpl$processTrigger$3 = new RecommendationStateMachineImpl$processTrigger$3(this, continuationImpl);
            }
        } else {
            recommendationStateMachineImpl$processTrigger$3 = new RecommendationStateMachineImpl$processTrigger$3(this, continuationImpl);
        }
        Object objA = recommendationStateMachineImpl$processTrigger$3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = recommendationStateMachineImpl$processTrigger$3.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            Class<?> cls = eVar.getClass();
            Class<?> cls2 = qVar.getClass();
            t tVar = this.f31517a;
            tVar.getClass();
            Object obj = tVar.f31525a.get(new s(cls, cls2));
            io.mimi.sdk.core.internal.processing.recommendation.transition.f fVar = obj instanceof io.mimi.sdk.core.internal.processing.recommendation.transition.f ? (io.mimi.sdk.core.internal.processing.recommendation.transition.f) obj : null;
            p031c5.e eVar2 = Qa.b.f4319b;
            Qa.b bVarY = p031c5.e.y(this, f31516d[0]);
            if (fVar == null || (strConcat = "Will run transition: ".concat(fVar.getClass().getSimpleName())) == null) {
                strConcat = "No matching Transition";
            }
            p031c5.e.t(bVarY.f4320a, 3, "----- ".concat(strConcat), null);
            if (fVar == null) {
                return eVar;
            }
            recommendationStateMachineImpl$processTrigger$3.L$0 = eVar;
            recommendationStateMachineImpl$processTrigger$3.label = 1;
            objA = fVar.a(eVar, qVar, recommendationStateMachineImpl$processTrigger$3);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (e) recommendationStateMachineImpl$processTrigger$3.L$0;
            kotlin.f.b(objA);
        }
        e eVar3 = (e) objA;
        return eVar3 == null ? eVar : eVar3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(q qVar, ContinuationImpl continuationImpl) throws Throwable {
        RecommendationStateMachineImpl$processTrigger$1 recommendationStateMachineImpl$processTrigger$1;
        q qVar2;
        l lVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        l lVar2;
        q qVar3;
        if (continuationImpl instanceof RecommendationStateMachineImpl$processTrigger$1) {
            recommendationStateMachineImpl$processTrigger$1 = (RecommendationStateMachineImpl$processTrigger$1) continuationImpl;
            int i3 = recommendationStateMachineImpl$processTrigger$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationStateMachineImpl$processTrigger$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommendationStateMachineImpl$processTrigger$1 = new RecommendationStateMachineImpl$processTrigger$1(this, continuationImpl);
            }
        } else {
            recommendationStateMachineImpl$processTrigger$1 = new RecommendationStateMachineImpl$processTrigger$1(this, continuationImpl);
        }
        Object obj = recommendationStateMachineImpl$processTrigger$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = recommendationStateMachineImpl$processTrigger$1.label;
        y[] yVarArr = f31516d;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                recommendationStateMachineImpl$processTrigger$1.L$0 = this;
                recommendationStateMachineImpl$processTrigger$1.L$1 = qVar;
                kotlinx.coroutines.sync.d dVar = this.f31518b;
                recommendationStateMachineImpl$processTrigger$1.L$2 = dVar;
                recommendationStateMachineImpl$processTrigger$1.label = 1;
                if (dVar.c(recommendationStateMachineImpl$processTrigger$1) != coroutineSingletons) {
                    qVar2 = qVar;
                    lVar = this;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = (l) recommendationStateMachineImpl$processTrigger$1.L$3;
                aVar2 = (kotlinx.coroutines.sync.a) recommendationStateMachineImpl$processTrigger$1.L$2;
                qVar3 = (q) recommendationStateMachineImpl$processTrigger$1.L$1;
                lVar2 = (l) recommendationStateMachineImpl$processTrigger$1.L$0;
                try {
                    kotlin.f.b(obj);
                    aVar2 = aVar2;
                    lVar.c = (e) obj;
                    lVar2.getClass();
                    p031c5.e eVar = Qa.b.f4319b;
                    p031c5.e.t(p031c5.e.y(lVar2, yVarArr[0]).f4320a, 3, "<---- Handled trigger: " + qVar3 + " next state: " + lVar2.c, null);
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    return kotlin.m.f33901a;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) recommendationStateMachineImpl$processTrigger$1.L$2;
            qVar2 = (q) recommendationStateMachineImpl$processTrigger$1.L$1;
            l lVar3 = (l) recommendationStateMachineImpl$processTrigger$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar3;
            lVar = lVar3;
            lVar.getClass();
            p031c5.e eVar2 = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(lVar, yVarArr[0]).f4320a, 3, "----> Handling trigger: " + qVar2 + " when in " + lVar.c, null);
            e eVar3 = lVar.c;
            recommendationStateMachineImpl$processTrigger$1.L$0 = lVar;
            recommendationStateMachineImpl$processTrigger$1.L$1 = qVar2;
            recommendationStateMachineImpl$processTrigger$1.L$2 = aVar;
            recommendationStateMachineImpl$processTrigger$1.L$3 = lVar;
            recommendationStateMachineImpl$processTrigger$1.label = 2;
            Object objA = lVar.a(eVar3, qVar2, recommendationStateMachineImpl$processTrigger$1);
            if (objA != coroutineSingletons) {
                aVar2 = aVar;
                obj = objA;
                lVar2 = lVar;
                qVar3 = qVar2;
                lVar.c = (e) obj;
                lVar2.getClass();
                p031c5.e eVar4 = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(lVar2, yVarArr[0]).f4320a, 3, "<---- Handled trigger: " + qVar3 + " next state: " + lVar2.c, null);
                ((kotlinx.coroutines.sync.d) aVar2).e(null);
                return kotlin.m.f33901a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }
}
