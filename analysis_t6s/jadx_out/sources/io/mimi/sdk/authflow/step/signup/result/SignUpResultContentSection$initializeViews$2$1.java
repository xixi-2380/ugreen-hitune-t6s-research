package io.mimi.sdk.authflow.step.signup.result;

import com.journeyapps.barcodescanner.i;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpResultContentSection$initializeViews$2$1 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpResultContentSection$initializeViews$2$1(Object obj) {
        super(0, obj, SignUpResultContentSection.class, "showConfirmationDialog", "showConfirmationDialog()Landroidx/appcompat/app/AlertDialog;", 0);
    }

    @Override // p051dc.a
    public final DialogInterfaceC1755h invoke() {
        SignUpResultContentSection signUpResultContentSection = (SignUpResultContentSection) this.receiver;
        C1754g c1754g = new C1754g(signUpResultContentSection.f32602a.getContext(), R.style.Dialog_Mimi);
        c1754g.b(R.string.mimi_signup_complete_action_cancel_confirmation_title);
        c1754g.a(R.string.mimi_signup_complete_action_cancel_confirmation_message);
        c1754g.setNegativeButton(R.string.mimi_signup_complete_action_cancel_confirmation_cancel, null);
        c1754g.setPositiveButton(R.string.mimi_signup_complete_action_cancel_confirmation_action, new i(signUpResultContentSection, 3));
        return c1754g.c();
    }
}
