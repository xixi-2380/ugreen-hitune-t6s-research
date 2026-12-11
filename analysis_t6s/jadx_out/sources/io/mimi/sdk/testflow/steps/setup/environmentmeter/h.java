package io.mimi.sdk.testflow.steps.setup.environmentmeter;

import Db.C0197z;
import Db.F;
import Db.G;
import Db.U;
import Db.Z;
import Db.l0;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.M;
import androidx.p011lifecycle.N;
import androidx.p011lifecycle.O;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.ugreen.iot.R;
import io.mimi.hte.AmbientLoudnessRating;
import io.mimi.sdk.core.internal.analytics.l;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.shared.InterruptionDialogManager;
import io.mimi.sdk.testflow.shared.i;
import io.mimi.sdk.testflow.steps.TitleSubtitleHeaderSection;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.FooterSection;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import p107i.C1751d;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends Hb.a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final /* synthetic */ y[] f32370G = {k.f33897a.h(new PropertyReference1Impl(h.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public B5.b f32371A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Lazy f32372B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Lazy f32373C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final InterfaceC1944d f32374D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final d f32375E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final d f32376F;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TestFlowActivity f32377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f32378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ib.a f32379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.c f32380o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.c f32381p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.a f32382q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ib.a f32383r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ib.c f32384s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Ib.b f32385t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Ib.b f32386u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public StepFragment f32387v;
    public DialogInterfaceC1755h w;
    public FooterSection x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TitleSubtitleHeaderSection f32388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public SetUpEnvironmentMeterContentSection f32389z;

    /* JADX WARN: Type inference failed for: r7v10, types: [io.mimi.sdk.testflow.steps.setup.environmentmeter.d] */
    /* JADX WARN: Type inference failed for: r7v9, types: [io.mimi.sdk.testflow.steps.setup.environmentmeter.d] */
    public h(TestFlowActivity testFlowActivity, Function1 function1, Ib.a aVar, Ib.c cVar, Ib.c cVar2, Ib.a aVar2, Ib.a aVar3, Ib.c cVar3, Ib.b bVar, Ib.b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_environment_description_mic_permission);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        kotlin.jvm.internal.h.f(string2, "context.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_setup_environment_header);
        kotlin.jvm.internal.h.f(string3, "context.getString(R.stri…setup_environment_header)");
        String string4 = testFlowActivity.getString(R.string.mimi_generic_action_next);
        kotlin.jvm.internal.h.f(string4, "context.getString(R.stri…mimi_generic_action_next)");
        n nVar = new n(qVar, string3, string4, 24);
        kotlin.jvm.internal.h.f(string, "getString(R.string.mimi_…scription_mic_permission)");
        super(new Hb.b(nVar, string));
        this.f32377l = testFlowActivity;
        this.f32378m = function1;
        this.f32379n = aVar;
        this.f32380o = cVar;
        this.f32381p = cVar2;
        this.f32382q = aVar2;
        this.f32383r = aVar3;
        this.f32384s = cVar3;
        this.f32385t = bVar;
        this.f32386u = bVar2;
        this.f32372B = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$meterManager$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.testflow.shared.environmentmeter.b invoke() {
                return new io.mimi.sdk.testflow.shared.environmentmeter.b(this.this$0.f32377l, new io.mimi.sdk.testflow.shared.environmentmeter.f());
            }
        });
        p031c5.e eVar = Qa.b.f4319b;
        this.f32373C = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$explanationData$2
            @Override // p051dc.a
            public final a invoke() {
                return new a();
            }
        });
        this.f32374D = k.f33897a.b(SetUpEnvironmentMeterContentSection.class);
        final int i3 = 0;
        this.f32375E = new O(this) { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h f32364b;

            {
                this.f32364b = this;
            }

            @Override // androidx.p011lifecycle.O
            public final void a(Object obj) {
                int iA;
                switch (i3) {
                    case 0:
                        float fFloatValue = ((Float) obj).floatValue();
                        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = this.f32364b.f32389z;
                        if (setUpEnvironmentMeterContentSection != null) {
                            ((LinearProgressIndicator) setUpEnvironmentMeterContentSection.f32358h.getValue()).postOnAnimation(new E5.f(setUpEnvironmentMeterContentSection, fFloatValue, 3));
                            return;
                        }
                        return;
                    default:
                        AmbientLoudnessRating rate = (AmbientLoudnessRating) obj;
                        kotlin.jvm.internal.h.g(rate, "rate");
                        h hVar = this.f32364b;
                        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection2 = hVar.f32389z;
                        if (setUpEnvironmentMeterContentSection2 != null) {
                            Lazy lazy = setUpEnvironmentMeterContentSection2.f32357g;
                            Lazy lazy2 = setUpEnvironmentMeterContentSection2.f32356f;
                            Lazy lazy3 = setUpEnvironmentMeterContentSection2.f32355e;
                            Context context = setUpEnvironmentMeterContentSection2.f32354d;
                            kotlin.jvm.internal.h.f(context, "context");
                            int iA2 = io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, context);
                            int[] iArr = c.f32362a;
                            int i10 = iArr[rate.ordinal()];
                            if (i10 == 1) {
                                ((TextView) lazy3.getValue()).setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, context));
                                ((TextView) lazy2.getValue()).setTextColor(iA2);
                                ((TextView) lazy.getValue()).setTextColor(iA2);
                            } else if (i10 == 2) {
                                ((TextView) lazy3.getValue()).setTextColor(iA2);
                                ((TextView) lazy2.getValue()).setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, context));
                                ((TextView) lazy.getValue()).setTextColor(iA2);
                            } else if (i10 == 3) {
                                ((TextView) lazy3.getValue()).setTextColor(iA2);
                                ((TextView) lazy2.getValue()).setTextColor(iA2);
                                ((TextView) lazy.getValue()).setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, context));
                            }
                            setUpEnvironmentMeterContentSection2.c = rate;
                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) setUpEnvironmentMeterContentSection2.f32358h.getValue();
                            int i11 = iArr[rate.ordinal()];
                            if (i11 == 1) {
                                iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, context);
                            } else if (i11 == 2) {
                                iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, context);
                            } else {
                                if (i11 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, context);
                            }
                            linearProgressIndicator.setIndicatorColor(iA);
                        }
                        FooterSection footerSection = hVar.x;
                        if (footerSection != null) {
                            footerSection.c(rate != AmbientLoudnessRating.LOUD);
                            return;
                        }
                        return;
                }
            }
        };
        final int i10 = 1;
        this.f32376F = new O(this) { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h f32364b;

            {
                this.f32364b = this;
            }

            @Override // androidx.p011lifecycle.O
            public final void a(Object obj) {
                int iA;
                switch (i10) {
                    case 0:
                        float fFloatValue = ((Float) obj).floatValue();
                        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = this.f32364b.f32389z;
                        if (setUpEnvironmentMeterContentSection != null) {
                            ((LinearProgressIndicator) setUpEnvironmentMeterContentSection.f32358h.getValue()).postOnAnimation(new E5.f(setUpEnvironmentMeterContentSection, fFloatValue, 3));
                            return;
                        }
                        return;
                    default:
                        AmbientLoudnessRating rate = (AmbientLoudnessRating) obj;
                        kotlin.jvm.internal.h.g(rate, "rate");
                        h hVar = this.f32364b;
                        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection2 = hVar.f32389z;
                        if (setUpEnvironmentMeterContentSection2 != null) {
                            Lazy lazy = setUpEnvironmentMeterContentSection2.f32357g;
                            Lazy lazy2 = setUpEnvironmentMeterContentSection2.f32356f;
                            Lazy lazy3 = setUpEnvironmentMeterContentSection2.f32355e;
                            Context context = setUpEnvironmentMeterContentSection2.f32354d;
                            kotlin.jvm.internal.h.f(context, "context");
                            int iA2 = io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, context);
                            int[] iArr = c.f32362a;
                            int i11 = iArr[rate.ordinal()];
                            if (i11 == 1) {
                                ((TextView) lazy3.getValue()).setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, context));
                                ((TextView) lazy2.getValue()).setTextColor(iA2);
                                ((TextView) lazy.getValue()).setTextColor(iA2);
                            } else if (i11 == 2) {
                                ((TextView) lazy3.getValue()).setTextColor(iA2);
                                ((TextView) lazy2.getValue()).setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, context));
                                ((TextView) lazy.getValue()).setTextColor(iA2);
                            } else if (i11 == 3) {
                                ((TextView) lazy3.getValue()).setTextColor(iA2);
                                ((TextView) lazy2.getValue()).setTextColor(iA2);
                                ((TextView) lazy.getValue()).setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, context));
                            }
                            setUpEnvironmentMeterContentSection2.c = rate;
                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) setUpEnvironmentMeterContentSection2.f32358h.getValue();
                            int i12 = iArr[rate.ordinal()];
                            if (i12 == 1) {
                                iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, context);
                            } else if (i12 == 2) {
                                iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, context);
                            } else {
                                if (i12 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, context);
                            }
                            linearProgressIndicator.setIndicatorColor(iA);
                        }
                        FooterSection footerSection = hVar.x;
                        if (footerSection != null) {
                            footerSection.c(rate != AmbientLoudnessRating.LOUD);
                            return;
                        }
                        return;
                }
            }
        };
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32374D;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        kotlin.jvm.internal.h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.view.FooterSection");
        this.x = (FooterSection) aVar3;
        this.f32388y = aVar instanceof TitleSubtitleHeaderSection ? (TitleSubtitleHeaderSection) aVar : null;
        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = aVar2 instanceof SetUpEnvironmentMeterContentSection ? (SetUpEnvironmentMeterContentSection) aVar2 : null;
        this.f32389z = setUpEnvironmentMeterContentSection;
        if (setUpEnvironmentMeterContentSection != null) {
            setUpEnvironmentMeterContentSection.k = Eb.e.a(setUpEnvironmentMeterContentSection.b());
        }
        Ib.c cVar = this.f32384s;
        cVar.getClass();
        Z z10 = new Z(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), cVar.f2770b)));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) cVar.c;
        dVar.getClass();
        dVar.a(z10, z10.a());
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        this.f32387v = stepFragment;
        B5.b bVar = new B5.b();
        bVar.f320b = stepFragment;
        bVar.f319a = -1;
        this.f32371A = bVar;
        s();
        M mRequireActivity = stepFragment.requireActivity();
        kotlin.jvm.internal.h.f(mRequireActivity, "fragment.requireActivity()");
        new InterruptionDialogManager(stepFragment, new io.mimi.sdk.testflow.shared.e(mRequireActivity), new i(), new MutableInterruptionData(null, 0, 3, null), null, this.f32385t, this.f32386u);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void m() {
        AmbientLoudnessRating ambientLoudnessRating;
        if (q()) {
            ((io.mimi.sdk.testflow.shared.environmentmeter.b) this.f32372B.getValue()).c();
            SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = this.f32389z;
            if (setUpEnvironmentMeterContentSection == null || (ambientLoudnessRating = setUpEnvironmentMeterContentSection.c) == null) {
                ambientLoudnessRating = AmbientLoudnessRating.LOUD;
            }
            this.f32378m.invoke(ambientLoudnessRating);
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void n(int i3, String[] strArr, int[] iArr) throws Throwable {
        if (i3 == 1) {
            s();
            int length = iArr.length;
            Ib.c cVar = this.f32380o;
            if (length != 0 && iArr[0] == 0) {
                cVar.b(true);
                r();
                return;
            }
            cVar.b(false);
            B5.b bVar = this.f32371A;
            if (bVar == null) {
                kotlin.jvm.internal.h.n("permissionController");
                throw null;
            }
            boolean zO = p055e0.b.o(((StepFragment) bVar.f320b).requireActivity(), (String) p.u0(bVar.o()));
            Lazy lazy = this.f32373C;
            if (zO) {
                final B5.b bVar2 = this.f32371A;
                if (bVar2 == null) {
                    kotlin.jvm.internal.h.n("permissionController");
                    throw null;
                }
                a explanationData = (a) lazy.getValue();
                SetUpEnvironmentMeterStep$onRequestPermissionsResult$2 negativeAction = new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$onRequestPermissionsResult$2
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m672invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m672invoke();
                        return m.f33901a;
                    }
                };
                kotlin.jvm.internal.h.g(explanationData, "explanationData");
                kotlin.jvm.internal.h.g(negativeAction, "negativeAction");
                Context context = ((StepFragment) bVar2.f320b).getContext();
                if (context != null) {
                    C1754g c1754g = new C1754g(context, R.style.Dialog_Mimi);
                    c1754g.b(R.string.mimi_alert_permission_mic_denied_title);
                    c1754g.a(R.string.mimi_alert_permission_mic_denied_message);
                    c1754g.setNegativeButton(R.string.mimi_generic_action_cancel, new io.mimi.sdk.profile.m(negativeAction, 3));
                    final int i10 = 1;
                    c1754g.setPositiveButton(R.string.mimi_flow_setup_environment_action_mic_permission, new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.b
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            switch (i10) {
                                case 0:
                                    B5.b this$0 = bVar2;
                                    kotlin.jvm.internal.h.g(this$0, "this$0");
                                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    StepFragment stepFragment = (StepFragment) this$0.f320b;
                                    Context context2 = stepFragment.getContext();
                                    Uri uriFromParts = Uri.fromParts("package", context2 != null ? context2.getPackageName() : null, null);
                                    kotlin.jvm.internal.h.f(uriFromParts, "fromParts(\"package\", fra…ntext?.packageName, null)");
                                    intent.setData(uriFromParts);
                                    stepFragment.requireActivity().startActivity(intent);
                                    break;
                                default:
                                    B5.b this$1 = bVar2;
                                    kotlin.jvm.internal.h.g(this$1, "this$0");
                                    String[] strArrO = this$1.o();
                                    int i12 = this$1.f319a;
                                    this$1.c = strArrO;
                                    this$1.f319a = i12;
                                    ((StepFragment) this$1.f320b).requestPermissions(this$1.o(), i12);
                                    break;
                            }
                        }
                    });
                    c1754g.c();
                    return;
                }
                return;
            }
            Ib.c cVar2 = this.f32381p;
            cVar2.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) cVar2.c).a(new U(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), cVar2.f2770b))), null);
            final B5.b bVar3 = this.f32371A;
            if (bVar3 == null) {
                kotlin.jvm.internal.h.n("permissionController");
                throw null;
            }
            a explanationData2 = (a) lazy.getValue();
            SetUpEnvironmentMeterStep$onRequestPermissionsResult$1 negativeAction2 = new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$onRequestPermissionsResult$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m671invoke() {
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m671invoke();
                    return m.f33901a;
                }
            };
            kotlin.jvm.internal.h.g(explanationData2, "explanationData");
            kotlin.jvm.internal.h.g(negativeAction2, "negativeAction");
            Context context2 = ((StepFragment) bVar3.f320b).getContext();
            if (context2 != null) {
                C1754g c1754g2 = new C1754g(context2, R.style.Dialog_Mimi);
                c1754g2.b(R.string.mimi_alert_permission_mic_denied_title);
                c1754g2.a(R.string.mimi_alert_permission_mic_denied_message);
                c1754g2.setNegativeButton(R.string.mimi_generic_action_cancel, new io.mimi.sdk.profile.m(negativeAction2, 2));
                final int i11 = 0;
                c1754g2.setPositiveButton(R.string.mimi_interruption_headphones_troubleshoot_action_settings, new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i12) {
                        switch (i11) {
                            case 0:
                                B5.b this$0 = bVar3;
                                kotlin.jvm.internal.h.g(this$0, "this$0");
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                StepFragment stepFragment = (StepFragment) this$0.f320b;
                                Context context3 = stepFragment.getContext();
                                Uri uriFromParts = Uri.fromParts("package", context3 != null ? context3.getPackageName() : null, null);
                                kotlin.jvm.internal.h.f(uriFromParts, "fromParts(\"package\", fra…ntext?.packageName, null)");
                                intent.setData(uriFromParts);
                                stepFragment.requireActivity().startActivity(intent);
                                break;
                            default:
                                B5.b this$1 = bVar3;
                                kotlin.jvm.internal.h.g(this$1, "this$0");
                                String[] strArrO = this$1.o();
                                int i13 = this$1.f319a;
                                this$1.c = strArrO;
                                this$1.f319a = i13;
                                ((StepFragment) this$1.f320b).requestPermissions(this$1.o(), i13);
                                break;
                        }
                    }
                });
                c1754g2.c();
            }
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() throws Throwable {
        Ib.a aVar = this.f32379n;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new F(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar.f2764a))), null);
        s();
        if (q()) {
            r();
        }
    }

    public final void p() {
        AmbientLoudnessRating ambientLoudnessRating;
        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = this.f32389z;
        if (setUpEnvironmentMeterContentSection != null && (ambientLoudnessRating = setUpEnvironmentMeterContentSection.c) != null) {
            Ib.a aVar = this.f32382q;
            aVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new G(E.Q(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar.f2764a)), E.N(new Pair("loudness_rating", ambientLoudnessRating.name())))), null);
        }
        d().j(io.mimi.sdk.ux.flow.i.f32578a);
    }

    public final boolean q() {
        B5.b bVar = this.f32371A;
        if (bVar != null) {
            return T4.c.a(((StepFragment) bVar.f320b).requireContext(), "android.permission.RECORD_AUDIO") == 0;
        }
        kotlin.jvm.internal.h.n("permissionController");
        throw null;
    }

    public final void r() throws Throwable {
        Lazy lazy = this.f32372B;
        ((io.mimi.sdk.testflow.shared.environmentmeter.b) lazy.getValue()).a();
        try {
            ((io.mimi.sdk.testflow.shared.environmentmeter.b) lazy.getValue()).b(false);
        } catch (UnsupportedOperationException e10) {
            p031c5.e eVar = Qa.b.f4319b;
            Qa.b bVarY = p031c5.e.y(this, f32370G[0]);
            p031c5.e.t(bVarY.f4320a, 3, e10.getMessage(), null);
            Ib.a aVar = this.f32383r;
            aVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new C0197z(l.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar.f2764a)), e10)), null);
            J.c.P(this.f32377l, R.string.mimi_interruption_microphone_in_use_title, R.string.mimi_interruption_microphone_in_use_desc, R.string.mimi_flow_setup_environment_action_exit_setup, R.string.mimi_generic_action_retry, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$showMicrophoneInUseErrorDialog$confirmationDialog$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m674invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m674invoke() {
                    TestFlowActivity testFlowActivity = this.this$0.f32377l;
                    kotlin.jvm.internal.h.e(testFlowActivity, "null cannot be cast to non-null type android.app.Activity");
                    testFlowActivity.finish();
                }
            }, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$showMicrophoneInUseErrorDialog$confirmationDialog$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                    m675invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m675invoke() throws Throwable {
                    h hVar = this.this$0;
                    y[] yVarArr = h.f32370G;
                    hVar.r();
                }
            }, 128).show();
        }
    }

    public final void s() {
        if (q()) {
            Lazy lazy = this.f32372B;
            N n6 = ((io.mimi.sdk.testflow.shared.environmentmeter.b) lazy.getValue()).f32137d;
            StepFragment stepFragment = this.f32387v;
            if (stepFragment == null) {
                kotlin.jvm.internal.h.n("currentFragment");
                throw null;
            }
            n6.e(stepFragment.getViewLifecycleOwner(), this.f32375E);
            N n8 = ((io.mimi.sdk.testflow.shared.environmentmeter.b) lazy.getValue()).f32138e;
            StepFragment stepFragment2 = this.f32387v;
            if (stepFragment2 == null) {
                kotlin.jvm.internal.h.n("currentFragment");
                throw null;
            }
            n8.e(stepFragment2.getViewLifecycleOwner(), this.f32376F);
        }
        int i3 = q() ? R.string.mimi_generic_action_next : R.string.mimi_flow_setup_environment_action_mic_permission;
        TestFlowActivity testFlowActivity = this.f32377l;
        String string = testFlowActivity.getString(i3);
        kotlin.jvm.internal.h.f(string, "context.getString(\n     …          }\n            )");
        FooterSection footerSection = this.x;
        if (footerSection != null) {
            footerSection.d(string);
        }
        FooterSection footerSection2 = this.x;
        if (footerSection2 != null) {
            footerSection2.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$setButtonAction$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m673invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m673invoke() {
                    h hVar = this.this$0;
                    y[] yVarArr = h.f32370G;
                    final int i10 = 1;
                    if (!hVar.q()) {
                        B5.b bVar = this.this$0.f32371A;
                        if (bVar == null) {
                            kotlin.jvm.internal.h.n("permissionController");
                            throw null;
                        }
                        bVar.c = new String[]{"android.permission.RECORD_AUDIO"};
                        bVar.f319a = 1;
                        ((StepFragment) bVar.f320b).requestPermissions(bVar.o(), 1);
                        return;
                    }
                    final h hVar2 = this.this$0;
                    SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = hVar2.f32389z;
                    if ((setUpEnvironmentMeterContentSection != null ? setUpEnvironmentMeterContentSection.c : null) == AmbientLoudnessRating.QUIET) {
                        hVar2.p();
                        return;
                    }
                    TestFlowActivity testFlowActivity2 = hVar2.f32377l;
                    AmbientLoudnessRating ambientLoudnessRating = setUpEnvironmentMeterContentSection != null ? setUpEnvironmentMeterContentSection.c : null;
                    int i11 = ambientLoudnessRating == null ? -1 : g.f32369a[ambientLoudnessRating.ordinal()];
                    final int i12 = 0;
                    if (i11 == 1) {
                        C1754g c1754g = new C1754g(testFlowActivity2, R.style.Dialog_Mimi);
                        C1751d c1751d = c1754g.f30957a;
                        c1751d.f30920m = false;
                        c1754g.setTitle(c1754g.getContext().getString(R.string.mimi_flow_setup_environment_alert_level_ok_title));
                        c1751d.f30915f = c1754g.getContext().getString(R.string.mimi_flow_setup_environment_alert_level_ok_message);
                        final Function2 function2 = new Function2() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$onCancelDialog$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                                invoke((DialogInterface) obj, ((Number) obj2).intValue());
                                return m.f33901a;
                            }

                            public final void invoke(DialogInterface dialogInterface, int i13) throws Throwable {
                                kotlin.jvm.internal.h.g(dialogInterface, "<anonymous parameter 0>");
                                h hVar3 = hVar2;
                                y[] yVarArr2 = h.f32370G;
                                hVar3.r();
                                DialogInterfaceC1755h dialogInterfaceC1755h = hVar2.w;
                                if (dialogInterfaceC1755h != null) {
                                    dialogInterfaceC1755h.dismiss();
                                }
                            }
                        };
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.e
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i13) {
                                switch (i12) {
                                    case 0:
                                        Function2 tmp0 = function2;
                                        kotlin.jvm.internal.h.g(tmp0, "$tmp0");
                                        tmp0.invoke(dialogInterface, Integer.valueOf(i13));
                                        break;
                                    default:
                                        Function2 tmp1 = function2;
                                        kotlin.jvm.internal.h.g(tmp1, "$tmp0");
                                        tmp1.invoke(dialogInterface, Integer.valueOf(i13));
                                        break;
                                }
                            }
                        };
                        c1751d.f30918i = null;
                        c1751d.j = onClickListener;
                        c1754g.setPositiveButton(R.string.mimi_flow_setup_environment_alert_level_ok_action_continue, new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.f
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i13) {
                                switch (i12) {
                                    case 0:
                                        h this$0 = hVar2;
                                        kotlin.jvm.internal.h.g(this$0, "this$0");
                                        this$0.p();
                                        break;
                                    default:
                                        h this$1 = hVar2;
                                        kotlin.jvm.internal.h.g(this$1, "this$0");
                                        this$1.p();
                                        break;
                                }
                            }
                        });
                        c1754g.c();
                        return;
                    }
                    if (i11 != 2) {
                        return;
                    }
                    C1754g c1754g2 = new C1754g(testFlowActivity2, R.style.Dialog_Mimi);
                    C1751d c1751d2 = c1754g2.f30957a;
                    c1751d2.f30920m = false;
                    c1754g2.setTitle(c1754g2.getContext().getString(R.string.mimi_flow_setup_environment_alert_level_loud_title));
                    c1751d2.f30915f = c1754g2.getContext().getString(R.string.mimi_flow_setup_environment_alert_level_loud_message);
                    CharSequence text = c1754g2.getContext().getText(R.string.mimi_flow_setup_environment_alert_level_loud_action_cancel);
                    final Function2 function3 = new Function2() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterStep$onCancelDialog$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((DialogInterface) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(DialogInterface dialogInterface, int i13) throws Throwable {
                            kotlin.jvm.internal.h.g(dialogInterface, "<anonymous parameter 0>");
                            h hVar3 = hVar2;
                            y[] yVarArr2 = h.f32370G;
                            hVar3.r();
                            DialogInterfaceC1755h dialogInterfaceC1755h = hVar2.w;
                            if (dialogInterfaceC1755h != null) {
                                dialogInterfaceC1755h.dismiss();
                            }
                        }
                    };
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.e
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i13) {
                            switch (i10) {
                                case 0:
                                    Function2 tmp0 = function3;
                                    kotlin.jvm.internal.h.g(tmp0, "$tmp0");
                                    tmp0.invoke(dialogInterface, Integer.valueOf(i13));
                                    break;
                                default:
                                    Function2 tmp1 = function3;
                                    kotlin.jvm.internal.h.g(tmp1, "$tmp0");
                                    tmp1.invoke(dialogInterface, Integer.valueOf(i13));
                                    break;
                            }
                        }
                    };
                    c1751d2.f30918i = text;
                    c1751d2.j = onClickListener2;
                    c1754g2.setPositiveButton(R.string.mimi_flow_setup_environment_alert_level_loud_action_continue, new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.f
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i13) {
                            switch (i10) {
                                case 0:
                                    h this$0 = hVar2;
                                    kotlin.jvm.internal.h.g(this$0, "this$0");
                                    this$0.p();
                                    break;
                                default:
                                    h this$1 = hVar2;
                                    kotlin.jvm.internal.h.g(this$1, "this$0");
                                    this$1.p();
                                    break;
                            }
                        }
                    });
                    hVar2.w = c1754g2.c();
                }
            });
        }
        String string2 = q() ? testFlowActivity.getString(R.string.mimi_flow_setup_environment_header) : testFlowActivity.getString(R.string.mimi_microphone_permission_alert_title);
        kotlin.jvm.internal.h.f(string2, "if (hasPermission()) {\n …lert_title)\n            }");
        TitleSubtitleHeaderSection titleSubtitleHeaderSection = this.f32388y;
        if (titleSubtitleHeaderSection != null) {
            titleSubtitleHeaderSection.c(string2);
        }
        String string3 = q() ? testFlowActivity.getString(R.string.mimi_flow_setup_environment_description) : testFlowActivity.getString(R.string.mimi_microphone_permission_alert_description);
        kotlin.jvm.internal.h.f(string3, "if (hasPermission()) {\n …escription)\n            }");
        TitleSubtitleHeaderSection titleSubtitleHeaderSection2 = this.f32388y;
        if (titleSubtitleHeaderSection2 != null) {
            titleSubtitleHeaderSection2.d(string3);
        }
        if (q()) {
            SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection = this.f32389z;
            if (setUpEnvironmentMeterContentSection != null) {
                ((Group) setUpEnvironmentMeterContentSection.f32359i.getValue()).setVisibility(0);
                ((Group) setUpEnvironmentMeterContentSection.j.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        SetUpEnvironmentMeterContentSection setUpEnvironmentMeterContentSection2 = this.f32389z;
        if (setUpEnvironmentMeterContentSection2 != null) {
            ((Group) setUpEnvironmentMeterContentSection2.f32359i.getValue()).setVisibility(8);
            ((Group) setUpEnvironmentMeterContentSection2.j.getValue()).setVisibility(0);
        }
    }
}
