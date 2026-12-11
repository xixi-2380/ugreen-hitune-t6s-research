package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.detection.E;
import io.mimi.sdk.core.internal.processing.recommendation.k;
import io.mimi.sdk.core.internal.processing.recommendation.p;
import io.mimi.sdk.core.internal.processing.recommendation.q;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31534a;

    public i(k kVar) {
        this.f31534a = kVar;
    }

    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    public final /* bridge */ /* synthetic */ Object a(io.mimi.sdk.core.internal.processing.recommendation.e eVar, q qVar, Continuation continuation) {
        return b((p) qVar, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p pVar, ContinuationImpl continuationImpl) {
        UnavailableWithUserYearOfBirthChangedTransition$run$1 unavailableWithUserYearOfBirthChangedTransition$run$1;
        io.mimi.sdk.core.internal.processing.recommendation.a aVar;
        if (continuationImpl instanceof UnavailableWithUserYearOfBirthChangedTransition$run$1) {
            unavailableWithUserYearOfBirthChangedTransition$run$1 = (UnavailableWithUserYearOfBirthChangedTransition$run$1) continuationImpl;
            int i3 = unavailableWithUserYearOfBirthChangedTransition$run$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unavailableWithUserYearOfBirthChangedTransition$run$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unavailableWithUserYearOfBirthChangedTransition$run$1 = new UnavailableWithUserYearOfBirthChangedTransition$run$1(this, continuationImpl);
            }
        } else {
            unavailableWithUserYearOfBirthChangedTransition$run$1 = new UnavailableWithUserYearOfBirthChangedTransition$run$1(this, continuationImpl);
        }
        Object obj = unavailableWithUserYearOfBirthChangedTransition$run$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unavailableWithUserYearOfBirthChangedTransition$run$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            io.mimi.sdk.core.internal.processing.recommendation.a aVar2 = new io.mimi.sdk.core.internal.processing.recommendation.a(pVar.f31522a instanceof E, false, false);
            if (!aVar2.a()) {
                return io.mimi.sdk.core.internal.processing.recommendation.d.f31468a;
            }
            io.mimi.sdk.core.internal.processing.recommendation.f fVar = io.mimi.sdk.core.internal.processing.recommendation.f.f31501b;
            unavailableWithUserYearOfBirthChangedTransition$run$1.L$0 = aVar2;
            unavailableWithUserYearOfBirthChangedTransition$run$1.label = 1;
            if (this.f31534a.d(fVar, unavailableWithUserYearOfBirthChangedTransition$run$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = aVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (io.mimi.sdk.core.internal.processing.recommendation.a) unavailableWithUserYearOfBirthChangedTransition$run$1.L$0;
            kotlin.f.b(obj);
        }
        return new io.mimi.sdk.core.internal.processing.recommendation.b(aVar);
    }
}
