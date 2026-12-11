package io.mimi.sdk.authflow.step.signup.terms;

import Db.k0;
import Ja.j;
import android.os.Bundle;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.p;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpTermsStep$onCreate$1 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpTermsStep$onCreate$1(Object obj) {
        super(0, obj, b.class, "finishBtnPressed", "finishBtnPressed()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m565invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m565invoke() {
        b bVar = (b) this.receiver;
        int i3 = b.f31306l;
        Bundle bundle = bVar.d().c().f32593d;
        bVar.d().j(i.f32578a);
        p pVarC = bVar.d().c();
        pVarC.getClass();
        h.g(bundle, "<set-?>");
        pVarC.f32593d = bundle;
        k0 k0Var = bVar.f31308i;
        k0Var.getClass();
        ((d) k0Var.f1021a).a(new j(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
    }
}
