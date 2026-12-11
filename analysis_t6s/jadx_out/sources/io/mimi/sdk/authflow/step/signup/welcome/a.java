package io.mimi.sdk.authflow.step.signup.welcome;

import Db.k0;
import Eb.f;
import Ja.b;
import Ja.n;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.p;
import io.mimi.sdk.ux.util.e;
import io.mimi.sdk.ux.widget.StyledTextView;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f31310l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Na.a f31311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k0 f31312i;
    public final Na.a j;
    public final InterfaceC1944d k;

    public a() {
        Na.a aVar = new Na.a(0);
        k0 k0Var = new k0(2);
        Na.a aVar2 = new Na.a(5);
        super(null);
        this.f31311h = aVar;
        this.f31312i = k0Var;
        this.j = aVar2;
        this.k = k.f33897a.b(SignUpWelcomeContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.k;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.signup.welcome.SignUpWelcomeContentSection");
        SignUpWelcomeContentSection signUpWelcomeContentSection = (SignUpWelcomeContentSection) aVar2;
        SignUpWelcomeStep$onCreate$1 signUpWelcomeStep$onCreate$1 = new SignUpWelcomeStep$onCreate$1(this);
        SignUpWelcomeStep$onCreate$2 signUpWelcomeStep$onCreate$2 = new SignUpWelcomeStep$onCreate$2(this);
        p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.welcome.SignUpWelcomeStep$onCreate$3
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m570invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m570invoke() {
                a aVar5 = this.this$0;
                int i3 = a.f31310l;
                aVar5.d().j(i.f32578a);
            }
        };
        signUpWelcomeContentSection.c(false, signUpWelcomeStep$onCreate$2);
        ((TextView) f.a(signUpWelcomeContentSection.b()).f1381e).setText(R.string.mimi_signup_title);
        View viewB = signUpWelcomeContentSection.b();
        int i3 = R.id._textView1;
        if (((TextView) d.t(R.id._textView1, viewB)) != null) {
            i3 = R.id._textView2;
            if (((TextView) d.t(R.id._textView2, viewB)) != null) {
                i3 = R.id._textView3;
                if (((TextView) d.t(R.id._textView3, viewB)) != null) {
                    i3 = R.id.loginTv;
                    StyledTextView styledTextView = (StyledTextView) d.t(R.id.loginTv, viewB);
                    if (styledTextView != null) {
                        i3 = R.id.nextBtn;
                        Button button = (Button) d.t(R.id.nextBtn, viewB);
                        if (button != null) {
                            e.c(styledTextView, signUpWelcomeStep$onCreate$1);
                            e.c(button, aVar4);
                            p051dc.a aVar5 = new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.welcome.SignUpWelcomeStep$onCreate$4
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m571invoke();
                                    return m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m571invoke() {
                                    Na.a aVar6 = this.this$0.f31311h;
                                    aVar6.getClass();
                                    b bVar = new b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.N(new Pair("flow", "signUp"))));
                                    io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) aVar6.f3822a;
                                    dVar.getClass();
                                    dVar.a(bVar, bVar.a());
                                }
                            };
                            if (d().f32570b.f32589d) {
                                aVar5.invoke();
                            }
                            if (d().c().f32593d.containsKey("login_success")) {
                                return;
                            }
                            Na.a aVar6 = this.j;
                            aVar6.getClass();
                            ((io.mimi.sdk.core.internal.analytics.d) aVar6.f3822a).a(new n(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void i() {
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.welcome.SignUpWelcomeStep$onDestroy$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m572invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m572invoke() {
                a aVar2 = this.this$0;
                int i3 = a.f31310l;
                if (aVar2.d().c().f32593d.containsKey("login_success")) {
                    return;
                }
                this.this$0.f31312i.a();
            }
        };
        if (d().i()) {
            aVar.invoke();
        }
        super.i();
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        if (d().c().f32593d.containsKey("login_success")) {
            d().j(io.mimi.sdk.ux.flow.h.c);
        }
    }
}
