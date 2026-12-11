package io.mimi.sdk.authflow.step.signup.details;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpDetailsContentSection$initializeViews$2$1 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpDetailsContentSection$initializeViews$2$1(Object obj) {
        super(0, obj, SignUpDetailsContentSection.class, "onNext", "onNext()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m549invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m549invoke() {
        SignUpDetailsContentSection signUpDetailsContentSection = (SignUpDetailsContentSection) this.receiver;
        Eb.a aVar = signUpDetailsContentSection.f31269g;
        if (aVar == null) {
            h.n("binding");
            throw null;
        }
        ((TextInputLayout) aVar.f1355d).setError("");
        String string = ((EditText) aVar.c).getText().toString();
        Function2 function2 = signUpDetailsContentSection.f31268f;
        if (function2 != null) {
            function2.invoke(((EditText) aVar.f1356e).getText().toString(), string);
        } else {
            h.n("nextBtn");
            throw null;
        }
    }
}
