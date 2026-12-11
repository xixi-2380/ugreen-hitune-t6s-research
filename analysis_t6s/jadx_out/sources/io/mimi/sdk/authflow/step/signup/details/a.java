package io.mimi.sdk.authflow.step.signup.details;

import Db.i0;
import Db.j0;
import Eb.f;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.imagepipeline.nativecode.b;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.p;
import io.mimi.sdk.ux.util.e;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;
import p095h3.d;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f31270n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f31271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f31272i;
    public final c j;
    public final Na.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC1944d f31273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SignUpDetailsContentSection f31274m;

    public a() {
        i0 i0Var = new i0(6);
        j0 j0Var = new j0(6);
        c cVar = new c();
        Na.c cVar2 = new Na.c(0);
        super(null);
        this.f31271h = i0Var;
        this.f31272i = j0Var;
        this.j = cVar;
        this.k = cVar2;
        this.f31273l = k.f33897a.b(SignUpDetailsContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f31273l;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.signup.details.SignUpDetailsContentSection");
        SignUpDetailsContentSection signUpDetailsContentSection = (SignUpDetailsContentSection) aVar2;
        this.f31274m = signUpDetailsContentSection;
        SignUpDetailsStep$onCreate$1 signUpDetailsStep$onCreate$1 = new SignUpDetailsStep$onCreate$1(this);
        signUpDetailsContentSection.c(true, new SignUpDetailsStep$onCreate$2(this));
        signUpDetailsContentSection.f31268f = signUpDetailsStep$onCreate$1;
        f fVarA = f.a(signUpDetailsContentSection.b());
        ((TextView) fVarA.f1381e).setText(R.string.mimi_signup_title);
        ((TextView) fVarA.f1380d).setText(R.string.mimi_signup_detail_input_prompt);
        View viewB = signUpDetailsContentSection.b();
        int i3 = R.id.signupDetailsNextBtn;
        Button button = (Button) d.t(R.id.signupDetailsNextBtn, viewB);
        if (button != null) {
            i3 = R.id.signupEmail;
            EditText editText = (EditText) d.t(R.id.signupEmail, viewB);
            if (editText != null) {
                i3 = R.id.signupEmailWrapper;
                TextInputLayout textInputLayout = (TextInputLayout) d.t(R.id.signupEmailWrapper, viewB);
                if (textInputLayout != null) {
                    i3 = R.id.signupName;
                    EditText editText2 = (EditText) d.t(R.id.signupName, viewB);
                    if (editText2 != null) {
                        i3 = R.id.signupNameWrapper;
                        if (((TextInputLayout) d.t(R.id.signupNameWrapper, viewB)) != null) {
                            signUpDetailsContentSection.f31269g = new Eb.a((ConstraintLayout) viewB, button, editText, textInputLayout, editText2);
                            Pattern pattern = e.f32615a;
                            e.c(button, new SignUpDetailsContentSection$initializeViews$2$1(signUpDetailsContentSection));
                            io.mimi.sdk.authflow.util.c.a(editText);
                            i0 i0Var = this.f31271h;
                            i0Var.getClass();
                            ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new Ja.k(b.q0("io.mimi.sdk.authflow", E.J())), null);
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        Bundle bundle = d().c().f32593d;
        if (bundle.containsKey("signup_email_error")) {
            SignUpDetailsContentSection signUpDetailsContentSection = this.f31274m;
            if (signUpDetailsContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            Eb.a aVar = signUpDetailsContentSection.f31269g;
            if (aVar == null) {
                h.n("binding");
                throw null;
            }
            ((TextInputLayout) aVar.f1355d).setError(signUpDetailsContentSection.f32602a.getContext().getString(R.string.mimi_signup_error_accountexists));
            bundle.remove("signup_email_error");
        }
    }
}
