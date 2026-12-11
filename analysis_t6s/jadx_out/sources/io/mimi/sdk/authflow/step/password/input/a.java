package io.mimi.sdk.authflow.step.password.input;

import Db.h0;
import Db.j0;
import Db.k0;
import Eb.b;
import Eb.f;
import Na.c;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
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

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f31256p = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f31257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f31258i;
    public final k0 j;
    public final c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Na.a f31259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p192p2.c f31260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1944d f31261n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ForgotPasswordContentSection f31262o;

    public a() {
        j0 j0Var = new j0(5);
        h0 h0Var = new h0(5);
        k0 k0Var = new k0(6);
        c cVar = new c(4);
        Na.a aVar = new Na.a(3);
        p192p2.c cVar2 = new p192p2.c();
        super(null);
        this.f31257h = j0Var;
        this.f31258i = h0Var;
        this.j = k0Var;
        this.k = cVar;
        this.f31259l = aVar;
        this.f31260m = cVar2;
        this.f31261n = k.f33897a.b(ForgotPasswordContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f31261n;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.password.input.ForgotPasswordContentSection");
        ForgotPasswordContentSection forgotPasswordContentSection = (ForgotPasswordContentSection) aVar2;
        this.f31262o = forgotPasswordContentSection;
        final ForgotPasswordStep$onCreate$1 forgotPasswordStep$onCreate$1 = new ForgotPasswordStep$onCreate$1(this);
        forgotPasswordContentSection.c(true, new ForgotPasswordStep$onCreate$2(this));
        f fVarA = f.a(forgotPasswordContentSection.b());
        forgotPasswordContentSection.f31254f = fVarA;
        ((TextView) fVarA.f1380d).setText(R.string.mimi_reset_email_tag);
        f fVar = forgotPasswordContentSection.f31254f;
        if (fVar == null) {
            h.n("headerBinding");
            throw null;
        }
        b bVar = (b) fVar.c;
        Pattern pattern = e.f32615a;
        e.a((CardView) bVar.f1359d, new ForgotPasswordContentSection$initializeViews$1(forgotPasswordContentSection));
        View viewB = forgotPasswordContentSection.b();
        int i3 = R.id.emailInput;
        AppCompatEditText appCompatEditText = (AppCompatEditText) d.t(R.id.emailInput, viewB);
        if (appCompatEditText != null) {
            i3 = R.id.emailInputWrapper;
            TextInputLayout textInputLayout = (TextInputLayout) d.t(R.id.emailInputWrapper, viewB);
            if (textInputLayout != null) {
                i3 = R.id.resetPasswordButton;
                Button button = (Button) d.t(R.id.resetPasswordButton, viewB);
                if (button != null) {
                    final Ka.a aVar4 = new Ka.a((ConstraintLayout) viewB, appCompatEditText, textInputLayout, button);
                    forgotPasswordContentSection.f31255g = aVar4;
                    forgotPasswordContentSection.d(appCompatEditText, textInputLayout);
                    e.a(button, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.password.input.ForgotPasswordContentSection$initializeViews$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Object invoke() {
                            aVar4.f3104b.clearFocus();
                            return forgotPasswordStep$onCreate$1.invoke(String.valueOf(aVar4.f3104b.getText()));
                        }
                    });
                    j0 j0Var = this.f31257h;
                    j0Var.getClass();
                    ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new Ma.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }
}
