package io.mimi.sdk.authflow.step.signup.result;

import Db.h0;
import Db.i0;
import Db.k0;
import Eb.f;
import Na.c;
import Qa.b;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.h;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.p;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import p031c5.e;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ y[] f31290q = {k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f31291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f31292i;
    public final i0 j;
    public final h0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC1944d f31293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SignUpResultContentSection f31294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f31295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f31296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f31297p;

    public a() {
        k0 k0Var = new k0(2);
        c cVar = new c(5);
        i0 i0Var = new i0(7);
        h0 h0Var = new h0(6);
        super(null);
        this.f31291h = k0Var;
        this.f31292i = cVar;
        this.j = i0Var;
        this.k = h0Var;
        this.f31293l = k.f33897a.b(SignUpResultContentSection.class);
        e eVar = b.f4319b;
    }

    public static final void p(a aVar, Integer num) {
        if (num != null) {
            aVar.d().j(h.c);
            aVar.d().c().f32593d.putInt("signup_email_error", num.intValue());
        } else {
            aVar.f31291h.a();
            aVar.d().j(i.f32578a);
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f31293l;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        kotlin.jvm.internal.h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection");
        SignUpResultContentSection signUpResultContentSection = (SignUpResultContentSection) aVar2;
        this.f31294m = signUpResultContentSection;
        SignUpResultStep$onCreate$1 signUpResultStep$onCreate$1 = new SignUpResultStep$onCreate$1(this);
        final SignUpResultStep$onCreate$2 signUpResultStep$onCreate$2 = new SignUpResultStep$onCreate$2(this);
        signUpResultContentSection.c(false, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection$initializeViews$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                return signUpResultStep$onCreate$2.invoke(null);
            }
        });
        signUpResultContentSection.f31286d = signUpResultStep$onCreate$2;
        View viewB = signUpResultContentSection.b();
        int i3 = R.id.exitBtn;
        Button button = (Button) d.t(R.id.exitBtn, viewB);
        if (button != null) {
            i3 = R.id.openEmailBtn;
            Button button2 = (Button) d.t(R.id.openEmailBtn, viewB);
            if (button2 != null) {
                i3 = R.id.skipBtn;
                Button button3 = (Button) d.t(R.id.skipBtn, viewB);
                if (button3 != null) {
                    i3 = R.id.tryAgainBtn;
                    Button button4 = (Button) d.t(R.id.tryAgainBtn, viewB);
                    if (button4 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewB;
                        signUpResultContentSection.f31287e = new f((ViewGroup) constraintLayout, (View) button, (View) button2, (View) button3, (View) button4, 10);
                        signUpResultContentSection.f31288f = Eb.a.a(constraintLayout);
                        f fVar = signUpResultContentSection.f31287e;
                        if (fVar == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                        io.mimi.sdk.ux.util.e.c((Button) fVar.c, new SignUpResultContentSection$initializeViews$2$1(signUpResultContentSection));
                        io.mimi.sdk.ux.util.e.c((Button) fVar.f1382f, signUpResultStep$onCreate$1);
                        io.mimi.sdk.ux.util.e.c((Button) fVar.f1381e, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection$initializeViews$2$2
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Object invoke() {
                                return signUpResultStep$onCreate$2.invoke(null);
                            }
                        });
                        io.mimi.sdk.ux.util.e.c((Button) fVar.f1380d, new SignUpResultContentSection$initializeViews$2$3(signUpResultContentSection));
                        String string = d().c().f32593d.getString("user_name");
                        if (string == null) {
                            string = "";
                        }
                        this.f31295n = string;
                        String string2 = d().c().f32593d.getString("user_email");
                        if (string2 == null) {
                            string2 = "";
                        }
                        this.f31296o = string2;
                        String string3 = d().c().f32593d.getString("pass");
                        this.f31297p = string3 != null ? string3 : "";
                        q();
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    public final void q() {
        String str = this.f31296o;
        if (str == null) {
            kotlin.jvm.internal.h.n("email");
            throw null;
        }
        if (str.length() > 0) {
            String str2 = this.f31297p;
            if (str2 == null) {
                kotlin.jvm.internal.h.n("pass");
                throw null;
            }
            if (str2.length() > 0) {
                c cVar = this.f31292i;
                cVar.getClass();
                ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new Ja.h(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
                D.A(this, null, null, new SignUpResultStep$registerUser$1(this, null), 3);
            }
        }
    }
}
