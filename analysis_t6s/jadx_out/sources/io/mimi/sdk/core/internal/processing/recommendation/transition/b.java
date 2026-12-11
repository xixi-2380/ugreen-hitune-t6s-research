package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.k;
import io.mimi.sdk.core.internal.processing.recommendation.q;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31527a;

    public b(k kVar) {
        this.f31527a = kVar;
    }

    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    public final /* bridge */ /* synthetic */ Object a(io.mimi.sdk.core.internal.processing.recommendation.e eVar, q qVar, Continuation continuation) {
        return b((io.mimi.sdk.core.internal.processing.recommendation.b) eVar, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(io.mimi.sdk.core.internal.processing.recommendation.b bVar, ContinuationImpl continuationImpl) {
        AvailableWithUserElevatedFromAnonymousByLoginTransition$run$1 availableWithUserElevatedFromAnonymousByLoginTransition$run$1;
        if (continuationImpl instanceof AvailableWithUserElevatedFromAnonymousByLoginTransition$run$1) {
            availableWithUserElevatedFromAnonymousByLoginTransition$run$1 = (AvailableWithUserElevatedFromAnonymousByLoginTransition$run$1) continuationImpl;
            int i3 = availableWithUserElevatedFromAnonymousByLoginTransition$run$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                availableWithUserElevatedFromAnonymousByLoginTransition$run$1.label = i3 - Integer.MIN_VALUE;
            } else {
                availableWithUserElevatedFromAnonymousByLoginTransition$run$1 = new AvailableWithUserElevatedFromAnonymousByLoginTransition$run$1(this, continuationImpl);
            }
        } else {
            availableWithUserElevatedFromAnonymousByLoginTransition$run$1 = new AvailableWithUserElevatedFromAnonymousByLoginTransition$run$1(this, continuationImpl);
        }
        Object obj = availableWithUserElevatedFromAnonymousByLoginTransition$run$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = availableWithUserElevatedFromAnonymousByLoginTransition$run$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            io.mimi.sdk.core.internal.processing.recommendation.b bVar2 = (io.mimi.sdk.core.internal.processing.recommendation.b) availableWithUserElevatedFromAnonymousByLoginTransition$run$1.L$0;
            kotlin.f.b(obj);
            return bVar2;
        }
        kotlin.f.b(obj);
        io.mimi.sdk.core.internal.processing.recommendation.f fVar = io.mimi.sdk.core.internal.processing.recommendation.f.c;
        availableWithUserElevatedFromAnonymousByLoginTransition$run$1.L$0 = bVar;
        availableWithUserElevatedFromAnonymousByLoginTransition$run$1.label = 1;
        return this.f31527a.d(fVar, availableWithUserElevatedFromAnonymousByLoginTransition$run$1) == coroutineSingletons ? coroutineSingletons : bVar;
    }
}
