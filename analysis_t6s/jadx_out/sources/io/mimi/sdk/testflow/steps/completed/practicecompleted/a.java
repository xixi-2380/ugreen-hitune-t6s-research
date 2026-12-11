package io.mimi.sdk.testflow.steps.completed.practicecompleted;

import Db.C0182j;
import Db.l0;
import Ib.b;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.steps.TitleSubtitleHeaderSection;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import io.mimi.sdk.ux.util.e;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.InterfaceC1944d;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends io.mimi.sdk.testflow.steps.completed.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f32236s = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ib.a f32237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ib.a f32238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC1944d f32239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC1944d f32240r;

    public a(TestFlowActivity testFlowActivity, Ib.a aVar, Ib.a aVar2, Ib.a aVar3, b bVar, b bVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_practice_feedback_complete_body);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_practice_title_complete);
        h.f(string2, "context.getString(R.stri…_practice_title_complete)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_practice_feedback_complete_title);
        h.f(string3, "context.getString(R.stri…_feedback_complete_title)");
        n nVar = new n(qVar, string3, null, 28);
        h.f(string, "getString(R.string.mimi_…e_feedback_complete_body)");
        super(new Hb.b(nVar, string), aVar3, bVar, bVar2);
        this.f32237o = aVar;
        this.f32238p = aVar2;
        l lVar = k.f33897a;
        this.f32239q = lVar.b(TitleSubtitleHeaderSection.class);
        this.f32240r = lVar.b(PracticeCompleteContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32240r;
    }

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d e() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d f() {
        return this.f32239q;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.completed.practicecompleted.PracticeCompleteContentSection");
        PracticeCompleteStep$onCreate$1 practiceCompleteStep$onCreate$1 = new PracticeCompleteStep$onCreate$1(this);
        PracticeCompleteStep$onCreate$2 practiceCompleteStep$onCreate$2 = new PracticeCompleteStep$onCreate$2(this);
        View viewB = ((PracticeCompleteContentSection) aVar2).b();
        View viewT = d.t(R.id.include_bottomButtons, viewB);
        if (viewT == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(R.id.include_bottomButtons)));
        }
        Eb.b bVarB = Eb.b.b(viewT);
        Button button = (Button) bVarB.c;
        Button button2 = (Button) bVarB.f1359d;
        button2.setText(R.string.mimi_flow_practice_complete_action_restart);
        e.a(button2, practiceCompleteStep$onCreate$1);
        button.setText(R.string.mimi_flow_practice_complete_action);
        e.a(button, practiceCompleteStep$onCreate$2);
        Ib.a aVar4 = this.f32238p;
        aVar4.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar4.f2765b).a(new C0182j(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar4.f2764a)), null);
    }
}
