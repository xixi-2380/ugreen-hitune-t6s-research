package io.mimi.sdk.authflow.step.password.input;

import Db.h0;
import Db.k0;
import La.b;
import Ma.e;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.analytics.d;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class ForgotPasswordStep$onCreate$1 extends FunctionReferenceImpl implements Function1 {
    public ForgotPasswordStep$onCreate$1(Object obj) {
        super(1, obj, a.class, "resetPasswordButtonPressed", "resetPasswordButtonPressed(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return m.f33901a;
    }

    public final void invoke(String p3) {
        h.g(p3, "p0");
        a aVar = (a) this.receiver;
        aVar.f31260m.getClass();
        if (!c.k(p3).equals(b.f3226b)) {
            ForgotPasswordContentSection forgotPasswordContentSection = aVar.f31262o;
            if (forgotPasswordContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            Ka.a aVar2 = forgotPasswordContentSection.f31255g;
            if (aVar2 == null) {
                h.n("binding");
                throw null;
            }
            aVar2.c.setError(forgotPasswordContentSection.f32602a.getContext().getString(R.string.mimi_validation_error_email));
            h0 h0Var = aVar.f31258i;
            h0Var.getClass();
            ((d) h0Var.f1012a).a(new e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
            return;
        }
        ForgotPasswordContentSection forgotPasswordContentSection2 = aVar.f31262o;
        if (forgotPasswordContentSection2 == null) {
            h.n("contentSection");
            throw null;
        }
        View view = forgotPasswordContentSection2.f32602a;
        Object systemService = view.getContext().getSystemService("input_method");
        h.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        ForgotPasswordContentSection forgotPasswordContentSection3 = aVar.f31262o;
        if (forgotPasswordContentSection3 == null) {
            h.n("contentSection");
            throw null;
        }
        forgotPasswordContentSection3.e();
        k0 k0Var = aVar.j;
        k0Var.getClass();
        ((d) k0Var.f1021a).a(new Ma.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
        D.A(aVar, null, null, new ForgotPasswordStep$resetPassword$1(aVar, p3, null), 3);
    }
}
