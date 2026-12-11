package io.mimi.sdk.core.internal.processing.recommendation;

import io.mimi.sdk.core.controller.processing.exception.ProcessingRecommendationSupersededException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f31510g = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(k.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p082g1.a f31511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2133w f31512b;
    public final kotlinx.coroutines.sync.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f31513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlinx.coroutines.channels.c f31514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x0 f31515f;

    public k(p082g1.a aVar, AbstractC2133w dispatcher) {
        kotlin.jvm.internal.h.g(dispatcher, "dispatcher");
        this.f31511a = aVar;
        this.f31512b = dispatcher;
        p031c5.e eVar = Qa.b.f4319b;
        this.c = new kotlinx.coroutines.sync.d();
        this.f31513d = new kotlinx.coroutines.sync.d();
        this.f31514e = kotlinx.coroutines.channels.l.a(0, 7, null);
        this.f31515f = D.A(D.c(dispatcher), null, null, new RecommendationProcessorImpl$initializeRecommendationProcessor$1(this, null), 3);
    }

    public static final Object a(k kVar, h result, Continuation continuation) {
        io.mimi.sdk.core.internal.processing.recommendation.action.d bVar;
        io.mimi.sdk.processing.o oVar = (io.mimi.sdk.processing.o) kVar.f31511a.f30455b;
        kotlin.jvm.internal.h.g(result, "result");
        if (result.equals(g.f31503a)) {
            bVar = new io.mimi.sdk.core.internal.processing.recommendation.action.a(oVar);
        } else if (result.equals(f.c)) {
            bVar = new io.mimi.sdk.core.internal.processing.recommendation.action.c(oVar);
        } else {
            if (!result.equals(f.f31501b)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = new io.mimi.sdk.core.internal.processing.recommendation.action.b(oVar);
        }
        p031c5.e.t(kVar.c().f4320a, 3, "Processing recommendation: " + result + " by performing action: " + bVar, null);
        Object objE = kVar.e(result, bVar, (ContinuationImpl) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : kotlin.m.f33901a;
    }

    public final void b(h hVar) {
        x0 x0Var = this.f31515f;
        if (x0Var != null) {
            x0Var.E(new ProcessingRecommendationSupersededException("Processing recommendation(s) superseded by: " + hVar));
            p031c5.e.t(c().f4320a, 3, "Processing of existing Recommendations cancelled due to " + hVar, null);
        }
        this.f31514e.a(null);
        this.f31514e = kotlinx.coroutines.channels.l.a(0, 7, null);
    }

    public final Qa.b c() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f31510g[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(h hVar, ContinuationImpl continuationImpl) {
        RecommendationProcessorImpl$process$1 recommendationProcessorImpl$process$1;
        k kVar;
        kotlinx.coroutines.sync.a aVar;
        if (continuationImpl instanceof RecommendationProcessorImpl$process$1) {
            recommendationProcessorImpl$process$1 = (RecommendationProcessorImpl$process$1) continuationImpl;
            int i3 = recommendationProcessorImpl$process$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationProcessorImpl$process$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommendationProcessorImpl$process$1 = new RecommendationProcessorImpl$process$1(this, continuationImpl);
            }
        } else {
            recommendationProcessorImpl$process$1 = new RecommendationProcessorImpl$process$1(this, continuationImpl);
        }
        Object obj = recommendationProcessorImpl$process$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = recommendationProcessorImpl$process$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                p031c5.e.t(c().f4320a, 3, "Processing Recommendation requested: " + hVar, null);
                recommendationProcessorImpl$process$1.L$0 = this;
                recommendationProcessorImpl$process$1.L$1 = hVar;
                kotlinx.coroutines.sync.d dVar = this.c;
                recommendationProcessorImpl$process$1.L$2 = dVar;
                recommendationProcessorImpl$process$1.label = 1;
                if (dVar.c(recommendationProcessorImpl$process$1) != coroutineSingletons) {
                    kVar = this;
                    aVar = dVar;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) recommendationProcessorImpl$process$1.L$2;
            h hVar2 = (h) recommendationProcessorImpl$process$1.L$1;
            kVar = (k) recommendationProcessorImpl$process$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar2;
            hVar = hVar2;
            kVar.getClass();
            if (hVar instanceof g) {
                kVar.b(hVar);
                kVar.f31515f = D.A(D.c(kVar.f31512b), null, null, new RecommendationProcessorImpl$initializeRecommendationProcessor$1(kVar, null), 3);
            }
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            p031c5.e.t(kVar.c().f4320a, 3, "Processing Recommendation queued: " + hVar, null);
            recommendationProcessorImpl$process$1.L$0 = null;
            recommendationProcessorImpl$process$1.L$1 = null;
            recommendationProcessorImpl$process$1.L$2 = null;
            recommendationProcessorImpl$process$1.label = 2;
            Object objS = kVar.f31514e.s(hVar, recommendationProcessorImpl$process$1);
            if (objS != coroutineSingletons) {
                objS = mVar;
            }
            return objS == coroutineSingletons ? coroutineSingletons : mVar;
        } catch (Throwable th) {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(h hVar, io.mimi.sdk.core.internal.processing.recommendation.action.d dVar, ContinuationImpl continuationImpl) {
        RecommendationProcessorImpl$runRecommendationAction$1 recommendationProcessorImpl$runRecommendationAction$1;
        k kVar;
        h hVar2;
        Exception e10;
        ProcessingRecommendationFailedException e11;
        ProcessingRecommendationSupersededException e12;
        long j;
        if (continuationImpl instanceof RecommendationProcessorImpl$runRecommendationAction$1) {
            recommendationProcessorImpl$runRecommendationAction$1 = (RecommendationProcessorImpl$runRecommendationAction$1) continuationImpl;
            int i3 = recommendationProcessorImpl$runRecommendationAction$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationProcessorImpl$runRecommendationAction$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommendationProcessorImpl$runRecommendationAction$1 = new RecommendationProcessorImpl$runRecommendationAction$1(this, continuationImpl);
            }
        } else {
            recommendationProcessorImpl$runRecommendationAction$1 = new RecommendationProcessorImpl$runRecommendationAction$1(this, continuationImpl);
        }
        Object obj = recommendationProcessorImpl$runRecommendationAction$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = recommendationProcessorImpl$runRecommendationAction$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                recommendationProcessorImpl$runRecommendationAction$1.L$0 = this;
                recommendationProcessorImpl$runRecommendationAction$1.L$1 = hVar;
                recommendationProcessorImpl$runRecommendationAction$1.J$0 = jCurrentTimeMillis;
                recommendationProcessorImpl$runRecommendationAction$1.label = 1;
                if (dVar.a(recommendationProcessorImpl$runRecommendationAction$1) == obj2) {
                    return obj2;
                }
                kVar = this;
                hVar2 = hVar;
                j = jCurrentTimeMillis;
            } catch (ProcessingRecommendationSupersededException e13) {
                kVar = this;
                hVar2 = hVar;
                e12 = e13;
                p031c5.e.t(kVar.c().f4320a, 4, "Recommendation(s): " + hVar2 + " was superseded. " + e12.getMessage(), null);
            } catch (ProcessingRecommendationFailedException e14) {
                kVar = this;
                hVar2 = hVar;
                e11 = e14;
                p031c5.e.t(kVar.c().f4320a, 4, "Unable to apply recommendation: " + hVar2, e11);
            } catch (Exception e15) {
                kVar = this;
                hVar2 = hVar;
                e10 = e15;
                kVar.c().b("FATAL: Unable to apply recommendation: " + hVar2, e10);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = recommendationProcessorImpl$runRecommendationAction$1.J$0;
            hVar2 = (h) recommendationProcessorImpl$runRecommendationAction$1.L$1;
            kVar = (k) recommendationProcessorImpl$runRecommendationAction$1.L$0;
            try {
                kotlin.f.b(obj);
            } catch (ProcessingRecommendationSupersededException e16) {
                e12 = e16;
                p031c5.e.t(kVar.c().f4320a, 4, "Recommendation(s): " + hVar2 + " was superseded. " + e12.getMessage(), null);
            } catch (ProcessingRecommendationFailedException e17) {
                e11 = e17;
                p031c5.e.t(kVar.c().f4320a, 4, "Unable to apply recommendation: " + hVar2, e11);
            } catch (Exception e18) {
                e10 = e18;
                kVar.c().b("FATAL: Unable to apply recommendation: " + hVar2, e10);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        p031c5.e.t(kVar.c().f4320a, 3, "Successfully applied recommendation: " + hVar2 + ", took: " + jCurrentTimeMillis2 + "ms", null);
        return kotlin.m.f33901a;
    }
}
