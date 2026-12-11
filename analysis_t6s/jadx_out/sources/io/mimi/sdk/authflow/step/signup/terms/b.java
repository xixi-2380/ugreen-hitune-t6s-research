package io.mimi.sdk.authflow.step.signup.terms;

import Db.j0;
import Db.k0;
import Eb.f;
import F9.C0214q;
import Ja.i;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.p;
import io.mimi.sdk.ux.util.e;
import io.mimi.sdk.ux.widget.StyledTextView;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f31306l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f31307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k0 f31308i;
    public final InterfaceC1944d j;
    public SignUpTermsContentSection k;

    public b() {
        j0 j0Var = new j0(7);
        k0 k0Var = new k0(8);
        super(null);
        this.f31307h = j0Var;
        this.f31308i = k0Var;
        this.j = k.f33897a.b(SignUpTermsContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.j;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection");
        final SignUpTermsContentSection signUpTermsContentSection = (SignUpTermsContentSection) aVar2;
        this.k = signUpTermsContentSection;
        SignUpTermsStep$onCreate$1 signUpTermsStep$onCreate$1 = new SignUpTermsStep$onCreate$1(this);
        SignUpTermsStep$onCreate$2 signUpTermsStep$onCreate$2 = new SignUpTermsStep$onCreate$2(this);
        signUpTermsContentSection.c(true, new SignUpTermsStep$onCreate$3(this));
        signUpTermsContentSection.f31298d = signUpTermsStep$onCreate$2;
        f fVarA = f.a(signUpTermsContentSection.b());
        signUpTermsContentSection.f31302h = fVarA;
        Eb.b bVar = (Eb.b) fVarA.c;
        signUpTermsContentSection.f31303i = bVar;
        Pattern pattern = e.f32615a;
        e.c((CardView) bVar.f1359d, new SignUpTermsContentSection$initializeViews$1(signUpTermsContentSection));
        f fVar = signUpTermsContentSection.f31302h;
        if (fVar == null) {
            h.n("headerBinding");
            throw null;
        }
        ((TextView) fVar.f1381e).setText(R.string.mimi_signup_title);
        ((TextView) fVar.f1380d).setVisibility(8);
        View viewB = signUpTermsContentSection.b();
        int i3 = R.id._consentFooterTV;
        TextView textView = (TextView) d.t(R.id._consentFooterTV, viewB);
        if (textView != null) {
            i3 = R.id.intro;
            TextView textView2 = (TextView) d.t(R.id.intro, viewB);
            if (textView2 != null) {
                i3 = R.id.signupFinishBtn;
                Button button = (Button) d.t(R.id.signupFinishBtn, viewB);
                if (button != null) {
                    signUpTermsContentSection.j = new Eb.a((NestedScrollView) viewB, textView, textView2, button, 7);
                    e.c(button, signUpTermsStep$onCreate$1);
                    Eb.a aVar4 = signUpTermsContentSection.j;
                    if (aVar4 == null) {
                        h.n("binding");
                        throw null;
                    }
                    NestedScrollView nestedScrollView = (NestedScrollView) aVar4.f1354b;
                    int i10 = R.id.termsOfUseBodyTextView;
                    StyledTextView styledTextView = (StyledTextView) d.t(R.id.termsOfUseBodyTextView, nestedScrollView);
                    if (styledTextView != null) {
                        i10 = R.id.termsOfUseCard;
                        CardView cardView = (CardView) d.t(R.id.termsOfUseCard, nestedScrollView);
                        if (cardView != null) {
                            i10 = R.id.termsOfUseCheckBox;
                            CheckBox checkBox = (CheckBox) d.t(R.id.termsOfUseCheckBox, nestedScrollView);
                            if (checkBox != null) {
                                i10 = R.id.termsOfUseCheckTextView;
                                TextView textView3 = (TextView) d.t(R.id.termsOfUseCheckTextView, nestedScrollView);
                                if (textView3 != null) {
                                    i10 = R.id.termsOfUseLayout;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.t(R.id.termsOfUseLayout, nestedScrollView);
                                    if (constraintLayout != null) {
                                        i10 = R.id.yourConsentBodyTextView;
                                        StyledTextView styledTextView2 = (StyledTextView) d.t(R.id.yourConsentBodyTextView, nestedScrollView);
                                        if (styledTextView2 != null) {
                                            i10 = R.id.yourConsentCard;
                                            CardView cardView2 = (CardView) d.t(R.id.yourConsentCard, nestedScrollView);
                                            if (cardView2 != null) {
                                                i10 = R.id.yourConsentCheckBox;
                                                CheckBox checkBox2 = (CheckBox) d.t(R.id.yourConsentCheckBox, nestedScrollView);
                                                if (checkBox2 != null) {
                                                    i10 = R.id.yourConsentCheckTextView;
                                                    TextView textView4 = (TextView) d.t(R.id.yourConsentCheckTextView, nestedScrollView);
                                                    if (textView4 != null) {
                                                        i10 = R.id.yourConsentLayout;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.t(R.id.yourConsentLayout, nestedScrollView);
                                                        if (constraintLayout2 != null) {
                                                            signUpTermsContentSection.k = new C0214q(nestedScrollView, styledTextView, cardView, checkBox, textView3, constraintLayout, styledTextView2, cardView2, checkBox2, textView4, constraintLayout2);
                                                            constraintLayout2.setEnabled(false);
                                                            constraintLayout.setEnabled(false);
                                                            styledTextView2.setOnLinkClick(new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$1
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m557invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m557invoke() {
                                                                    SignUpTermsContentSection signUpTermsContentSection2 = signUpTermsContentSection;
                                                                    signUpTermsContentSection2.f31299e = true;
                                                                    Context context = signUpTermsContentSection2.f32602a.getContext();
                                                                    h.f(context, "view.context");
                                                                    context.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse("https://www.mimi.io/en/privacy/")), null);
                                                                }
                                                            });
                                                            styledTextView.setOnLinkClick(new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$2
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m559invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m559invoke() {
                                                                    SignUpTermsContentSection signUpTermsContentSection2 = signUpTermsContentSection;
                                                                    signUpTermsContentSection2.f31300f = true;
                                                                    Context context = signUpTermsContentSection2.f32602a.getContext();
                                                                    h.f(context, "view.context");
                                                                    context.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse("https://www.mimi.io/en/terms/")), null);
                                                                }
                                                            });
                                                            checkBox2.setOnCheckedChangeListener(new a(signUpTermsContentSection, 0));
                                                            checkBox.setOnCheckedChangeListener(new a(signUpTermsContentSection, 1));
                                                            e.a(cardView, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$5
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m560invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m560invoke() {
                                                                    SignUpTermsContentSection.d(signUpTermsContentSection);
                                                                }
                                                            });
                                                            e.a(styledTextView, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$6
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m561invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m561invoke() {
                                                                    SignUpTermsContentSection.d(signUpTermsContentSection);
                                                                }
                                                            });
                                                            e.a(textView3, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$7
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m562invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m562invoke() {
                                                                    SignUpTermsContentSection.d(signUpTermsContentSection);
                                                                }
                                                            });
                                                            e.a(cardView2, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$8
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m563invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m563invoke() {
                                                                    SignUpTermsContentSection.e(signUpTermsContentSection);
                                                                }
                                                            });
                                                            e.a(styledTextView2, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$9
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m564invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m564invoke() {
                                                                    SignUpTermsContentSection.e(signUpTermsContentSection);
                                                                }
                                                            });
                                                            e.a(textView4, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.terms.SignUpTermsContentSection$initializeViews$3$10
                                                                {
                                                                    super(0);
                                                                }

                                                                @Override // p051dc.a
                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                    m558invoke();
                                                                    return m.f33901a;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                public final void m558invoke() {
                                                                    SignUpTermsContentSection.e(signUpTermsContentSection);
                                                                }
                                                            });
                                                            j0 j0Var = this.f31307h;
                                                            j0Var.getClass();
                                                            ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new i(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(nestedScrollView.getResources().getResourceName(i10)));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        int i3 = d().c().f32593d.getInt("signup_email_error", -1);
        if (i3 > -1) {
            SignUpTermsContentSection signUpTermsContentSection = this.k;
            if (signUpTermsContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            Eb.b bVar = signUpTermsContentSection.f31303i;
            if (bVar == null) {
                h.n("errorBinding");
                throw null;
            }
            CardView cardView = (CardView) bVar.f1359d;
            ((TextView) bVar.c).setText(i3);
            io.mimi.sdk.authflow.util.b.a(cardView, 1.0f);
            d().c().f32593d.remove("signup_email_error");
        }
    }
}
