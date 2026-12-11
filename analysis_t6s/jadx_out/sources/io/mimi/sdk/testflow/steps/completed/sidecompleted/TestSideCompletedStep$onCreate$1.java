package io.mimi.sdk.testflow.steps.completed.sidecompleted;

import com.journeyapps.barcodescanner.i;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class TestSideCompletedStep$onCreate$1 extends FunctionReferenceImpl implements p051dc.a {
    public TestSideCompletedStep$onCreate$1(Object obj) {
        super(0, obj, b.class, "restartTestClicked", "restartTestClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m650invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m650invoke() {
        TestSideCompletedContentSection testSideCompletedContentSection = ((b) this.receiver).f32247s;
        if (testSideCompletedContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        C1754g c1754g = new C1754g(testSideCompletedContentSection.f32602a.getContext(), R.style.Dialog_Mimi);
        c1754g.b(R.string.mimi_flow_test_complete_action_restart_confirmation_title);
        c1754g.a(R.string.mimi_flow_test_complete_action_restart_confirmation_message);
        c1754g.setPositiveButton(R.string.mimi_flow_test_complete_action_restart_confirmation_action, new i(testSideCompletedContentSection, 4));
        c1754g.setNegativeButton(R.string.mimi_generic_action_cancel, new a());
        DialogInterfaceC1755h dialogInterfaceC1755hCreate = c1754g.create();
        h.f(dialogInterfaceC1755hCreate, "Builder(view.context, io… }\n            }.create()");
        dialogInterfaceC1755hCreate.show();
    }
}
