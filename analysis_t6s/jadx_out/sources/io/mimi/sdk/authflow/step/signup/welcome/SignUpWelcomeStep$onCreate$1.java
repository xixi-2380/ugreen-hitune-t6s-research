package io.mimi.sdk.authflow.step.signup.welcome;

import io.mimi.sdk.ux.flow.d;
import io.mimi.sdk.ux.flow.e;
import io.mimi.sdk.ux.flow.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpWelcomeStep$onCreate$1 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpWelcomeStep$onCreate$1(Object obj) {
        super(0, obj, a.class, "loginBtnPressed", "loginBtnPressed()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m568invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m568invoke() {
        a aVar = (a) this.receiver;
        int i3 = a.f31310l;
        aVar.getClass();
        d dVarM = b.M(null, null, true);
        e eVarD = aVar.d();
        o oVar = eVarD.f32570b;
        List list = oVar.f32587a;
        if (list.isEmpty()) {
            throw new IllegalStateException("SubFlows may only started on top of an existing flow");
        }
        eVarD.m(dVarM, 0);
        list.add(dVarM);
        oVar.f32588b = list.size() - 1;
        eVarD.a(eVarD.c());
    }
}
