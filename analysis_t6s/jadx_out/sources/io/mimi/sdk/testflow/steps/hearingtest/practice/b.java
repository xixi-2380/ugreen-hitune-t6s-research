package io.mimi.sdk.testflow.steps.hearingtest.practice;

import Db.A;
import Db.C0181i;
import Db.C0184l;
import Db.C0185m;
import Db.C0186n;
import Db.l0;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.squareup.moshi.z;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.core.j;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.flowfactory.i;
import io.mimi.sdk.testflow.hte.c;
import io.mimi.sdk.testflow.steps.hearingtest.HteStepState;
import io.mimi.sdk.testflow.util.l;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.widget.StyledTextView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends io.mimi.sdk.testflow.steps.hearingtest.b {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ y[] f32306T = {k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Ib.a f32307L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Ib.a f32308M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Ib.a f32309N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final Ib.a f32310O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Ib.a f32311P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final InterfaceC1944d f32312Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public PracticeContentSection f32313R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final l f32314S;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(TestFlowActivity testFlowActivity, TestType testType, Boolean bool, p051dc.a aVar, p289y3.a aVar2, c cVar, MutableInterruptionData mutableInterruptionData, Ib.a aVar3, Ib.a aVar4, Ib.a aVar5, Ib.a aVar6, Ib.a aVar7, Ib.a aVar8, Ib.b bVar, Ib.b bVar2, Ib.b bVar3) {
        TestScriptType testScriptType;
        h.g(testType, "testType");
        int i3 = a.f32304a[testType.ordinal()];
        if (i3 == 1) {
            testScriptType = TestScriptType.MT_PRACTICE;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            testScriptType = TestScriptType.PTT_PRACTICE;
        }
        TestScriptType testScriptType2 = testScriptType;
        EarSideType earSideType = EarSideType.BOTH;
        String string = testFlowActivity.getString(R.string.mimi_flow_practice_title);
        h.f(string, "ctx.getString(R.string.mimi_flow_practice_title)");
        super(testScriptType2, earSideType, bool, aVar, aVar2, cVar, mutableInterruptionData, new q(string, 4), aVar3, bVar, bVar2, bVar3);
        this.f32307L = aVar4;
        this.f32308M = aVar5;
        this.f32309N = aVar6;
        this.f32310O = aVar7;
        this.f32311P = aVar8;
        e eVar = Qa.b.f4319b;
        this.f32312Q = k.f33897a.b(PracticeContentSection.class);
        this.f32314S = new l(this);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final Object E(HteStepState hteStepState, HteStepState hteStepState2, Continuation continuation) throws IllegalAccessException {
        e eVar = Qa.b.f4319b;
        e.t(e.y(this, f32306T[0]).f4320a, 3, "updateUiForState: " + hteStepState + " -> " + hteStepState2, null);
        int[] iArr = a.f32305b;
        if (iArr[hteStepState.ordinal()] == 2) {
            PracticeContentSection practiceContentSection = this.f32313R;
            if (practiceContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            Eb.c cVar = practiceContentSection.f32301e;
            if (cVar == null) {
                h.n("practiceTestButtonProgressBinding");
                throw null;
            }
            ((Button) cVar.c).setText(R.string.mimi_flow_practice_button_normal);
        } else {
            z zVar = j.f31635a;
        }
        int i3 = iArr[hteStepState2.ordinal()];
        m mVar = m.f33901a;
        l lVar = this.f32314S;
        switch (i3) {
            case 1:
                if (hteStepState == HteStepState.INTERRUPTION_PAUSED) {
                    D();
                }
            case 2:
                PracticeContentSection practiceContentSection2 = this.f32313R;
                if (practiceContentSection2 == null) {
                    h.n("contentSection");
                    throw null;
                }
                Eb.c cVar2 = practiceContentSection2.f32300d;
                if (cVar2 == null) {
                    h.n("practiceRoundTitleBinding");
                    throw null;
                }
                ((StyledTextView) cVar2.c).setText(R.string.mimi_flow_practice_feedback_start);
                PracticeContentSection practiceContentSection3 = this.f32313R;
                if (practiceContentSection3 == null) {
                    h.n("contentSection");
                    throw null;
                }
                practiceContentSection3.c(true);
                PracticeContentSection practiceContentSection4 = this.f32313R;
                if (practiceContentSection4 == null) {
                    h.n("contentSection");
                    throw null;
                }
                Eb.c cVar3 = practiceContentSection4.f32301e;
                if (cVar3 != null) {
                    ((Button) cVar3.c).setText(R.string.mimi_flow_practice_button_start);
                    return mVar;
                }
                h.n("practiceTestButtonProgressBinding");
                throw null;
            case 3:
                PracticeContentSection practiceContentSection5 = this.f32313R;
                if (practiceContentSection5 == null) {
                    h.n("contentSection");
                    throw null;
                }
                Eb.c cVar4 = practiceContentSection5.f32300d;
                if (cVar4 != null) {
                    ((StyledTextView) cVar4.c).setText(R.string.mimi_flow_practice_feedback_interacting);
                    return mVar;
                }
                h.n("practiceRoundTitleBinding");
                throw null;
            case 4:
                PracticeContentSection practiceContentSection6 = this.f32313R;
                if (practiceContentSection6 == null) {
                    h.n("contentSection");
                    throw null;
                }
                Eb.c cVar5 = practiceContentSection6.f32300d;
                if (cVar5 == null) {
                    h.n("practiceRoundTitleBinding");
                    throw null;
                }
                ((StyledTextView) cVar5.c).setText(R.string.mimi_flow_practice_feedback_instructions);
                PracticeContentSection practiceContentSection7 = this.f32313R;
                if (practiceContentSection7 == null) {
                    h.n("contentSection");
                    throw null;
                }
                HteStepState hteStepState3 = HteStepState.START_PROMPT;
                practiceContentSection7.c(t.b0(hteStepState3, HteStepState.INTERRUPTION).contains(hteStepState));
                float fI = kotlin.reflect.full.a.H(hteStepState3).contains(hteStepState) ? CropImageView.DEFAULT_ASPECT_RATIO : this.f32288o.i();
                PracticeContentSection practiceContentSection8 = this.f32313R;
                if (practiceContentSection8 != null) {
                    practiceContentSection8.d(fI);
                    return mVar;
                }
                h.n("contentSection");
                throw null;
            case 5:
                lVar.a(new PracticeHteStep$updateUiForState$2(this, null));
                return mVar;
            case 6:
                lVar.a(new PracticeHteStep$updateUiForState$3(this, null));
                return mVar;
            case 7:
                Object objL = lVar.a(new PracticeHteStep$updateUiForState$4(this, null)).l((ContinuationImpl) continuation);
                return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : mVar;
            case 8:
                B(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeHteStep$updateUiForState$5
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException {
                        m657invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m657invoke() throws IllegalAccessException {
                        b bVar = this.this$0;
                        HteStepState hteStepState4 = HteStepState.START_PROMPT;
                        y[] yVarArr = b.f32306T;
                        bVar.C(hteStepState4);
                    }
                });
                return mVar;
            default:
                z zVar2 = j.f31635a;
                return mVar;
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32312Q;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final int g() {
        return R.menu.mimi_practice_menu;
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b, Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) throws Exception {
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeContentSection");
        this.f32313R = (PracticeContentSection) aVar2;
        super.h(activity, aVar, aVar2, aVar3);
        Ib.a aVar4 = this.f32311P;
        aVar4.getClass();
        ((d) aVar4.f2765b).a(new A(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar4.f2764a))), null);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b, io.mimi.sdk.ux.flow.p
    public final void o() throws Throwable {
        super.o();
        if (a.f32305b[((HteStepState) s().f32156b).ordinal()] == 1) {
            D();
        } else {
            z zVar = j.f31635a;
        }
        Ib.a aVar = this.f32307L;
        aVar.getClass();
        C0181i c0181i = new C0181i(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar.f2764a)));
        d dVar = (d) aVar.f2765b;
        dVar.getClass();
        dVar.a(c0181i, c0181i.c);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void u(final Function1 function1) {
        PracticeContentSection practiceContentSection = this.f32313R;
        if (practiceContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        Function1 function2 = new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeHteStep$initContentView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException {
                invoke(((Boolean) obj).booleanValue());
                return m.f33901a;
            }

            public final void invoke(boolean z10) throws IllegalAccessException {
                if (this.this$0.s().f32156b != HteStepState.START_PROMPT || z10) {
                    function1.invoke(Boolean.valueOf(z10));
                    return;
                }
                Ib.a aVar = this.this$0.f32308M;
                aVar.getClass();
                ((d) aVar.f2765b).a(new C0186n(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
                this.this$0.C(HteStepState.BUTTON_RELEASED);
            }
        };
        View viewB = practiceContentSection.b();
        int i3 = R.id.statusImageView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.statusImageView, viewB);
        if (lottieAnimationView != null) {
            i3 = R.id.statusTextView;
            StyledTextView styledTextView = (StyledTextView) p095h3.d.t(R.id.statusTextView, viewB);
            if (styledTextView != null) {
                i3 = R.id.statusView;
                LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.statusView, viewB);
                if (linearLayout != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewB;
                    practiceContentSection.c = new Eb.a(constraintLayout, lottieAnimationView, styledTextView, linearLayout, 1);
                    int i10 = R.id._guidelineTop;
                    if (((Guideline) p095h3.d.t(R.id._guidelineTop, constraintLayout)) != null) {
                        i10 = R.id.instructionTextView;
                        StyledTextView styledTextView2 = (StyledTextView) p095h3.d.t(R.id.instructionTextView, constraintLayout);
                        if (styledTextView2 != null) {
                            practiceContentSection.f32300d = new Eb.c(constraintLayout, styledTextView2, 2);
                            Eb.a aVar = practiceContentSection.c;
                            if (aVar == null) {
                                h.n("binding");
                                throw null;
                            }
                            Eb.c cVarB = Eb.c.b((ConstraintLayout) aVar.f1354b);
                            practiceContentSection.f32301e = cVarB;
                            practiceContentSection.f32302f = Eb.c.a(cVarB.f1361b);
                            Eb.c cVar = practiceContentSection.f32301e;
                            if (cVar == null) {
                                h.n("practiceTestButtonProgressBinding");
                                throw null;
                            }
                            ((Button) cVar.c).setOnTouchListener(new p085g5.h(function2, 1));
                            Eb.a aVar2 = practiceContentSection.c;
                            if (aVar2 == null) {
                                h.n("binding");
                                throw null;
                            }
                            ((StyledTextView) aVar2.f1355d).setText(R.string.mimi_flow_practice_feedback_tooshort);
                            ((LinearLayout) aVar2.f1356e).setVisibility(8);
                            return;
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(constraintLayout.getResources().getResourceName(i10)));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void x() throws IllegalAccessException {
        Ib.a aVar = this.f32310O;
        aVar.getClass();
        ((d) aVar.f2765b).a(new C0185m(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
        C(HteStepState.HTE_FAILURE);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void y(int i3) {
        if (i3 == R.id.menuActionSkipPractice) {
            Ib.a aVar = this.f32309N;
            aVar.getClass();
            ((d) aVar.f2765b).a(new C0184l(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
            d().j(new io.mimi.sdk.ux.flow.j(i.c.f32068b));
        }
    }
}
