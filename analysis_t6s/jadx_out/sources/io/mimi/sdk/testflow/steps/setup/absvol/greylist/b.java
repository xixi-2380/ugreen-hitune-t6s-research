package io.mimi.sdk.testflow.steps.setup.absvol.greylist;

import Db.X;
import Db.l0;
import Ib.c;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.lang.ref.WeakReference;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Hb.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f32341p = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f32342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f32343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1944d f32344n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference f32345o;

    public b(TestFlowActivity testFlowActivity, c cVar, c cVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string, "context.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string, 4);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_absvol_grey_listed_header);
        h.f(string2, "context.getString(R.stri…bsvol_grey_listed_header)");
        n nVar = new n(qVar, string2, null, 28);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_setup_absvol_grey_listed_message);
        h.f(string3, "context.getString(R.stri…svol_grey_listed_message)");
        super(new Hb.b(nVar, string3));
        this.f32342l = cVar;
        this.f32343m = cVar2;
        this.f32344n = k.f33897a.b(SetUpPhoneGreylistedAbsVolContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32344n;
    }

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d e() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.absvol.greylist.SetUpPhoneGreylistedAbsVolContentSection");
        PhoneGreyListedAbsVolStep$setupContentViews$1 phoneGreyListedAbsVolStep$setupContentViews$1 = new PhoneGreyListedAbsVolStep$setupContentViews$1(this);
        PhoneGreyListedAbsVolStep$setupContentViews$2 phoneGreyListedAbsVolStep$setupContentViews$2 = new PhoneGreyListedAbsVolStep$setupContentViews$2(this);
        View viewB = ((SetUpPhoneGreylistedAbsVolContentSection) aVar2).b();
        int i3 = R.id.include_bottomButtons;
        View viewT = d.t(R.id.include_bottomButtons, viewB);
        if (viewT != null) {
            Eb.b bVarB = Eb.b.b(viewT);
            if (((ImageView) d.t(R.id.phoneGreylistedIcon, viewB)) != null) {
                Button button = (Button) bVarB.f1359d;
                button.setText(button.getContext().getString(R.string.mimi_flow_setup_absvol_grey_listed_action_details));
                button.setOnClickListener(new io.mimi.sdk.testflow.steps.explanation.a(phoneGreyListedAbsVolStep$setupContentViews$1, 2));
                Button button2 = (Button) bVarB.c;
                button2.setText(button2.getContext().getString(R.string.mimi_generic_action_continue));
                button2.setOnClickListener(new io.mimi.sdk.testflow.steps.explanation.a(phoneGreyListedAbsVolStep$setupContentViews$2, 3));
                return;
            }
            i3 = R.id.phoneGreylistedIcon;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        this.f32345o = new WeakReference(stepFragment);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        c cVar = this.f32342l;
        cVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) cVar.c).a(new X(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), cVar.f2770b)), null);
    }
}
