package io.mimi.sdk.authflow.step.login;

import Db.h0;
import Db.i0;
import Db.j0;
import Db.k0;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.p;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ y[] f31233t = {k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f31234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f31235i;
    public final i0 j;
    public final p192p2.d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Na.a f31236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k0 f31237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h0 f31238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p206q2.a f31239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f31240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Na.c f31241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC1944d f31242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LoginContentSection f31243s;

    public a(b bVar) {
        j0 j0Var = new j0(4);
        i0 i0Var = new i0(4);
        p192p2.d dVar = new p192p2.d(21);
        Na.a aVar = new Na.a(2);
        k0 k0Var = new k0(5);
        h0 h0Var = new h0(4);
        p206q2.a aVar2 = new p206q2.a(21);
        i0 i0Var2 = new i0(5);
        Na.c cVar = new Na.c(3);
        super(null);
        this.f31234h = bVar;
        this.f31235i = j0Var;
        this.j = i0Var;
        this.k = dVar;
        this.f31236l = aVar;
        this.f31237m = k0Var;
        this.f31238n = h0Var;
        this.f31239o = aVar2;
        this.f31240p = i0Var2;
        this.f31241q = cVar;
        this.f31242r = k.f33897a.b(LoginContentSection.class);
        p031c5.e eVar = Qa.b.f4319b;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f31242r;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.login.LoginContentSection");
        LoginContentSection loginContentSection = (LoginContentSection) aVar2;
        this.f31243s = loginContentSection;
        LoginStep$onCreate$1 loginStep$onCreate$1 = new LoginStep$onCreate$1(this);
        final LoginStep$onCreate$2 loginStep$onCreate$2 = new LoginStep$onCreate$2(this);
        p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.authflow.step.login.LoginStep$onCreate$3
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m545invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m545invoke() {
                a aVar5 = this.this$0;
                y[] yVarArr = a.f31233t;
                aVar5.d().j(io.mimi.sdk.ux.flow.h.c);
            }
        };
        b data = this.f31234h;
        h.g(data, "data");
        loginContentSection.c(false, aVar4);
        loginContentSection.f31229f = loginStep$onCreate$1;
        Eb.f fVarA = Eb.f.a(loginContentSection.b());
        loginContentSection.f31230g = fVarA;
        loginContentSection.f31231h = (Eb.b) fVarA.c;
        View viewB = loginContentSection.b();
        int i3 = R.id.activityIndicator;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.activityIndicator, viewB);
        if (lottieAnimationView != null) {
            i3 = R.id.forgotPasswordButton;
            Button button = (Button) p095h3.d.t(R.id.forgotPasswordButton, viewB);
            if (button != null) {
                i3 = R.id.loginButton;
                Button button2 = (Button) p095h3.d.t(R.id.loginButton, viewB);
                if (button2 != null) {
                    i3 = R.id.loginEmail;
                    EditText editText = (EditText) p095h3.d.t(R.id.loginEmail, viewB);
                    if (editText != null) {
                        i3 = R.id.loginEmailWrapper;
                        TextInputLayout textInputLayout = (TextInputLayout) p095h3.d.t(R.id.loginEmailWrapper, viewB);
                        if (textInputLayout != null) {
                            i3 = R.id.loginPassword;
                            EditText editText2 = (EditText) p095h3.d.t(R.id.loginPassword, viewB);
                            if (editText2 != null) {
                                i3 = R.id.loginPasswordWrapper;
                                TextInputLayout textInputLayout2 = (TextInputLayout) p095h3.d.t(R.id.loginPasswordWrapper, viewB);
                                if (textInputLayout2 != null) {
                                    final Ka.b bVar = new Ka.b((ConstraintLayout) viewB, lottieAnimationView, button, button2, editText, textInputLayout, editText2, textInputLayout2);
                                    loginContentSection.f31232i = bVar;
                                    Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                                    io.mimi.sdk.ux.util.e.a(button, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.login.LoginContentSection$initializeViews$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Object invoke() {
                                            bVar.f3110g.setText("");
                                            return loginStep$onCreate$2.invoke();
                                        }
                                    });
                                    io.mimi.sdk.authflow.util.c.a(editText);
                                    io.mimi.sdk.ux.util.e.a(button2, new LoginContentSection$initializeViews$1$2(loginContentSection));
                                    Pair[] pairArr = {new Pair(editText, textInputLayout), new Pair(editText2, textInputLayout2)};
                                    for (int i10 = 0; i10 < 2; i10++) {
                                        Pair pair = pairArr[i10];
                                        EditText view = (EditText) pair.component1();
                                        TextInputLayout wrapper = (TextInputLayout) pair.component2();
                                        h.f(wrapper, "wrapper");
                                        h.f(view, "view");
                                        loginContentSection.d(view, wrapper);
                                    }
                                    String str = data.f31244a;
                                    if (str != null) {
                                        bVar.f3108e.setText(str);
                                    }
                                    String str2 = data.f31245b;
                                    if (str2 != null) {
                                        bVar.f3110g.setText(str2);
                                    }
                                    Eb.f fVar = loginContentSection.f31230g;
                                    if (fVar == null) {
                                        h.n("headerBinding");
                                        throw null;
                                    }
                                    ((TextView) fVar.f1381e).setText(loginContentSection.f32602a.getContext().getString(R.string.mimi_login_title));
                                    Pattern pattern2 = io.mimi.sdk.ux.util.e.f32615a;
                                    Eb.b bVar2 = loginContentSection.f31231h;
                                    if (bVar2 == null) {
                                        h.n("errorBinding");
                                        throw null;
                                    }
                                    io.mimi.sdk.ux.util.e.a((CardView) bVar2.f1359d, new LoginContentSection$initializeViews$2(loginContentSection));
                                    p051dc.a aVar5 = new p051dc.a() { // from class: io.mimi.sdk.authflow.step.login.LoginStep$onCreate$4
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m546invoke();
                                            return m.f33901a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m546invoke() {
                                            a aVar6 = this.this$0;
                                            if (aVar6.f31234h.c) {
                                                return;
                                            }
                                            j0 j0Var = aVar6.f31235i;
                                            j0Var.getClass();
                                            Ja.b bVar3 = new Ja.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.N(new Pair("flow", "login"))));
                                            io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a;
                                            dVar.getClass();
                                            dVar.a(bVar3, bVar3.a());
                                        }
                                    };
                                    if (d().f32570b.f32589d) {
                                        aVar5.invoke();
                                    }
                                    Na.a aVar6 = this.f31236l;
                                    aVar6.getClass();
                                    ((io.mimi.sdk.core.internal.analytics.d) aVar6.f3822a).a(new Ja.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void i() {
        boolean z10 = d().c() instanceof io.mimi.sdk.authflow.step.password.input.a;
        boolean zContainsKey = d().c().f32593d.containsKey("login_success");
        boolean z11 = this.f31234h.c;
        this.k.getClass();
        if (zContainsKey || (!zContainsKey && !z11 && !z10)) {
            i0 i0Var = this.j;
            i0Var.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new Ja.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.N(new Pair("flow", "login")))), null);
        }
        super.i();
    }
}
