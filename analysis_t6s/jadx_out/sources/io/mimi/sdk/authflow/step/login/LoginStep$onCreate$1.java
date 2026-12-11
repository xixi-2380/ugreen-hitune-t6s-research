package io.mimi.sdk.authflow.step.login;

import Db.i0;
import Db.k0;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class LoginStep$onCreate$1 extends FunctionReferenceImpl implements Function2 {
    public LoginStep$onCreate$1(Object obj) {
        super(2, obj, a.class, "loginButtonPressed", "loginButtonPressed(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return m.f33901a;
    }

    public final void invoke(String p3, String p10) {
        com.bumptech.glide.d dVar;
        h.g(p3, "p0");
        h.g(p10, "p1");
        a aVar = (a) this.receiver;
        i0 i0Var = aVar.f31240p;
        k0 k0Var = aVar.f31237m;
        k0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a).a(new Ja.c(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
        aVar.f31239o.getClass();
        boolean zEquals = p192p2.c.k(p3).equals(La.a.f3225b);
        boolean zN0 = q.N0(p10);
        if (zEquals && zN0) {
            dVar = e.f31250l;
        } else if (zN0) {
            dVar = f.f31251l;
        } else {
            dVar = zEquals ? d.f31249l : g.f31252l;
        }
        if (dVar instanceof g) {
            LoginContentSection loginContentSection = aVar.f31243s;
            if (loginContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            View view = loginContentSection.f32602a;
            Object systemService = view.getContext().getSystemService("input_method");
            h.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
            D.A(aVar, null, null, new LoginStep$authenticateUser$1(aVar, p3, p10, null), 3);
            return;
        }
        if (dVar instanceof e) {
            LoginContentSection loginContentSection2 = aVar.f31243s;
            if (loginContentSection2 == null) {
                h.n("contentSection");
                throw null;
            }
            Ka.b bVar = loginContentSection2.f31232i;
            if (bVar == null) {
                h.n("binding");
                throw null;
            }
            bVar.f3109f.setError(loginContentSection2.f32602a.getContext().getString(R.string.mimi_validation_error_email));
            LoginContentSection loginContentSection3 = aVar.f31243s;
            if (loginContentSection3 == null) {
                h.n("contentSection");
                throw null;
            }
            Ka.b bVar2 = loginContentSection3.f31232i;
            if (bVar2 == null) {
                h.n("binding");
                throw null;
            }
            bVar2.f3111h.setError(loginContentSection3.f32602a.getContext().getString(R.string.mimi_login_password_field_error));
            i0Var.a(c.f31247f);
            return;
        }
        if (dVar instanceof d) {
            LoginContentSection loginContentSection4 = aVar.f31243s;
            if (loginContentSection4 == null) {
                h.n("contentSection");
                throw null;
            }
            Ka.b bVar3 = loginContentSection4.f31232i;
            if (bVar3 == null) {
                h.n("binding");
                throw null;
            }
            bVar3.f3109f.setError(loginContentSection4.f32602a.getContext().getString(R.string.mimi_validation_error_email));
            i0Var.a(c.f31246e);
            return;
        }
        if (dVar instanceof f) {
            LoginContentSection loginContentSection5 = aVar.f31243s;
            if (loginContentSection5 == null) {
                h.n("contentSection");
                throw null;
            }
            Ka.b bVar4 = loginContentSection5.f31232i;
            if (bVar4 == null) {
                h.n("binding");
                throw null;
            }
            bVar4.f3111h.setError(loginContentSection5.f32602a.getContext().getString(R.string.mimi_login_password_field_error));
            i0Var.a(c.f31248g);
        }
    }
}
