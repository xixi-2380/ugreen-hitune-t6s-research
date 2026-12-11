package io.mimi.sdk.testflow.steps.setup.environment;

import Db.Z;
import Db.l0;
import Ib.b;
import Ib.c;
import android.app.Activity;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.shared.InterruptionDialogManager;
import io.mimi.sdk.testflow.shared.e;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.FooterSection;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Hb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f32347q = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f32348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f32349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f32350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final InterfaceC1944d f32351o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FooterSection f32352p;

    public a(TestFlowActivity testFlowActivity, c cVar, b bVar, b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_environment_description);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string2, "ctx.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_setup_environment_header);
        h.f(string3, "ctx.getString(R.string.m…setup_environment_header)");
        String string4 = testFlowActivity.getString(R.string.mimi_generic_action_next);
        h.f(string4, "ctx.getString(R.string.mimi_generic_action_next)");
        n nVar = new n(qVar, string3, string4, 24);
        h.f(string, "getString(R.string.mimi_…_environment_description)");
        super(new Hb.b(nVar, string));
        this.f32348l = cVar;
        this.f32349m = bVar;
        this.f32350n = bVar2;
        this.f32351o = k.f33897a.b(SetUpEnvironmentContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32351o;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.view.FooterSection");
        this.f32352p = (FooterSection) aVar3;
        c cVar = this.f32348l;
        cVar.getClass();
        Z z10 = new Z(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", l0.e(E.J(), cVar.f2770b)));
        d dVar = (d) cVar.c;
        dVar.getClass();
        dVar.a(z10, z10.a());
        FooterSection footerSection = this.f32352p;
        if (footerSection != null) {
            footerSection.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environment.SetUpEnvironmentStep$setupViews$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m670invoke();
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m670invoke() {
                    a aVar4 = this.this$0;
                    int i3 = a.f32347q;
                    aVar4.d().j(i.f32578a);
                }
            });
        } else {
            h.n("footerSection");
            throw null;
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        new InterruptionDialogManager(stepFragment, new e(mRequireActivity), new io.mimi.sdk.testflow.shared.i(), new MutableInterruptionData(null, 0, 3, null), null, this.f32349m, this.f32350n);
    }
}
