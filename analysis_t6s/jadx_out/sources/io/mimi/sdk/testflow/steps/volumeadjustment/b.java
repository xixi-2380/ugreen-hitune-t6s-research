package io.mimi.sdk.testflow.steps.volumeadjustment;

import Db.a0;
import Db.l0;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.flowfactory.f;
import io.mimi.sdk.testflow.hte.c;
import io.mimi.sdk.testflow.shared.InterruptionDialogManager;
import io.mimi.sdk.testflow.shared.ThumbColorableSeekBar;
import io.mimi.sdk.testflow.shared.VolumeAdjustmentSeekBar;
import io.mimi.sdk.testflow.shared.e;
import io.mimi.sdk.testflow.shared.o;
import io.mimi.sdk.ux.flow.ButtonFooterSection;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Hb.a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static boolean f32496F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ButtonFooterSection f32497A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Gb.a f32498B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public e f32499C;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TestFlowActivity f32500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f32501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f32502n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.a f32503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.a f32504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.a f32505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ib.a f32506r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ib.b f32507s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Ib.b f32508t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final InterfaceC1944d f32509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.f f32510v;
    public final Lazy w;
    public x0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public x0 f32511y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public SetupUserVolumeAdjustmentContentSection f32512z;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final /* synthetic */ y[] f32495E = {k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final p031c5.e f32494D = new p031c5.e();

    public b(TestFlowActivity testFlowActivity, c cVar, f fVar, Ib.a aVar, Ib.a aVar2, Ib.a aVar3, Ib.a aVar4, Ib.b bVar, Ib.b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_volumeadjustment_description);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string2, "ctx.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_setup_volumeadjustment_mt_header);
        h.f(string3, "ctx.getString(\n         …t_mt_header\n            )");
        String string4 = testFlowActivity.getString(R.string.mimi_generic_action_next);
        h.f(string4, "ctx.getString(R.string.mimi_generic_action_next)");
        n nVar = new n(qVar, string3, string4, 24);
        h.f(string, "getString(R.string.mimi_…meadjustment_description)");
        super(new Hb.b(nVar, string));
        this.f32500l = testFlowActivity;
        this.f32501m = cVar;
        this.f32502n = fVar;
        this.f32503o = aVar;
        this.f32504p = aVar2;
        this.f32505q = aVar3;
        this.f32506r = aVar4;
        this.f32507s = bVar;
        this.f32508t = bVar2;
        p031c5.e eVar = Qa.b.f4319b;
        this.f32509u = k.f33897a.b(SetupUserVolumeAdjustmentContentSection.class);
        this.f32510v = new io.mimi.sdk.testflow.shared.f(SetUpUserVolumeAdjustmentStep$VolumeStepState.INITIAL);
        this.w = d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.volumeadjustment.SetUpUserVolumeAdjustmentStep$interruptionListener$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.testflow.shared.n invoke() {
                return new io.mimi.sdk.testflow.shared.n(SetUpUserVolumeAdjustmentStep$VolumeStepState.INTERRUPTION, this.this$0.f32510v);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object p(b bVar, boolean z10, ContinuationImpl continuationImpl) {
        SetUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1 setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1;
        bVar.getClass();
        if (continuationImpl instanceof SetUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1) {
            setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1 = (SetUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1) continuationImpl;
            int i3 = setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.label = i3 - Integer.MIN_VALUE;
            } else {
                setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1 = new SetUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1(bVar, continuationImpl);
            }
        } else {
            setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1 = new SetUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1(bVar, continuationImpl);
        }
        Object obj = setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            long jR = bVar.r();
            setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.L$0 = bVar;
            setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.Z$0 = z10;
            setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.label = 1;
            if (D.m(jR, setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.Z$0;
            bVar = (b) setUpUserVolumeAdjustmentStep$setEnableButtonAfterDelay$1.L$0;
            kotlin.f.b(obj);
        }
        ButtonFooterSection buttonFooterSection = bVar.f32497A;
        if (buttonFooterSection != null) {
            buttonFooterSection.f(z10 ? io.mimi.sdk.ux.flow.view.c.f32604e : io.mimi.sdk.ux.flow.view.b.f32603e);
            return m.f33901a;
        }
        h.n("footerSection");
        throw null;
    }

    public static void t(ThumbColorableSeekBar thumbColorableSeekBar, boolean z10, boolean z11) {
        Context context = thumbColorableSeekBar.getContext();
        h.f(context, "context");
        int iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiSecondaryTintColorNormal, context);
        Context context2 = thumbColorableSeekBar.getContext();
        h.f(context2, "context");
        int iA2 = io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, context2);
        Context context3 = thumbColorableSeekBar.getContext();
        h.f(context3, "context");
        int iA3 = io.mimi.sdk.ux.util.f.a(R.attr.mimiSecondaryTintColorNormal, context3);
        Context context4 = thumbColorableSeekBar.getContext();
        h.f(context4, "context");
        int iA4 = io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, context4);
        if (!z11) {
            thumbColorableSeekBar.setProgressTintList(ColorStateList.valueOf(iA3));
        } else if (z10) {
            thumbColorableSeekBar.setProgressTintList(ColorStateList.valueOf(iA));
            thumbColorableSeekBar.setProgressBackgroundTintList(ColorStateList.valueOf(iA2));
        } else {
            thumbColorableSeekBar.setProgressTintList(ColorStateList.valueOf(iA4));
        }
        thumbColorableSeekBar.setEnabled(z11);
        thumbColorableSeekBar.setAlpha(thumbColorableSeekBar.isEnabled() ? 1.0f : 0.3f);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32509u;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        io.mimi.sdk.testflow.shared.f fVar;
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.volumeadjustment.SetupUserVolumeAdjustmentContentSection");
        this.f32512z = (SetupUserVolumeAdjustmentContentSection) aVar2;
        h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.ButtonFooterSection");
        this.f32497A = (ButtonFooterSection) aVar3;
        TestScriptType testScriptType = TestScriptType.VOLUME_ADJUST;
        EarSideType earSideType = EarSideType.BOTH;
        this.f32501m.j((M) activity, testScriptType, earSideType);
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState = SetUpUserVolumeAdjustmentStep$VolumeStepState.INITIAL;
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState2 = SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND;
        int i3 = 0;
        o oVar = new o(setUpUserVolumeAdjustmentStep$VolumeStepState, setUpUserVolumeAdjustmentStep$VolumeStepState2, false);
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState3 = SetUpUserVolumeAdjustmentStep$VolumeStepState.SHOW_HELP_BUTTON;
        o oVar2 = new o(setUpUserVolumeAdjustmentStep$VolumeStepState2, setUpUserVolumeAdjustmentStep$VolumeStepState3, true);
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState4 = SetUpUserVolumeAdjustmentStep$VolumeStepState.VOLUME_TROUBLESHOOT_DIALOG;
        o oVar3 = new o(setUpUserVolumeAdjustmentStep$VolumeStepState3, setUpUserVolumeAdjustmentStep$VolumeStepState4, false);
        o oVar4 = new o(setUpUserVolumeAdjustmentStep$VolumeStepState4, setUpUserVolumeAdjustmentStep$VolumeStepState, false);
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState5 = SetUpUserVolumeAdjustmentStep$VolumeStepState.INTERRUPTION;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, new o(setUpUserVolumeAdjustmentStep$VolumeStepState, setUpUserVolumeAdjustmentStep$VolumeStepState5, true), new o(setUpUserVolumeAdjustmentStep$VolumeStepState2, setUpUserVolumeAdjustmentStep$VolumeStepState5, true), new o(setUpUserVolumeAdjustmentStep$VolumeStepState3, setUpUserVolumeAdjustmentStep$VolumeStepState5, true), new o(setUpUserVolumeAdjustmentStep$VolumeStepState4, setUpUserVolumeAdjustmentStep$VolumeStepState5, true)};
        while (true) {
            fVar = this.f32510v;
            if (i3 >= 8) {
                break;
            }
            fVar.a(oVarArr[i3]);
            i3++;
        }
        fVar.f32157d = new SetUpUserVolumeAdjustmentStep$onCreate$1(this);
        u((SetUpUserVolumeAdjustmentStep$VolumeStepState) fVar.f32156b);
        this.f32498B = new Gb.a(new p031c5.e());
        ButtonFooterSection buttonFooterSection = this.f32497A;
        if (buttonFooterSection != null) {
            buttonFooterSection.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.volumeadjustment.SetUpUserVolumeAdjustmentStep$setupViews$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m696invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m696invoke() {
                    b bVar = this.this$0;
                    p031c5.e eVar = b.f32494D;
                    bVar.d().j(i.f32578a);
                    b bVar2 = this.this$0;
                    Ib.a aVar4 = bVar2.f32506r;
                    Integer num = bVar2.f32502n.f32072e;
                    if (num == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    aVar4.a(num.intValue());
                }
            });
        } else {
            h.n("footerSection");
            throw null;
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void i() {
        super.i();
        this.f32501m.shutdown();
        Gb.a aVar = this.f32498B;
        if (aVar == null) {
            h.n("volumeRampUpTimeMeasurer");
            throw null;
        }
        aVar.c = null;
        aVar.f2323b = 0L;
        x0 x0Var = this.x;
        if (x0Var != null) {
            x0Var.a(null);
        }
        x0 x0Var2 = this.f32511y;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        io.mimi.sdk.testflow.shared.f fVar = this.f32510v;
        fVar.f32156b = fVar.f32155a;
        fVar.c.clear();
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        e eVar = new e(mRequireActivity);
        this.f32499C = eVar;
        new InterruptionDialogManager(stepFragment, eVar, new io.mimi.sdk.testflow.shared.i(), new MutableInterruptionData(null, 0, 3, null), (io.mimi.sdk.testflow.shared.n) this.w.getValue(), this.f32507s, this.f32508t);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void m() throws IllegalAccessException {
        this.f32510v.b(SetUpUserVolumeAdjustmentStep$VolumeStepState.INTERRUPTION);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() throws IllegalAccessException {
        SetupUserVolumeAdjustmentContentSection setupUserVolumeAdjustmentContentSection = this.f32512z;
        if (setupUserVolumeAdjustmentContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        ((Button) setupUserVolumeAdjustmentContentSection.c().f1381e).setEnabled(true);
        List listB0 = t.b0(SetUpUserVolumeAdjustmentStep$VolumeStepState.VOLUME_TROUBLESHOOT_DIALOG, SetUpUserVolumeAdjustmentStep$VolumeStepState.INITIAL);
        io.mimi.sdk.testflow.shared.f fVar = this.f32510v;
        if (!listB0.contains(fVar.f32156b)) {
            e eVar = this.f32499C;
            if (eVar == null) {
                h.n("bottomDialogManager");
                throw null;
            }
            if (!eVar.c().isShowing()) {
                fVar.b(SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND);
            }
        }
        SetupUserVolumeAdjustmentContentSection setupUserVolumeAdjustmentContentSection2 = this.f32512z;
        if (setupUserVolumeAdjustmentContentSection2 == null) {
            h.n("contentSection");
            throw null;
        }
        ((VolumeAdjustmentSeekBar) setupUserVolumeAdjustmentContentSection2.c().f1382f).c();
        Ib.a aVar = this.f32503o;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new a0(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
    }

    public final boolean q(int i3) {
        this.f32502n.f32072e = Integer.valueOf(i3);
        return i3 > 0;
    }

    public final long r() {
        if (f32496F) {
            return 0L;
        }
        Gb.a aVar = this.f32498B;
        if (aVar == null) {
            h.n("volumeRampUpTimeMeasurer");
            throw null;
        }
        long j = aVar.f2323b;
        if (j >= 3500) {
            return 0L;
        }
        return 3500 - j;
    }

    public final void s(boolean z10, boolean z11) {
        x0 x0Var = this.f32511y;
        if (x0Var != null) {
            x0Var.a(null);
        }
        if (!z11) {
            ButtonFooterSection buttonFooterSection = this.f32497A;
            if (buttonFooterSection != null) {
                buttonFooterSection.f(z10 ? io.mimi.sdk.ux.flow.view.c.f32604e : io.mimi.sdk.ux.flow.view.b.f32603e);
                return;
            } else {
                h.n("footerSection");
                throw null;
            }
        }
        ButtonFooterSection buttonFooterSection2 = this.f32497A;
        if (buttonFooterSection2 == null) {
            h.n("footerSection");
            throw null;
        }
        buttonFooterSection2.f(io.mimi.sdk.ux.flow.view.d.f32605e);
        this.f32511y = D.A(this, null, null, new SetUpUserVolumeAdjustmentStep$setEnableNextButton$1(this, z10, null), 3);
    }

    public final void u(final SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState) {
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState2 = SetUpUserVolumeAdjustmentStep$VolumeStepState.INITIAL;
        boolean z10 = setUpUserVolumeAdjustmentStep$VolumeStepState == setUpUserVolumeAdjustmentStep$VolumeStepState2;
        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState3 = SetUpUserVolumeAdjustmentStep$VolumeStepState.SHOW_HELP_BUTTON;
        boolean z11 = setUpUserVolumeAdjustmentStep$VolumeStepState == setUpUserVolumeAdjustmentStep$VolumeStepState3;
        String string = this.f32500l.getString(R.string.mimi_flow_setup_volumeadjustment_action_play);
        h.f(string, "getString(R.string.mimi_…meadjustment_action_play)");
        SetupUserVolumeAdjustmentContentSection setupUserVolumeAdjustmentContentSection = this.f32512z;
        if (setupUserVolumeAdjustmentContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        SetUpUserVolumeAdjustmentStep$updateViewsForState$1 setUpUserVolumeAdjustmentStep$updateViewsForState$1 = new SetUpUserVolumeAdjustmentStep$updateViewsForState$1(this);
        SetUpUserVolumeAdjustmentStep$updateViewsForState$2 setUpUserVolumeAdjustmentStep$updateViewsForState$2 = new SetUpUserVolumeAdjustmentStep$updateViewsForState$2(this);
        View viewB = setupUserVolumeAdjustmentContentSection.b();
        int i3 = R.id.cantHearSoundButton;
        Button button = (Button) p095h3.d.t(R.id.cantHearSoundButton, viewB);
        if (button != null) {
            i3 = R.id.volumeAdjustActionButton;
            Button button2 = (Button) p095h3.d.t(R.id.volumeAdjustActionButton, viewB);
            if (button2 != null) {
                i3 = R.id.volumeAdjustActionFeedback;
                TextView textView = (TextView) p095h3.d.t(R.id.volumeAdjustActionFeedback, viewB);
                if (textView != null) {
                    i3 = R.id.volumeSeekbar;
                    VolumeAdjustmentSeekBar volumeAdjustmentSeekBar = (VolumeAdjustmentSeekBar) p095h3.d.t(R.id.volumeSeekbar, viewB);
                    if (volumeAdjustmentSeekBar != null) {
                        setupUserVolumeAdjustmentContentSection.c = new Eb.f((ConstraintLayout) viewB, (TextView) button, (View) button2, textView, (View) volumeAdjustmentSeekBar, 1);
                        Button button3 = (Button) setupUserVolumeAdjustmentContentSection.c().c;
                        io.mimi.sdk.ux.util.e.c(button3, setUpUserVolumeAdjustmentStep$updateViewsForState$1);
                        button3.setVisibility(!z11 ? 4 : 0);
                        Button button4 = (Button) setupUserVolumeAdjustmentContentSection.c().f1381e;
                        button4.setEnabled(z10);
                        button4.setVisibility(0);
                        button4.setText(string);
                        io.mimi.sdk.ux.util.e.c(button4, setUpUserVolumeAdjustmentStep$updateViewsForState$2);
                        boolean z12 = setUpUserVolumeAdjustmentStep$VolumeStepState != setUpUserVolumeAdjustmentStep$VolumeStepState2;
                        SetupUserVolumeAdjustmentContentSection setupUserVolumeAdjustmentContentSection2 = this.f32512z;
                        if (setupUserVolumeAdjustmentContentSection2 == null) {
                            h.n("contentSection");
                            throw null;
                        }
                        final VolumeAdjustmentSeekBar volumeAdjustmentSeekBar2 = (VolumeAdjustmentSeekBar) setupUserVolumeAdjustmentContentSection2.c().f1382f;
                        volumeAdjustmentSeekBar2.setEnabled(z12);
                        t(volumeAdjustmentSeekBar2, q(volumeAdjustmentSeekBar2.getProgress()), volumeAdjustmentSeekBar2.isEnabled());
                        volumeAdjustmentSeekBar2.a(q(volumeAdjustmentSeekBar2.getProgress()));
                        boolean zQ = q(volumeAdjustmentSeekBar2.getProgress());
                        SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState4 = SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND;
                        s((setUpUserVolumeAdjustmentStep$VolumeStepState == setUpUserVolumeAdjustmentStep$VolumeStepState4 || setUpUserVolumeAdjustmentStep$VolumeStepState == setUpUserVolumeAdjustmentStep$VolumeStepState3) && zQ, setUpUserVolumeAdjustmentStep$VolumeStepState == setUpUserVolumeAdjustmentStep$VolumeStepState4);
                        volumeAdjustmentSeekBar2.setOnSeekBarChangeListener(new io.mimi.sdk.testflow.shared.q(new Function2() { // from class: io.mimi.sdk.testflow.steps.volumeadjustment.SetUpUserVolumeAdjustmentStep$setupSeekBar$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
                                return m.f33901a;
                            }

                            public final void invoke(int i10, boolean z13) {
                                x0 x0Var = this.this$0.f32511y;
                                if (!(x0Var != null ? x0Var.isActive() : false)) {
                                    b bVar = this.this$0;
                                    SetUpUserVolumeAdjustmentStep$VolumeStepState setUpUserVolumeAdjustmentStep$VolumeStepState5 = setUpUserVolumeAdjustmentStep$VolumeStepState;
                                    bVar.s((setUpUserVolumeAdjustmentStep$VolumeStepState5 == SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND || setUpUserVolumeAdjustmentStep$VolumeStepState5 == SetUpUserVolumeAdjustmentStep$VolumeStepState.SHOW_HELP_BUTTON) && bVar.q(i10), false);
                                }
                                b bVar2 = this.this$0;
                                VolumeAdjustmentSeekBar invoke = volumeAdjustmentSeekBar2;
                                h.f(invoke, "invoke");
                                boolean zQ2 = this.this$0.q(i10);
                                boolean zIsEnabled = volumeAdjustmentSeekBar2.isEnabled();
                                bVar2.getClass();
                                b.t(invoke, zQ2, zIsEnabled);
                                volumeAdjustmentSeekBar2.a(this.this$0.q(i10));
                            }
                        }, 1));
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }
}
