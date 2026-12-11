package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.detection.C1836d;
import io.mimi.sdk.core.internal.processing.recommendation.k;
import io.mimi.sdk.core.internal.processing.recommendation.m;
import io.mimi.sdk.core.internal.processing.recommendation.q;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31532a;

    public g(k kVar) {
        this.f31532a = kVar;
    }

    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    public final /* bridge */ /* synthetic */ Object a(io.mimi.sdk.core.internal.processing.recommendation.e eVar, q qVar, Continuation continuation) {
        return b((m) qVar, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(m mVar, ContinuationImpl continuationImpl) {
        UnavailableWithActiveGroupChangedTransition$run$1 unavailableWithActiveGroupChangedTransition$run$1;
        io.mimi.sdk.core.internal.processing.recommendation.a aVar;
        if (continuationImpl instanceof UnavailableWithActiveGroupChangedTransition$run$1) {
            unavailableWithActiveGroupChangedTransition$run$1 = (UnavailableWithActiveGroupChangedTransition$run$1) continuationImpl;
            int i3 = unavailableWithActiveGroupChangedTransition$run$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unavailableWithActiveGroupChangedTransition$run$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unavailableWithActiveGroupChangedTransition$run$1 = new UnavailableWithActiveGroupChangedTransition$run$1(this, continuationImpl);
            }
        } else {
            unavailableWithActiveGroupChangedTransition$run$1 = new UnavailableWithActiveGroupChangedTransition$run$1(this, continuationImpl);
        }
        Object obj = unavailableWithActiveGroupChangedTransition$run$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unavailableWithActiveGroupChangedTransition$run$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            io.mimi.sdk.core.internal.processing.recommendation.a aVar2 = new io.mimi.sdk.core.internal.processing.recommendation.a(false, false, mVar.f31519a.equals(C1836d.k));
            if (!aVar2.a()) {
                return io.mimi.sdk.core.internal.processing.recommendation.d.f31468a;
            }
            io.mimi.sdk.core.internal.processing.recommendation.f fVar = io.mimi.sdk.core.internal.processing.recommendation.f.f31501b;
            unavailableWithActiveGroupChangedTransition$run$1.L$0 = aVar2;
            unavailableWithActiveGroupChangedTransition$run$1.label = 1;
            if (this.f31532a.d(fVar, unavailableWithActiveGroupChangedTransition$run$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = aVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (io.mimi.sdk.core.internal.processing.recommendation.a) unavailableWithActiveGroupChangedTransition$run$1.L$0;
            kotlin.f.b(obj);
        }
        return new io.mimi.sdk.core.internal.processing.recommendation.b(aVar);
    }
}
