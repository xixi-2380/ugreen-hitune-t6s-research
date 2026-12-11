package io.mimi.sdk.testflow.steps.setup.absvol.blacklist;

import Db.W;
import Db.l0;
import Hb.b;
import Ib.c;
import android.app.Activity;
import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.FooterSection;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Hb.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TestFlowActivity f32336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f32337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1944d f32338n;

    public a(TestFlowActivity testFlowActivity, c cVar) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string, "context.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string, 4);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_absvol_black_listed_header);
        h.f(string2, "context.getString(R.stri…svol_black_listed_header)");
        String string3 = testFlowActivity.getString(R.string.mimi_flow_complete_failure_action_exit);
        h.f(string3, "context.getString(R.stri…lete_failure_action_exit)");
        n nVar = new n(qVar, string2, string3, 24);
        String string4 = testFlowActivity.getString(R.string.mimi_flow_setup_absvol_black_listed_message);
        h.f(string4, "context.getString(R.stri…vol_black_listed_message)");
        super(new b(nVar, string4));
        this.f32336l = testFlowActivity;
        this.f32337m = cVar;
        this.f32338n = k.f33897a.b(SetUpPhoneBlacklistedAbsVolContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32338n;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.absvol.blacklist.SetUpPhoneBlacklistedAbsVolContentSection");
        h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.view.FooterSection");
        ((FooterSection) aVar3).b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.absvol.blacklist.PhoneBlacklistedAbsVolStep$setupFooterViews$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m666invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m666invoke() {
                TestFlowActivity testFlowActivity = this.this$0.f32336l;
                if (testFlowActivity == null) {
                    testFlowActivity = null;
                }
                if (testFlowActivity != null) {
                    testFlowActivity.finish();
                }
            }
        });
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        c cVar = this.f32337m;
        cVar.getClass();
        ((d) cVar.c).a(new W(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), cVar.f2770b)), null);
    }
}
