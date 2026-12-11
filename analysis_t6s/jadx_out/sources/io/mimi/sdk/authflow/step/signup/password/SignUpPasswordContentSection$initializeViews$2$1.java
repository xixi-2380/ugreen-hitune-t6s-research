package io.mimi.sdk.authflow.step.signup.password;

import Eb.f;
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
final /* synthetic */ class SignUpPasswordContentSection$initializeViews$2$1 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpPasswordContentSection$initializeViews$2$1(Object obj) {
        super(0, obj, SignUpPasswordContentSection.class, "onNext", "onNext()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m551invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m551invoke() {
        SignUpPasswordContentSection signUpPasswordContentSection = (SignUpPasswordContentSection) this.receiver;
        f fVar = signUpPasswordContentSection.f31277g;
        if (fVar == null) {
            h.n("binding");
            throw null;
        }
        ((TextInputLayout) fVar.f1382f).setError("");
        ((TextInputLayout) fVar.f1380d).setError("");
        String string = ((EditText) fVar.f1381e).getText().toString();
        String string2 = ((EditText) fVar.c).getText().toString();
        Function2 function2 = signUpPasswordContentSection.f31276f;
        if (function2 != null) {
            function2.invoke(string, string2);
        } else {
            h.n("nextBtnPressed");
            throw null;
        }
    }
}
