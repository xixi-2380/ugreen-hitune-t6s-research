package io.mimi.sdk.core.internal.processing.recommendation.transition;

import io.mimi.sdk.core.internal.processing.recommendation.m;
import io.mimi.sdk.core.internal.processing.recommendation.o;
import io.mimi.sdk.core.internal.processing.recommendation.p;
import io.mimi.sdk.core.internal.processing.recommendation.q;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.a f31531b;

    public /* synthetic */ e(io.mimi.sdk.core.internal.processing.recommendation.transition.usecase.a aVar, int i3) {
        this.f31530a = i3;
        this.f31531b = aVar;
    }

    @Override // io.mimi.sdk.core.internal.processing.recommendation.transition.f
    public final Object a(io.mimi.sdk.core.internal.processing.recommendation.e eVar, q qVar, Continuation continuation) {
        switch (this.f31530a) {
            case 0:
                return this.f31531b.a(io.mimi.sdk.core.internal.processing.recommendation.c.a((io.mimi.sdk.core.internal.processing.recommendation.c) eVar, null, null, ((m) qVar).f31519a, 3), (ContinuationImpl) continuation);
            case 1:
                return this.f31531b.a(io.mimi.sdk.core.internal.processing.recommendation.c.a((io.mimi.sdk.core.internal.processing.recommendation.c) eVar, null, ((o) qVar).f31521a, null, 5), (ContinuationImpl) continuation);
            default:
                return this.f31531b.a(io.mimi.sdk.core.internal.processing.recommendation.c.a((io.mimi.sdk.core.internal.processing.recommendation.c) eVar, ((p) qVar).f31522a, null, null, 6), (ContinuationImpl) continuation);
        }
    }
}
