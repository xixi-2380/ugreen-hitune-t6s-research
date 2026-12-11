package io.mimi.sdk.authflow.step.password.result;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.p;
import io.mimi.sdk.ux.util.e;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlinx.coroutines.D;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC1944d f31265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ForgotPasswordResultContentSection f31266i;

    public a() {
        super(null);
        this.f31265h = k.f33897a.b(ForgotPasswordResultContentSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f31265h;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.authflow.step.password.result.ForgotPasswordResultContentSection");
        ForgotPasswordResultContentSection forgotPasswordResultContentSection = (ForgotPasswordResultContentSection) aVar2;
        this.f31266i = forgotPasswordResultContentSection;
        p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.authflow.step.password.result.ForgotPasswordResultStep$onCreate$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m548invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m548invoke() {
                a aVar5 = this.this$0;
                int i3 = a.j;
                aVar5.d().j(io.mimi.sdk.ux.flow.h.f32577d);
            }
        };
        forgotPasswordResultContentSection.c(true, aVar4);
        Eb.a aVarA = Eb.a.a(forgotPasswordResultContentSection.b());
        forgotPasswordResultContentSection.f31263d = aVarA;
        ((TextView) aVarA.f1356e).setVisibility(4);
        ((TextView) aVarA.f1355d).setText(R.string.mimi_reset_confirmation_tag);
        View viewB = forgotPasswordResultContentSection.b();
        Button button = (Button) d.t(R.id.gotoLoginButton, viewB);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(R.id.gotoLoginButton)));
        }
        e.a(button, aVar4);
        D.A(this, null, null, new ForgotPasswordResultStep$onCreate$2(this, null), 3);
    }
}
