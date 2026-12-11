package io.mimi.sdk.testflow.steps.completed.sidecompleted;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import com.ugreen.iot.R;
import io.mimi.hte.EarSideType;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.util.d;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.util.e;
import java.util.Map;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends io.mimi.sdk.testflow.steps.completed.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f32242t = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final EarSideType f32243o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Map f32244p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ib.a f32245q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC1944d f32246r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TestSideCompletedContentSection f32247s;

    public b(TestFlowActivity testFlowActivity, EarSideType earSideType, Map hearingTestResults, Ib.a aVar, Ib.a aVar2, Ib.b bVar, Ib.b bVar2) {
        h.g(earSideType, "earSideType");
        h.g(hearingTestResults, "hearingTestResults");
        String string = testFlowActivity.getString(R.string.mimi_flow_test_complete_instruction);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_test_complete_title, d.a(earSideType, testFlowActivity));
        h.f(string2, "context.getString(\n     …ontext)\n                )");
        q qVar = new q(string2, 6);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_test_complete_header);
        h.f(string3, "context.getString(R.stri…low_test_complete_header)");
        n nVar = new n(qVar, string3, null, 28);
        h.f(string, "getString(R.string.mimi_…est_complete_instruction)");
        super(new Hb.b(nVar, string), aVar2, bVar, bVar2);
        this.f32243o = earSideType;
        this.f32244p = hearingTestResults;
        this.f32245q = aVar;
        this.f32246r = k.f33897a.b(TestSideCompletedContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32246r;
    }

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final /* bridge */ /* synthetic */ InterfaceC1944d e() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.completed.sidecompleted.TestSideCompletedContentSection");
        TestSideCompletedContentSection testSideCompletedContentSection = (TestSideCompletedContentSection) aVar2;
        this.f32247s = testSideCompletedContentSection;
        TestSideCompletedStep$onCreate$1 testSideCompletedStep$onCreate$1 = new TestSideCompletedStep$onCreate$1(this);
        TestSideCompletedStep$onCreate$2 testSideCompletedStep$onCreate$2 = new TestSideCompletedStep$onCreate$2(this);
        TestSideCompletedStep$onCreate$3 testSideCompletedStep$onCreate$3 = new TestSideCompletedStep$onCreate$3(this);
        View viewB = testSideCompletedContentSection.b();
        View viewT = p095h3.d.t(R.id.include_bottomButtons, viewB);
        if (viewT == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(R.id.include_bottomButtons)));
        }
        Eb.b bVarB = Eb.b.b(viewT);
        Button button = (Button) bVarB.c;
        Button button2 = (Button) bVarB.f1359d;
        button2.setText(R.string.mimi_flow_test_complete_action_restart);
        e.a(button2, testSideCompletedStep$onCreate$1);
        button.setText(R.string.mimi_generic_action_next);
        e.a(button, testSideCompletedStep$onCreate$2);
        testSideCompletedContentSection.c = testSideCompletedStep$onCreate$3;
    }
}
