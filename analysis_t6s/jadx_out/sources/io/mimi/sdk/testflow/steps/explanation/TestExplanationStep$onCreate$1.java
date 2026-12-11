package io.mimi.sdk.testflow.steps.explanation;

import io.mimi.sdk.testflow.shared.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class TestExplanationStep$onCreate$1 extends FunctionReferenceImpl implements Function1 {
    public TestExplanationStep$onCreate$1(Object obj) {
        super(1, obj, c.class, "onTransition", "onTransition(Lio/mimi/sdk/testflow/shared/Transition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((p) obj);
        return m.f33901a;
    }

    public final void invoke(p p3) {
        TestExplanationStep$ToneNoiseAdjustmentInteractionMode testExplanationStep$ToneNoiseAdjustmentInteractionMode;
        kotlin.jvm.internal.h.g(p3, "p0");
        c cVar = (c) this.receiver;
        y[] yVarArr = c.f32252A;
        cVar.getClass();
        p031c5.e eVar = Qa.b.f4319b;
        Qa.b bVarY = p031c5.e.y(cVar, c.f32252A[0]);
        StringBuilder sb2 = new StringBuilder("onTransitions: ");
        Object obj = p3.f32224a;
        sb2.append(obj);
        sb2.append("->");
        Object obj2 = p3.f32225b;
        sb2.append(obj2);
        p031c5.e.t(bVarY.f4320a, 3, sb2.toString(), null);
        io.mimi.sdk.testflow.hte.c cVar2 = cVar.f32253l;
        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState = (TestExplanationStep$TestExplanationStepState) obj2;
        int i3 = b.f32251a[testExplanationStep$TestExplanationStepState.ordinal()];
        if (i3 == 1) {
            testExplanationStep$ToneNoiseAdjustmentInteractionMode = TestExplanationStep$ToneNoiseAdjustmentInteractionMode.TONE;
        } else if (i3 != 2) {
            testExplanationStep$ToneNoiseAdjustmentInteractionMode = i3 != 3 ? TestExplanationStep$ToneNoiseAdjustmentInteractionMode.NONE : TestExplanationStep$ToneNoiseAdjustmentInteractionMode.BOTH;
        } else {
            testExplanationStep$ToneNoiseAdjustmentInteractionMode = TestExplanationStep$ToneNoiseAdjustmentInteractionMode.NOISE;
        }
        cVar2.g(testExplanationStep$ToneNoiseAdjustmentInteractionMode);
        boolean z10 = c.r(testExplanationStep$TestExplanationStepState) || c.p(testExplanationStep$TestExplanationStepState);
        if (z10) {
            TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState2 = (TestExplanationStep$TestExplanationStepState) obj;
            if (!c.r(testExplanationStep$TestExplanationStepState2) && !c.p(testExplanationStep$TestExplanationStepState2)) {
                D.A(cVar, null, null, new TestExplanationStep$startHte$1(cVar, null), 3);
            }
        } else if (!z10) {
            cVar.q();
        }
        cVar.s(testExplanationStep$TestExplanationStepState);
    }
}
