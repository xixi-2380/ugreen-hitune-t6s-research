package io.mimi.sdk.authflow.step.login;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class LoginContentSection$initializeViews$1$2 extends FunctionReferenceImpl implements p051dc.a {
    public LoginContentSection$initializeViews$1$2(Object obj) {
        super(0, obj, LoginContentSection.class, "doLogin", "doLogin()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m542invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m542invoke() {
        LoginContentSection loginContentSection = (LoginContentSection) this.receiver;
        Ka.b bVar = loginContentSection.f31232i;
        if (bVar == null) {
            h.n("binding");
            throw null;
        }
        String string = bVar.f3108e.getText().toString();
        Ka.b bVar2 = loginContentSection.f31232i;
        if (bVar2 == null) {
            h.n("binding");
            throw null;
        }
        String string2 = bVar2.f3110g.getText().toString();
        Function2 function2 = loginContentSection.f31229f;
        if (function2 != null) {
            function2.invoke(string, string2);
        } else {
            h.n("loginPressed");
            throw null;
        }
    }
}
