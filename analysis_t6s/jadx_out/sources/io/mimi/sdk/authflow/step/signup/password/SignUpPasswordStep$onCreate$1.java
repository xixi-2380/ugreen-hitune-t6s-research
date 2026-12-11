package io.mimi.sdk.authflow.step.signup.password;

import Eb.f;
import Ja.p;
import android.os.Bundle;
import com.bumptech.glide.e;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.i;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpPasswordStep$onCreate$1 extends FunctionReferenceImpl implements Function2 {
    public SignUpPasswordStep$onCreate$1(Object obj) {
        super(2, obj, a.class, "nextBtnPressed", "nextBtnPressed(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return m.f33901a;
    }

    public final void invoke(String p3, String p10) {
        e eVar;
        h.g(p3, "p0");
        h.g(p10, "p1");
        a aVar = (a) this.receiver;
        Na.c cVar = aVar.k;
        aVar.j.getClass();
        boolean zMatches = io.mimi.sdk.ux.util.e.f32615a.matcher(p3).matches();
        if (p3.length() != 0 && zMatches) {
            eVar = !p3.equals(p10) ? c.f31284d : d.f31285d;
        } else {
            eVar = b.f31283d;
        }
        if (eVar instanceof b) {
            SignUpPasswordContentSection signUpPasswordContentSection = aVar.f31282m;
            if (signUpPasswordContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            f fVar = signUpPasswordContentSection.f31277g;
            if (fVar == null) {
                h.n("binding");
                throw null;
            }
            ((TextInputLayout) fVar.f1382f).setError(signUpPasswordContentSection.f32602a.getContext().getString(R.string.mimi_signup_password_input_field_password_footer));
            cVar.a(Na.b.c);
            return;
        }
        if (eVar instanceof c) {
            SignUpPasswordContentSection signUpPasswordContentSection2 = aVar.f31282m;
            if (signUpPasswordContentSection2 == null) {
                h.n("contentSection");
                throw null;
            }
            f fVar2 = signUpPasswordContentSection2.f31277g;
            if (fVar2 == null) {
                h.n("binding");
                throw null;
            }
            ((TextInputLayout) fVar2.f1380d).setError(signUpPasswordContentSection2.f32602a.getContext().getString(R.string.mimi_validation_error_password_match));
            cVar.a(Na.b.f3824d);
            return;
        }
        if (eVar instanceof d) {
            Na.a aVar2 = aVar.f31280i;
            aVar2.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) aVar2.f3822a).a(new p(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
            Bundle bundle = aVar.d().c().f32593d;
            if (p3.length() > 0) {
                bundle.putString("pass", p3);
            }
            aVar.d().j(i.f32578a);
            io.mimi.sdk.ux.flow.p pVarC = aVar.d().c();
            pVarC.getClass();
            h.g(bundle, "<set-?>");
            pVarC.f32593d = bundle;
        }
    }
}
