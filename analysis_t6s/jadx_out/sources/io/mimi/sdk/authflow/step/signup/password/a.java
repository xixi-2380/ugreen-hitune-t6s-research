package io.mimi.sdk.authflow.step.signup.password;

import Db.k0;
import Eb.f;
import Ja.o;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.p;
import io.mimi.sdk.ux.util.e;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f31278n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f31279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Na.a f31280i;
    public final w2.c j;
    public final Na.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC1944d f31281l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SignUpPasswordContentSection f31282m;

    public a() {
        k0 k0Var = new k0(7);
        Na.a aVar = new Na.a(4);
        w2.c cVar = new w2.c(21);
        Na.c cVar2 = new Na.c(0);
        super(null);
        this.f31279h = k0Var;
        this.f31280i = aVar;
        this.j = cVar;
        this.k = cVar2;
        this.f31281l = k.f33897a.b(SignUpPasswordContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f31281l;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.signup.password.SignUpPasswordContentSection");
        SignUpPasswordContentSection signUpPasswordContentSection = (SignUpPasswordContentSection) aVar2;
        this.f31282m = signUpPasswordContentSection;
        SignUpPasswordStep$onCreate$1 signUpPasswordStep$onCreate$1 = new SignUpPasswordStep$onCreate$1(this);
        signUpPasswordContentSection.c(true, new SignUpPasswordStep$onCreate$2(this));
        f fVarA = f.a(signUpPasswordContentSection.b());
        ArrayList arrayList = signUpPasswordContentSection.c;
        if (arrayList == null) {
            h.n("keyboardAwareViews");
            throw null;
        }
        TextView textView = (TextView) fVarA.f1380d;
        arrayList.add(textView);
        ((TextView) fVarA.f1381e).setText(R.string.mimi_signup_title);
        textView.setText(R.string.mimi_signup_password_input_prompt);
        signUpPasswordContentSection.f31276f = signUpPasswordStep$onCreate$1;
        View viewB = signUpPasswordContentSection.b();
        int i3 = R.id.signupConfirmPassword;
        EditText editText = (EditText) p095h3.d.t(R.id.signupConfirmPassword, viewB);
        if (editText != null) {
            i3 = R.id.signupConfirmPasswordWrapper;
            TextInputLayout textInputLayout = (TextInputLayout) p095h3.d.t(R.id.signupConfirmPasswordWrapper, viewB);
            if (textInputLayout != null) {
                i3 = R.id.signupPassword;
                EditText editText2 = (EditText) p095h3.d.t(R.id.signupPassword, viewB);
                if (editText2 != null) {
                    i3 = R.id.signupPasswordNextBtn;
                    Button button = (Button) p095h3.d.t(R.id.signupPasswordNextBtn, viewB);
                    if (button != null) {
                        i3 = R.id.signupPasswordWrapper;
                        TextInputLayout textInputLayout2 = (TextInputLayout) p095h3.d.t(R.id.signupPasswordWrapper, viewB);
                        if (textInputLayout2 != null) {
                            signUpPasswordContentSection.f31277g = new f((ConstraintLayout) viewB, editText, textInputLayout, editText2, button, textInputLayout2);
                            Pattern pattern = e.f32615a;
                            e.c(button, new SignUpPasswordContentSection$initializeViews$2$1(signUpPasswordContentSection));
                            textInputLayout2.setHelperText(signUpPasswordContentSection.f32602a.getContext().getString(R.string.mimi_signup_password_input_field_password_footer));
                            k0 k0Var = this.f31279h;
                            k0Var.getClass();
                            ((io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a).a(new o(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }
}
