package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.detection.u;
import io.mimi.sdk.core.internal.processing.recommendation.k;
import io.mimi.sdk.core.internal.processing.recommendation.o;
import io.mimi.sdk.core.internal.processing.recommendation.q;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31533a;

    public h(k kVar) {
        this.f31533a = kVar;
    }

    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    public final /* bridge */ /* synthetic */ Object a(io.mimi.sdk.core.internal.processing.recommendation.e eVar, q qVar, Continuation continuation) {
        return b((o) qVar, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(o oVar, ContinuationImpl continuationImpl) {
        UnavailableWithUserTestResultsChangedTransition$run$1 unavailableWithUserTestResultsChangedTransition$run$1;
        io.mimi.sdk.core.internal.processing.recommendation.a aVar;
        if (continuationImpl instanceof UnavailableWithUserTestResultsChangedTransition$run$1) {
            unavailableWithUserTestResultsChangedTransition$run$1 = (UnavailableWithUserTestResultsChangedTransition$run$1) continuationImpl;
            int i3 = unavailableWithUserTestResultsChangedTransition$run$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unavailableWithUserTestResultsChangedTransition$run$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unavailableWithUserTestResultsChangedTransition$run$1 = new UnavailableWithUserTestResultsChangedTransition$run$1(this, continuationImpl);
            }
        } else {
            unavailableWithUserTestResultsChangedTransition$run$1 = new UnavailableWithUserTestResultsChangedTransition$run$1(this, continuationImpl);
        }
        Object obj = unavailableWithUserTestResultsChangedTransition$run$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unavailableWithUserTestResultsChangedTransition$run$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            io.mimi.sdk.core.internal.processing.recommendation.a aVar2 = new io.mimi.sdk.core.internal.processing.recommendation.a(false, oVar.f31521a instanceof u, false);
            if (!aVar2.a()) {
                return io.mimi.sdk.core.internal.processing.recommendation.d.f31468a;
            }
            io.mimi.sdk.core.internal.processing.recommendation.f fVar = io.mimi.sdk.core.internal.processing.recommendation.f.f31501b;
            unavailableWithUserTestResultsChangedTransition$run$1.L$0 = aVar2;
            unavailableWithUserTestResultsChangedTransition$run$1.label = 1;
            if (this.f31533a.d(fVar, unavailableWithUserTestResultsChangedTransition$run$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = aVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (io.mimi.sdk.core.internal.processing.recommendation.a) unavailableWithUserTestResultsChangedTransition$run$1.L$0;
            kotlin.f.b(obj);
        }
        return new io.mimi.sdk.core.internal.processing.recommendation.b(aVar);
    }
}
