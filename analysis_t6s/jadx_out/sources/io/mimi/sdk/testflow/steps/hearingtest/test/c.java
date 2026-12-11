package io.mimi.sdk.testflow.steps.hearingtest.test;

import Db.C0187o;
import Db.C0188p;
import Db.C0189q;
import Db.C0190s;
import Db.C0191t;
import Db.C0192u;
import Db.l0;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import com.squareup.moshi.z;
import com.ugreen.iot.R;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.core.j;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.flowfactory.f;
import io.mimi.sdk.testflow.flowfactory.i;
import io.mimi.sdk.testflow.shared.MenuOption;
import io.mimi.sdk.testflow.steps.hearingtest.HteStepState;
import io.mimi.sdk.ux.flow.q;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;
import org.json.JSONObject;
import p031c5.e;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends io.mimi.sdk.testflow.steps.hearingtest.b {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ y[] f32321Z = {k.f33897a.h(new PropertyReference1Impl(c.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final f f32322L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final io.mimi.sdk.testflow.hte.c f32323M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Ib.a f32324N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final Ib.a f32325O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Ib.a f32326P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Ib.a f32327Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final Ib.a f32328R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final Ib.a f32329S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Ib.a f32330T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final InterfaceC1944d f32331U;
    public TestContentSection V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final EarSideType f32332W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final boolean f32333X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public x0 f32334Y;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(TestFlowActivity testFlowActivity, TestType testType, io.mimi.sdk.testflow.flowfactory.c cVar, f fVar, Boolean bool, p051dc.a aVar, p289y3.a aVar2, io.mimi.sdk.testflow.hte.c cVar2, MutableInterruptionData mutableInterruptionData, Ib.a aVar3, Ib.b bVar, Ib.b bVar2, Ib.b bVar3, Ib.a aVar4, Ib.a aVar5, Ib.a aVar6, Ib.a aVar7, Ib.a aVar8, Ib.a aVar9, Ib.a aVar10) {
        TestScriptType testScriptType;
        h.g(testType, "testType");
        int i3 = b.f32319a[testType.ordinal()];
        if (i3 == 1) {
            testScriptType = TestScriptType.MT;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            testScriptType = TestScriptType.PTT_6_OCT;
        }
        TestScriptType testScriptType2 = testScriptType;
        EarSideType earSideType = cVar.f32064a;
        String string = testFlowActivity.getString(R.string.mimi_flow_test_title);
        h.f(string, "ctx.getString(R.string.mimi_flow_test_title)");
        super(testScriptType2, earSideType, bool, aVar, aVar2, cVar2, mutableInterruptionData, new q(string, 6), aVar3, bVar, bVar2, bVar3);
        this.f32322L = fVar;
        this.f32323M = cVar2;
        this.f32324N = aVar4;
        this.f32325O = aVar5;
        this.f32326P = aVar6;
        this.f32327Q = aVar7;
        this.f32328R = aVar8;
        this.f32329S = aVar9;
        this.f32330T = aVar10;
        e eVar = Qa.b.f4319b;
        this.f32331U = k.f33897a.b(TestContentSection.class);
        this.f32332W = cVar.f32064a;
        this.f32333X = cVar.f32065b;
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final Object E(HteStepState hteStepState, HteStepState hteStepState2, Continuation continuation) {
        int[] iArr = b.f32320b;
        int i3 = iArr[hteStepState2.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            x0 x0Var = this.f32334Y;
            if (x0Var != null) {
                x0Var.a(null);
            }
        } else {
            z zVar = j.f31635a;
        }
        int i10 = iArr[hteStepState2.ordinal()];
        m mVar = m.f33901a;
        if (i10 == 2) {
            G();
            return mVar;
        }
        if (i10 == 4) {
            B(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$updateUiForState$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m664invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m664invoke() {
                    final c cVar = this.this$0;
                    y[] yVarArr = c.f32321Z;
                    cVar.getClass();
                    List list = i.f32075a;
                    Pair pair = new Pair(i.b(cVar.f32332W), new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$restartTest$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final HearingTest.TestRun invoke() {
                            c cVar2 = cVar;
                            return (HearingTest.TestRun) cVar2.f32322L.c.remove(cVar2.f32332W);
                        }
                    });
                    io.mimi.sdk.ux.flow.k kVar = (io.mimi.sdk.ux.flow.k) pair.component1();
                    ((p051dc.a) pair.component2()).invoke();
                    cVar.d().j(kVar);
                }
            });
            return mVar;
        }
        if (i10 != 5) {
            if (i10 != 6) {
                z zVar2 = j.f31635a;
                return mVar;
            }
            Object objM = D.m(600L, continuation);
            return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : mVar;
        }
        x0 x0Var2 = this.f32334Y;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        this.f32334Y = D.A(this, null, null, new TestHteStep$startInitialCountdown$1(this, null), 3);
        return mVar;
    }

    public final int F() {
        return this.f32333X ? 1 : 2;
    }

    public final void G() {
        io.mimi.sdk.testflow.shared.e eVar = this.f32295v;
        if (eVar != null) {
            eVar.j(new Function1() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$showPauseMenuDialog$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((MenuOption) obj);
                    return m.f33901a;
                }

                public final void invoke(final MenuOption selectedItem) {
                    Triple triple;
                    h.g(selectedItem, "selectedItem");
                    final c cVar = this.this$0;
                    p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$showPauseMenuDialog$1$action$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m663invoke();
                            return m.f33901a;
                        }

                        /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
                        /* JADX WARN: Code duplicated, block: B:29:0x0104  */
                        /* JADX WARN: Code duplicated, block: B:31:0x0110  */
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m663invoke() {
                            Pair pair;
                            Pair pair2;
                            io.mimi.sdk.ux.flow.k kVar;
                            io.mimi.sdk.testflow.shared.e eVar2;
                            Object objB;
                            final c cVar2 = cVar;
                            MenuOption menuOption = selectedItem;
                            EarSideType earSideType = cVar2.f32332W;
                            int i3 = b.c[menuOption.ordinal()];
                            if (i3 == 1) {
                                pair = new Pair(new io.mimi.sdk.ux.flow.j(i.f32076b), new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$onPauseMenuItemSelected$1
                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m660invoke() {
                                    }

                                    @Override // p051dc.a
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m660invoke();
                                        return m.f33901a;
                                    }
                                });
                            } else {
                                if (i3 != 2) {
                                    if (i3 == 3) {
                                        Ib.a aVar2 = cVar2.f32326P;
                                        int iF = cVar2.F();
                                        aVar2.getClass();
                                        h.g(earSideType, "earSideType");
                                        ((d) aVar2.f2765b).a(new C0191t(l0.e(l0.a(l0.b(l0.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), iF)), earSideType), aVar2.f2764a)), null);
                                        if (cVar2.f32333X) {
                                            List list = i.f32075a;
                                            objB = i.b(io.mimi.sdk.testflow.util.d.b(earSideType));
                                        } else {
                                            objB = io.mimi.sdk.ux.flow.i.f32578a;
                                        }
                                        pair = new Pair(objB, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$onPauseMenuItemSelected$3
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public final HearingTest.TestRun invoke() {
                                                c cVar3 = cVar2;
                                                return (HearingTest.TestRun) cVar3.f32322L.c.remove(cVar3.f32332W);
                                            }
                                        });
                                    } else if (i3 == 4) {
                                        pair2 = new Pair(null, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$onPauseMenuItemSelected$4
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m661invoke();
                                                return m.f33901a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m661invoke() {
                                                c cVar3 = cVar2;
                                                y[] yVarArr = c.f32321Z;
                                                cVar3.c().finish();
                                            }
                                        });
                                    } else {
                                        if (i3 != 5) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Ib.a aVar3 = cVar2.f32330T;
                                        int iF2 = cVar2.F();
                                        aVar3.getClass();
                                        h.g(earSideType, "earSideType");
                                        ((d) aVar3.f2765b).a(new C0190s(l0.e(l0.a(l0.b(l0.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), iF2)), earSideType), aVar3.f2764a)), null);
                                        pair2 = new Pair(null, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$onPauseMenuItemSelected$5
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException {
                                                m662invoke();
                                                return m.f33901a;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m662invoke() throws IllegalAccessException {
                                                c cVar3 = cVar2;
                                                y[] yVarArr = c.f32321Z;
                                                cVar3.D();
                                            }
                                        });
                                    }
                                    kVar = (io.mimi.sdk.ux.flow.k) pair2.component1();
                                    ((p051dc.a) pair2.component2()).invoke();
                                    if (kVar != null) {
                                        cVar2.d().j(kVar);
                                    }
                                    eVar2 = cVar2.f32295v;
                                    if (eVar2 != null) {
                                        ((io.mimi.sdk.ux.widget.c) eVar2.f32129e.getValue()).dismiss();
                                    } else {
                                        h.n("bottomDialogManager");
                                        throw null;
                                    }
                                }
                                cVar2.f32328R.b(cVar2.F(), earSideType);
                                pair = new Pair(i.b(earSideType), new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.TestHteStep$onPauseMenuItemSelected$2
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final HearingTest.TestRun invoke() {
                                        c cVar3 = cVar2;
                                        return (HearingTest.TestRun) cVar3.f32322L.c.remove(cVar3.f32332W);
                                    }
                                });
                            }
                            pair2 = pair;
                            kVar = (io.mimi.sdk.ux.flow.k) pair2.component1();
                            ((p051dc.a) pair2.component2()).invoke();
                            if (kVar != null) {
                                cVar2.d().j(kVar);
                            }
                            eVar2 = cVar2.f32295v;
                            if (eVar2 != null) {
                                ((io.mimi.sdk.ux.widget.c) eVar2.f32129e.getValue()).dismiss();
                            } else {
                                h.n("bottomDialogManager");
                                throw null;
                            }
                        }
                    };
                    c cVar2 = this.this$0;
                    y[] yVarArr = c.f32321Z;
                    Activity activityC = cVar2.c();
                    Integer numValueOf = Integer.valueOf(R.string.mimi_interruption_pause_option_confirmation_single_ear_message);
                    Integer numValueOf2 = Integer.valueOf(R.string.mimi_interruption_pause_option_confirmation_message);
                    int i3 = a.f32318a[selectedItem.ordinal()];
                    m mVar = null;
                    if (i3 == 1) {
                        triple = new Triple(Integer.valueOf(R.string.mimi_interruption_pause_option_practice_confirmation_title), numValueOf2, Integer.valueOf(R.string.mimi_interruption_pause_option_practice_confirmation_action));
                    } else if (i3 == 2) {
                        triple = new Triple(Integer.valueOf(R.string.mimi_interruption_pause_option_skip_confirmation_title), numValueOf, Integer.valueOf(R.string.mimi_interruption_pause_option_skip_confirmation_action));
                    } else if (i3 != 3) {
                        triple = i3 != 4 ? null : new Triple(Integer.valueOf(R.string.mimi_interruption_pause_option_exit_confirmation_title), numValueOf2, Integer.valueOf(R.string.mimi_interruption_pause_option_exit_confirmation_action));
                    } else {
                        triple = new Triple(Integer.valueOf(R.string.mimi_interruption_pause_option_restart_confirmation_title), numValueOf, Integer.valueOf(R.string.mimi_interruption_pause_option_restart_confirmation_action));
                    }
                    DialogInterfaceC1755h dialogInterfaceC1755hP = triple != null ? J.c.P(activityC, ((Number) triple.component1()).intValue(), ((Number) triple.component2()).intValue(), ((Number) triple.component3()).intValue(), 0, aVar, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.test.ConfirmationDialogHelperKt$makeConfirmationDialog$1$1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m658invoke() {
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m658invoke();
                            return m.f33901a;
                        }
                    }, 144) : null;
                    if (dialogInterfaceC1755hP != null) {
                        dialogInterfaceC1755hP.show();
                        mVar = m.f33901a;
                    }
                    if (mVar == null) {
                        aVar.invoke();
                    }
                }
            }, this.f32333X || !this.f32322L.c.isEmpty());
        } else {
            h.n("bottomDialogManager");
            throw null;
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32331U;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final int g() {
        return R.menu.mimi_testflow_menu;
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b, Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) throws Exception {
        String strValueOf;
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.hearingtest.test.TestContentSection");
        this.V = (TestContentSection) aVar2;
        super.h(activity, aVar, aVar2, aVar3);
        EarSideType earSideType = this.f32332W;
        String strA = io.mimi.sdk.testflow.util.d.a(earSideType, (M) activity);
        Locale locale = Locale.getDefault();
        h.f(locale, "getDefault()");
        String lowerCase = strA.toLowerCase(locale);
        h.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        String title = activity.getString(R.string.mimi_flow_test_header, lowerCase);
        h.f(title, "activity.getString(\n    …e.getDefault())\n        )");
        if (title.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            char cCharAt = title.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale locale2 = Locale.getDefault();
                h.f(locale2, "getDefault()");
                strValueOf = F0.a.f0(cCharAt, locale2);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb2.append((Object) strValueOf);
            String strSubstring = title.substring(1);
            h.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb2.append(strSubstring);
            title = sb2.toString();
        }
        TestContentSection testContentSection = this.V;
        if (testContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        h.g(title, "title");
        Eb.b bVar = testContentSection.c;
        if (bVar == null) {
            h.n("headerTitleSubtitleBinding");
            throw null;
        }
        ((TextView) bVar.f1359d).setText(title);
        ((TextView) bVar.c).setText(R.string.mimi_flow_test_mt_instructions);
        TestContentSection testContentSection2 = this.V;
        if (testContentSection2 == null) {
            h.n("contentSection");
            throw null;
        }
        h.f(testContentSection2.f32602a.getContext(), "contentSection.contentView().context");
        D.A(this, null, null, new TestHteStep$pollProgress$1(this, null), 3);
        int iF = F();
        Ib.a aVar4 = this.f32324N;
        aVar4.getClass();
        C0192u c0192u = new C0192u(l0.e(l0.a(l0.b(l0.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), iF)), earSideType), aVar4.f2764a));
        d dVar = (d) aVar4.f2765b;
        dVar.getClass();
        dVar.a(c0192u, c0192u.c);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b, io.mimi.sdk.ux.flow.p
    public final void m() throws IllegalAccessException {
        super.m();
        x0 x0Var = this.f32334Y;
        if (x0Var != null) {
            x0Var.a(null);
        }
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b, io.mimi.sdk.ux.flow.p
    public final void o() throws Throwable {
        super.o();
        if (s().f32156b == HteStepState.USER_PAUSED) {
            G();
        }
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void u(Function1 function1) {
        TestContentSection testContentSection = this.V;
        if (testContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        View viewB = testContentSection.b();
        View viewT = p095h3.d.t(R.id.include_title_subtitle, viewB);
        if (viewT == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(R.id.include_title_subtitle)));
        }
        testContentSection.c = Eb.b.a(viewT);
        Eb.c cVarB = Eb.c.b((ConstraintLayout) viewB);
        testContentSection.f32316d = cVarB;
        testContentSection.f32317e = Eb.c.a(cVarB.f1361b);
        Eb.c cVar = testContentSection.f32316d;
        if (cVar != null) {
            ((Button) cVar.c).setOnTouchListener(new p085g5.h(function1, 1));
        } else {
            h.n("practiceTestBinding");
            throw null;
        }
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void v() {
        super.v();
        int iF = F();
        Ib.a aVar = this.f32325O;
        aVar.getClass();
        EarSideType earSideType = this.f32332W;
        h.g(earSideType, "earSideType");
        ((d) aVar.f2765b).a(new C0188p(l0.e(l0.a(l0.b(l0.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), iF)), earSideType), aVar.f2764a)), null);
        io.mimi.sdk.testflow.hte.c cVar = this.f32323M;
        JSONObject jSONObjectE = cVar.e();
        String version = cVar.getVersion();
        f fVar = this.f32322L;
        fVar.f32069a = version;
        Headphone headphone = fVar.f32070b;
        String id2 = headphone != null ? headphone.getId() : null;
        Boolean bool = Boolean.TRUE;
        Headphone headphone2 = fVar.f32070b;
        HearingTest.TestRun.Metadata metadata = new HearingTest.TestRun.Metadata(new HearingTest.TestRun.Metadata.HeadphoneInfo(id2, bool, headphone2 != null ? headphone2.getConnectionType() : null), Double.valueOf(cVar.c()));
        Map mapC = io.mimi.sdk.testflow.util.d.c(jSONObjectE);
        io.mimi.sdk.testflow.shared.environmentmeter.b bVar = q().f32205l;
        HearingTest.TestRun testRun = new HearingTest.TestRun(null, metadata, mapC, (bVar == null || !bVar.f32140g) ? null : bVar.f32136b.f32151a.f(), 1, null);
        fVar.c.put(earSideType, testRun);
        e eVar = Qa.b.f4319b;
        e.t(e.y(this, f32321Z[0]).f4320a, 3, "Finished Test Run: " + testRun, null);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void x() throws IllegalAccessException {
        int iF = F();
        Ib.a aVar = this.f32327Q;
        aVar.getClass();
        EarSideType earSideType = this.f32332W;
        h.g(earSideType, "earSideType");
        ((d) aVar.f2765b).a(new C0187o(l0.e(l0.a(l0.b(l0.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), iF)), earSideType), aVar.f2764a)), null);
        e eVar = Qa.b.f4319b;
        e.t(e.y(this, f32321Z[0]).f4320a, 5, "Error when trying to start the HTE", null);
        C(HteStepState.HTE_FAILURE);
    }

    @Override // io.mimi.sdk.testflow.steps.hearingtest.b
    public final void y(int i3) throws IllegalAccessException {
        if (i3 == R.id.menuActionPause) {
            C(HteStepState.USER_PAUSED);
            int iF = F();
            Ib.a aVar = this.f32329S;
            aVar.getClass();
            EarSideType earSideType = this.f32332W;
            h.g(earSideType, "earSideType");
            ((d) aVar.f2765b).a(new C0189q(l0.e(l0.a(l0.b(l0.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), iF)), earSideType), aVar.f2764a)), null);
        }
    }
}
