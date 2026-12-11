package io.mimi.sdk.authflow.step.signup.details;

import Db.j0;
import Ja.l;
import android.os.Bundle;
import com.facebook.imagepipeline.nativecode.b;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.ux.flow.i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpDetailsStep$onCreate$1 extends FunctionReferenceImpl implements Function2 {
    public SignUpDetailsStep$onCreate$1(Object obj) {
        super(2, obj, a.class, "nextBtnPressed", "nextBtnPressed(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (String) obj2);
        return m.f33901a;
    }

    public final void invoke(String p3, String p10) {
        h.g(p3, "p0");
        h.g(p10, "p1");
        a aVar = (a) this.receiver;
        aVar.j.getClass();
        b bVarK = c.k(p10);
        if (bVarK instanceof La.b) {
            j0 j0Var = aVar.f31272i;
            j0Var.getClass();
            ((d) j0Var.f1018a).a(new l(b.q0("io.mimi.sdk.authflow", E.N(new Pair("provided_name", Boolean.valueOf(p3.length() > 0))))), null);
            aVar.d().j(i.f32578a);
            Bundle bundle = aVar.d().c().f32593d;
            if (p3.length() > 0) {
                bundle.putString("user_name", p3);
            }
            if (p10.length() > 0) {
                bundle.putString("user_email", p10);
                return;
            }
            return;
        }
        if (bVarK instanceof La.a) {
            SignUpDetailsContentSection signUpDetailsContentSection = aVar.f31274m;
            if (signUpDetailsContentSection == null) {
                h.n("contentSection");
                throw null;
            }
            Eb.a aVar2 = signUpDetailsContentSection.f31269g;
            if (aVar2 == null) {
                h.n("binding");
                throw null;
            }
            ((TextInputLayout) aVar2.f1355d).setError(signUpDetailsContentSection.f32602a.getContext().getString(R.string.mimi_validation_error_email));
            aVar.k.a(Na.b.f3823b);
        }
    }
}
