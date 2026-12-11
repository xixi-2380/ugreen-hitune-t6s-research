package io.mimi.sdk.testflow.steps.setup.phone;

import Db.B;
import Db.l0;
import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.shared.InterruptionDialogManager;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.FooterSection;
import io.mimi.sdk.ux.flow.view.StepFragment;
import io.mimi.sdk.ux.util.e;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Hb.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f32436v = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Ib.a f32437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ib.a f32438m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ib.a f32439n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.a f32440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.b f32441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.b f32442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC1944d f32443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public SetUpPhoneContentSection f32444s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public FooterSection f32445t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AbstractC0924k0 f32446u;

    public d(TestFlowActivity testFlowActivity, Ib.a aVar, Ib.a aVar2, Ib.a aVar3, Ib.a aVar4, Ib.b bVar, Ib.b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string, "context.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string, 4);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_devices_header);
        h.f(string2, "context.getString(R.stri…low_setup_devices_header)");
        String string3 = testFlowActivity.getString(R.string.mimi_generic_action_next);
        h.f(string3, "context.getString(R.stri…mimi_generic_action_next)");
        super(new Hb.b(new n(qVar, string2, string3, 24)));
        this.f32437l = aVar;
        this.f32438m = aVar2;
        this.f32439n = aVar3;
        this.f32440o = aVar4;
        this.f32441p = bVar;
        this.f32442q = bVar2;
        this.f32443r = k.f33897a.b(SetUpPhoneContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32443r;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.phone.SetUpPhoneContentSection");
        this.f32444s = (SetUpPhoneContentSection) aVar2;
        h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.view.FooterSection");
        this.f32445t = (FooterSection) aVar3;
        SetUpPhoneContentSection setUpPhoneContentSection = this.f32444s;
        if (setUpPhoneContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        final SetUpPhoneStep$setupContentSection$1 setUpPhoneStep$setupContentSection$1 = new SetUpPhoneStep$setupContentSection$1(this);
        final SetUpPhoneStep$setupContentSection$2 setUpPhoneStep$setupContentSection$2 = new SetUpPhoneStep$setupContentSection$2(this);
        final SetUpPhoneStep$setupContentSection$3 setUpPhoneStep$setupContentSection$3 = new SetUpPhoneStep$setupContentSection$3(this);
        View viewB = setUpPhoneContentSection.b();
        int i3 = R.id.accessibility_help;
        LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.accessibility_help, viewB);
        if (linearLayout != null) {
            i3 = R.id.audioEffectHelp;
            LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.audioEffectHelp, viewB);
            if (linearLayout2 != null) {
                i3 = R.id.doNotDisturbHelp;
                LinearLayout linearLayout3 = (LinearLayout) p095h3.d.t(R.id.doNotDisturbHelp, viewB);
                if (linearLayout3 != null) {
                    Pattern pattern = e.f32615a;
                    e.c(linearLayout3, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.phone.SetUpPhoneContentSection$setup$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m681invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m681invoke() {
                            setUpPhoneStep$setupContentSection$1.invoke();
                        }
                    });
                    e.c(linearLayout2, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.phone.SetUpPhoneContentSection$setup$1$2
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m682invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m682invoke() {
                            setUpPhoneStep$setupContentSection$2.invoke();
                        }
                    });
                    e.c(linearLayout, new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.phone.SetUpPhoneContentSection$setup$1$3
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m683invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m683invoke() {
                            setUpPhoneStep$setupContentSection$3.invoke();
                        }
                    });
                    FooterSection footerSection = this.f32445t;
                    if (footerSection != null) {
                        footerSection.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.phone.SetUpPhoneStep$setupFooterViews$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m687invoke();
                                return m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m687invoke() {
                                d dVar = this.this$0;
                                int i10 = d.f32436v;
                                dVar.d().j(i.f32578a);
                            }
                        });
                        return;
                    } else {
                        h.n("footerSection");
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        new InterruptionDialogManager(stepFragment, new io.mimi.sdk.testflow.shared.e(mRequireActivity), new io.mimi.sdk.testflow.shared.i(), new MutableInterruptionData(null, 0, 3, null), null, this.f32441p, this.f32442q);
        AbstractC0924k0 parentFragmentManager = stepFragment.getParentFragmentManager();
        h.f(parentFragmentManager, "fragment.parentFragmentManager");
        this.f32446u = parentFragmentManager;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        Ib.a aVar = this.f32437l;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new B(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
    }
}
