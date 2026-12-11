package io.mimi.sdk.testflow.steps.explanation;

import Db.J;
import Db.l0;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class TestExplanationStep$registerViewCallbacks$1$1 extends FunctionReferenceImpl implements p051dc.a {
    public TestExplanationStep$registerViewCallbacks$1$1(Object obj) {
        super(0, obj, c.class, "playNoiseBtnClicked", "playNoiseBtnClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException {
        m653invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m653invoke() throws IllegalAccessException {
        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState;
        c cVar = (c) this.receiver;
        io.mimi.sdk.testflow.shared.f fVar = cVar.w;
        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState2 = (TestExplanationStep$TestExplanationStepState) fVar.f32156b;
        if (c.p(testExplanationStep$TestExplanationStepState2)) {
            testExplanationStep$TestExplanationStepState = c.r(testExplanationStep$TestExplanationStepState2) ? TestExplanationStep$TestExplanationStepState.PLAY_TONE : TestExplanationStep$TestExplanationStepState.PLAY_NONE;
        } else {
            testExplanationStep$TestExplanationStepState = c.r(testExplanationStep$TestExplanationStepState2) ? TestExplanationStep$TestExplanationStepState.PLAY_BOTH : TestExplanationStep$TestExplanationStepState.PLAY_NOISE;
        }
        fVar.b(testExplanationStep$TestExplanationStepState);
        Ib.a aVar = cVar.f32257p;
        boolean zP = c.p(testExplanationStep$TestExplanationStepState);
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new J(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.N(new Pair(ViewProps.ENABLED, Boolean.valueOf(zP))), aVar.f2764a))), null);
    }
}
