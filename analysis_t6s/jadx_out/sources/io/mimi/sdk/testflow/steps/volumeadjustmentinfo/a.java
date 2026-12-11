package io.mimi.sdk.testflow.steps.volumeadjustmentinfo;

import B4.C0165e;
import Db.a0;
import Db.c0;
import Db.l0;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.AbstractC0960s;
import com.google.android.exoplayer2.P;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.ButtonFooterSection;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Hb.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TestFlowActivity f32514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final P f32515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.mimi.sdk.testflow.flowfactory.f f32516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.a f32517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.a f32518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.a f32519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ib.b f32520r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Ib.b f32521s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final InterfaceC1944d f32522t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public io.mimi.sdk.testflow.shared.interruption.a f32523u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f32524v;

    static {
        k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0));
    }

    public a(TestFlowActivity testFlowActivity, P p3, io.mimi.sdk.testflow.flowfactory.f fVar, Ib.a aVar, Ib.a aVar2, Ib.a aVar3, Ib.b bVar, Ib.b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_devicevolume_description);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string2, "ctx.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_setup_devicevolume_header);
        h.f(string3, "ctx.getString(R.string.m…etup_devicevolume_header)");
        String string4 = testFlowActivity.getString(R.string.mimi_flow_setup_action_done);
        h.f(string4, "ctx.getString(R.string.m…i_flow_setup_action_done)");
        n nVar = new n(qVar, string3, string4, 24);
        h.f(string, "getString(R.string.mimi_…devicevolume_description)");
        super(new Hb.b(nVar, string));
        this.f32514l = testFlowActivity;
        this.f32515m = p3;
        this.f32516n = fVar;
        this.f32517o = aVar;
        this.f32518p = aVar2;
        this.f32519q = aVar3;
        this.f32520r = bVar;
        this.f32521s = bVar2;
        p031c5.e eVar = Qa.b.f4319b;
        this.f32522t = k.f33897a.b(SetupVolumeAdjustmentInfoContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32522t;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetupVolumeAdjustmentInfoContentSection");
        h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.ButtonFooterSection");
        ((ButtonFooterSection) aVar3).b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStep$setupViews$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m700invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m700invoke() {
                f fVar = this.this$0.f32524v;
                if (fVar == null) {
                    h.n("viewModel");
                    throw null;
                }
                fVar.f32530b.j(fVar.f32529a);
                this.this$0.d().j(i.f32578a);
                a aVar4 = this.this$0;
                Ib.a aVar5 = aVar4.f32519q;
                Integer num = aVar4.f32516n.f32072e;
                if (num == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                aVar5.a(num.intValue());
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStep$onFragmentCreated$bottomDialog$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStep$onFragmentCreated$bottomDialog$1$2, kotlin.jvm.internal.Lambda] */
    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        Context applicationContext = this.f32514l.getApplicationContext();
        h.f(applicationContext, "context.applicationContext");
        io.mimi.sdk.testflow.shared.interruption.h hVar = new io.mimi.sdk.testflow.shared.interruption.h(this, new io.mimi.sdk.testflow.shared.interruption.monitor.b(new io.mimi.sdk.testflow.util.f(applicationContext)), null);
        Integer num = this.f32516n.f32072e;
        if (num == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f32524v = new f(num.intValue(), this.f32515m, new C0165e(hVar, 4), new G1.b(hVar, 5), new Ac.e(hVar, 8));
        io.mimi.sdk.testflow.shared.e eVar = new io.mimi.sdk.testflow.shared.e(mRequireActivity);
        eVar.j = new Function1() { // from class: io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStep$onFragmentCreated$bottomDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                this.this$0.f32520r.a(it);
            }
        };
        eVar.k = new Function1() { // from class: io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStep$onFragmentCreated$bottomDialog$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                this.this$0.f32521s.a(it);
            }
        };
        AbstractC0960s lifecycle = stepFragment.getLifecycle();
        h.f(lifecycle, "fragment.lifecycle");
        io.mimi.sdk.testflow.shared.interruption.a aVar = new io.mimi.sdk.testflow.shared.interruption.a(A.g(lifecycle), eVar, new Function1() { // from class: io.mimi.sdk.testflow.steps.volumeadjustmentinfo.SetUpVolumeAdjustmentInfoStep$onFragmentCreated$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((io.mimi.sdk.testflow.shared.interruption.k) obj);
                return m.f33901a;
            }

            public final void invoke(io.mimi.sdk.testflow.shared.interruption.k it) {
                h.g(it, "it");
                f fVar = this.this$0.f32524v;
                if (fVar != null) {
                    ((io.mimi.sdk.testflow.shared.interruption.h) fVar.c.f161b).d(it.getClass());
                } else {
                    h.n("viewModel");
                    throw null;
                }
            }
        });
        this.f32523u = aVar;
        f fVar = this.f32524v;
        if (fVar == null) {
            h.n("viewModel");
            throw null;
        }
        io.mimi.sdk.testflow.shared.interruption.e eVar2 = new io.mimi.sdk.testflow.shared.interruption.e(fVar, aVar);
        AbstractC0960s lifecycle2 = stepFragment.getLifecycle();
        h.f(lifecycle2, "fragment.lifecycle");
        lifecycle2.a(eVar2);
        D.A(this, null, null, new SetUpVolumeAdjustmentInfoStep$onFragmentCreated$2(stepFragment, this, null), 3);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        f fVar = this.f32524v;
        if (fVar == null) {
            h.n("viewModel");
            throw null;
        }
        fVar.f32530b.j(fVar.f32529a);
        Ib.a aVar = this.f32517o;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new a0(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
        Ib.a aVar2 = this.f32518p;
        aVar2.getClass();
        c0 c0Var = new c0(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar2.f2764a));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) aVar2.f2765b;
        dVar.getClass();
        dVar.a(c0Var, c0Var.a());
    }
}
