package io.mimi.sdk.authflow.step.signup.terms;

import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.j;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpTermsStep$onCreate$2 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpTermsStep$onCreate$2(Object obj) {
        super(0, obj, b.class, "emailInUseErrorClicked", "emailInUseErrorClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m566invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m566invoke() {
        b bVar = (b) this.receiver;
        int i3 = b.f31306l;
        bVar.d().j(new j(1));
        bVar.d().c().f32593d.putInt("signup_email_error", R.string.mimi_signup_error_accountexists);
    }
}
