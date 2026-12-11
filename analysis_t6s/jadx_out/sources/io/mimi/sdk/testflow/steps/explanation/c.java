package io.mimi.sdk.testflow.steps.explanation;

import B4.C0165e;
import Db.H;
import Db.l0;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.AbstractC0960s;
import com.ugreen.iot.R;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.shared.o;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Hb.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ y[] f32252A = {k.f33897a.h(new PropertyReference1Impl(c.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.mimi.sdk.testflow.hte.c f32253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final io.mimi.sdk.testflow.flowfactory.f f32254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ib.a f32255n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.a f32256o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.a f32257p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.a f32258q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ib.b f32259r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ib.b f32260s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final InterfaceC1944d f32261t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public io.mimi.sdk.testflow.shared.interruption.a f32262u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f32263v;
    public final io.mimi.sdk.testflow.shared.f w;
    public final Lazy x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public io.mimi.sdk.testflow.shared.interruption.monitor.f f32264y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TestExplanationContentSection f32265z;

    public c(TestFlowActivity testFlowActivity, io.mimi.sdk.testflow.hte.c cVar, io.mimi.sdk.testflow.flowfactory.f fVar, Ib.a aVar, Ib.a aVar2, Ib.a aVar3, Ib.a aVar4, Ib.b bVar, Ib.b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_noise_explainer_mt_message);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        kotlin.jvm.internal.h.f(string2, "ctx.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_noise_explainer_mt_header);
        kotlin.jvm.internal.h.f(string3, "ctx.getString(R.string.m…oise_explainer_mt_header)");
        String string4 = testFlowActivity.getString(R.string.mimi_flow_setup_action_done);
        kotlin.jvm.internal.h.f(string4, "ctx.getString(R.string.m…i_flow_setup_action_done)");
        n nVar = new n(qVar, string3, string4, 24);
        kotlin.jvm.internal.h.f(string, "getString(R.string.mimi_…ise_explainer_mt_message)");
        super(new Hb.b(nVar, string));
        this.f32253l = cVar;
        this.f32254m = fVar;
        this.f32255n = aVar;
        this.f32256o = aVar2;
        this.f32257p = aVar3;
        this.f32258q = aVar4;
        this.f32259r = bVar;
        this.f32260s = bVar2;
        this.f32261t = k.f33897a.b(TestExplanationContentSection.class);
        p031c5.e eVar = Qa.b.f4319b;
        this.w = new io.mimi.sdk.testflow.shared.f(TestExplanationStep$TestExplanationStepState.PLAY_NONE);
        this.x = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$interruptionListener$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.testflow.shared.n invoke() {
                return new io.mimi.sdk.testflow.shared.n(TestExplanationStep$TestExplanationStepState.INTERRUPTION, this.this$0.w);
            }
        });
    }

    public static boolean p(TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState) {
        return p.c0(testExplanationStep$TestExplanationStepState, new TestExplanationStep$TestExplanationStepState[]{TestExplanationStep$TestExplanationStepState.PLAY_NOISE, TestExplanationStep$TestExplanationStepState.PLAY_BOTH});
    }

    public static boolean r(TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState) {
        return p.c0(testExplanationStep$TestExplanationStepState, new TestExplanationStep$TestExplanationStepState[]{TestExplanationStep$TestExplanationStepState.PLAY_TONE, TestExplanationStep$TestExplanationStepState.PLAY_BOTH});
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32261t;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        io.mimi.sdk.testflow.shared.f fVar;
        super.h(activity, aVar, aVar2, aVar3);
        kotlin.jvm.internal.h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.explanation.TestExplanationContentSection");
        TestExplanationContentSection testExplanationContentSection = (TestExplanationContentSection) aVar2;
        this.f32265z = testExplanationContentSection;
        View viewB = testExplanationContentSection.b();
        int i3 = R.id.playNoiseButton;
        Button button = (Button) p095h3.d.t(R.id.playNoiseButton, viewB);
        if (button != null) {
            i3 = R.id.playNoiseDesc;
            TextView textView = (TextView) p095h3.d.t(R.id.playNoiseDesc, viewB);
            if (textView != null) {
                i3 = R.id.playToneDesc;
                TextView textView2 = (TextView) p095h3.d.t(R.id.playToneDesc, viewB);
                if (textView2 != null) {
                    i3 = R.id.playToneSwitch;
                    SwitchCompat switchCompat = (SwitchCompat) p095h3.d.t(R.id.playToneSwitch, viewB);
                    if (switchCompat != null) {
                        testExplanationContentSection.c = new Eb.f((ViewGroup) viewB, (View) button, (View) textView, (View) textView2, (View) switchCompat, 0);
                        TestScriptType testScriptType = TestScriptType.TONE_NOISE_ADJUST;
                        EarSideType earSideType = EarSideType.BOTH;
                        io.mimi.sdk.testflow.hte.c cVar = this.f32253l;
                        cVar.j((M) activity, testScriptType, earSideType);
                        cVar.g(TestExplanationStep$ToneNoiseAdjustmentInteractionMode.NONE);
                        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState = TestExplanationStep$TestExplanationStepState.PLAY_NONE;
                        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState2 = TestExplanationStep$TestExplanationStepState.PLAY_TONE;
                        o oVar = new o(testExplanationStep$TestExplanationStepState, testExplanationStep$TestExplanationStepState2, true);
                        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState3 = TestExplanationStep$TestExplanationStepState.PLAY_NOISE;
                        o oVar2 = new o(testExplanationStep$TestExplanationStepState, testExplanationStep$TestExplanationStepState3, true);
                        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState4 = TestExplanationStep$TestExplanationStepState.PLAY_BOTH;
                        o oVar3 = new o(testExplanationStep$TestExplanationStepState2, testExplanationStep$TestExplanationStepState4, true);
                        o oVar4 = new o(testExplanationStep$TestExplanationStepState3, testExplanationStep$TestExplanationStepState4, true);
                        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState5 = TestExplanationStep$TestExplanationStepState.INTERRUPTION;
                        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, new o(testExplanationStep$TestExplanationStepState, testExplanationStep$TestExplanationStepState5, true), new o(testExplanationStep$TestExplanationStepState2, testExplanationStep$TestExplanationStepState5, true), new o(testExplanationStep$TestExplanationStepState3, testExplanationStep$TestExplanationStepState5, true), new o(testExplanationStep$TestExplanationStepState4, testExplanationStep$TestExplanationStepState5, true)};
                        int i10 = 0;
                        while (true) {
                            fVar = this.w;
                            if (i10 >= 8) {
                                break;
                            }
                            fVar.a(oVarArr[i10]);
                            i10++;
                        }
                        fVar.f32157d = new TestExplanationStep$onCreate$1(this);
                        TestExplanationContentSection testExplanationContentSection2 = this.f32265z;
                        if (testExplanationContentSection2 == null) {
                            kotlin.jvm.internal.h.n("contentSection");
                            throw null;
                        }
                        TestExplanationStep$registerViewCallbacks$1$1 testExplanationStep$registerViewCallbacks$1$1 = new TestExplanationStep$registerViewCallbacks$1$1(this);
                        Eb.f fVar2 = testExplanationContentSection2.c;
                        if (fVar2 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((Button) fVar2.c).setOnClickListener(new a(testExplanationStep$registerViewCallbacks$1$1, 0));
                        TestExplanationStep$registerViewCallbacks$1$2 testExplanationStep$registerViewCallbacks$1$2 = new TestExplanationStep$registerViewCallbacks$1$2(this);
                        Eb.f fVar3 = testExplanationContentSection2.c;
                        if (fVar3 != null) {
                            ((SwitchCompat) fVar3.f1382f).setOnClickListener(new a(testExplanationStep$registerViewCallbacks$1$2, 1));
                            return;
                        } else {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void i() {
        super.i();
        this.f32253l.shutdown();
        io.mimi.sdk.testflow.shared.f fVar = this.w;
        fVar.f32156b = fVar.f32155a;
        fVar.c.clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$onFragmentCreated$bottomDialog$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$onFragmentCreated$bottomDialog$1$2, kotlin.jvm.internal.Lambda] */
    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        M mRequireActivity = stepFragment.requireActivity();
        kotlin.jvm.internal.h.f(mRequireActivity, "fragment.requireActivity()");
        Integer num = this.f32254m.f32072e;
        if (num == null) {
            throw new IllegalArgumentException("desiredVolume has not been defined");
        }
        this.f32264y = new io.mimi.sdk.testflow.shared.interruption.monitor.f(num.intValue(), new io.mimi.sdk.testflow.util.k(mRequireActivity));
        Context applicationContext = mRequireActivity.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "activity.applicationContext");
        io.mimi.sdk.testflow.shared.interruption.monitor.b bVar = new io.mimi.sdk.testflow.shared.interruption.monitor.b(new io.mimi.sdk.testflow.util.f(applicationContext));
        io.mimi.sdk.testflow.shared.interruption.monitor.f fVar = this.f32264y;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("phoneVolumeChangeMonitor");
            throw null;
        }
        io.mimi.sdk.testflow.shared.interruption.h hVar = new io.mimi.sdk.testflow.shared.interruption.h(this, bVar, fVar);
        this.f32263v = new h(new C0165e(hVar, 4), new G1.b(hVar, 5), new Ac.e(hVar, 8));
        io.mimi.sdk.testflow.shared.e eVar = new io.mimi.sdk.testflow.shared.e(mRequireActivity);
        eVar.j = new Function1() { // from class: io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$onFragmentCreated$bottomDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                kotlin.jvm.internal.h.g(it, "it");
                this.this$0.f32259r.a(it);
            }
        };
        eVar.k = new Function1() { // from class: io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$onFragmentCreated$bottomDialog$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                kotlin.jvm.internal.h.g(it, "it");
                this.this$0.f32260s.a(it);
            }
        };
        AbstractC0960s lifecycle = stepFragment.getLifecycle();
        kotlin.jvm.internal.h.f(lifecycle, "fragment.lifecycle");
        io.mimi.sdk.testflow.shared.interruption.a aVar = new io.mimi.sdk.testflow.shared.interruption.a(A.g(lifecycle), eVar, new Function1() { // from class: io.mimi.sdk.testflow.steps.explanation.TestExplanationStep$onFragmentCreated$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((io.mimi.sdk.testflow.shared.interruption.k) obj);
                return m.f33901a;
            }

            public final void invoke(io.mimi.sdk.testflow.shared.interruption.k it) {
                kotlin.jvm.internal.h.g(it, "it");
                h hVar2 = this.this$0.f32263v;
                if (hVar2 != null) {
                    ((io.mimi.sdk.testflow.shared.interruption.h) hVar2.f32270a.f161b).d(it.getClass());
                } else {
                    kotlin.jvm.internal.h.n("viewModel");
                    throw null;
                }
            }
        });
        this.f32262u = aVar;
        h hVar2 = this.f32263v;
        if (hVar2 == null) {
            kotlin.jvm.internal.h.n("viewModel");
            throw null;
        }
        io.mimi.sdk.testflow.shared.interruption.e eVar2 = new io.mimi.sdk.testflow.shared.interruption.e(hVar2, aVar);
        AbstractC0960s lifecycle2 = stepFragment.getLifecycle();
        kotlin.jvm.internal.h.f(lifecycle2, "fragment.lifecycle");
        lifecycle2.a(eVar2);
        D.A(this, null, null, new TestExplanationStep$onFragmentCreated$3(stepFragment, this, null), 3);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void m() {
        q();
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        Ib.a aVar = this.f32255n;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new H(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar.f2764a))), null);
        io.mimi.sdk.testflow.shared.f fVar = this.w;
        s((TestExplanationStep$TestExplanationStepState) fVar.f32156b);
        TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState = (TestExplanationStep$TestExplanationStepState) fVar.f32156b;
        if (r(testExplanationStep$TestExplanationStepState) || p(testExplanationStep$TestExplanationStepState)) {
            D.A(this, null, null, new TestExplanationStep$startHte$1(this, null), 3);
        }
    }

    public final void q() {
        io.mimi.sdk.testflow.shared.interruption.monitor.f fVar = this.f32264y;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("phoneVolumeChangeMonitor");
            throw null;
        }
        fVar.f32193b.c();
        Object objF = this.f32253l.f();
        if (Result.m714isFailureimpl(objF)) {
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(this, f32252A[0]).f4320a, 5, "Failed to stop HTE - e: " + Result.m711exceptionOrNullimpl(objF), null);
        }
    }

    public final void s(TestExplanationStep$TestExplanationStepState testExplanationStep$TestExplanationStepState) {
        TestExplanationContentSection testExplanationContentSection = this.f32265z;
        if (testExplanationContentSection == null) {
            kotlin.jvm.internal.h.n("contentSection");
            throw null;
        }
        View view = testExplanationContentSection.f32602a;
        boolean zP = p(testExplanationStep$TestExplanationStepState);
        boolean zR = r(testExplanationStep$TestExplanationStepState);
        Eb.f fVar = testExplanationContentSection.c;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        Button button = (Button) fVar.c;
        if (zP) {
            String string = view.getContext().getString(R.string.mimi_generic_pause);
            kotlin.jvm.internal.h.f(string, "view.context.getString(res)");
            button.setText(string);
            button.setCompoundDrawablesWithIntrinsicBounds(R.drawable.mimi_ic_baseline_pause_24_px, 0, 0, 0);
        } else {
            String string2 = view.getContext().getString(R.string.mimi_generic_play);
            kotlin.jvm.internal.h.f(string2, "view.context.getString(res)");
            button.setText(string2);
            button.setCompoundDrawablesWithIntrinsicBounds(R.drawable.mimi_ic_baseline_play_arrow_24_px, 0, 0, 0);
        }
        ((SwitchCompat) fVar.f1382f).setChecked(zR);
    }
}
