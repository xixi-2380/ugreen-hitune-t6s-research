package io.mimi.sdk.authflow.step.signup.terms;

import Eb.f;
import F9.C0214q;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import b3.s;
import com.ugreen.iot.R;
import io.mimi.sdk.authflow.step.BaseContentSection;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/signup/terms/SignUpTermsContentSection;", "Lio/mimi/sdk/authflow/step/BaseContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SignUpTermsContentSection extends BaseContentSection {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p051dc.a f31298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f31301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f31302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.b f31303i;
    public Eb.a j;
    public C0214q k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignUpTermsContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.c = R.layout.mimi_content_signup_terms;
        this.f31301g = new s(22);
    }

    public static final void d(SignUpTermsContentSection signUpTermsContentSection) {
        if (signUpTermsContentSection.f31300f) {
            signUpTermsContentSection.f31300f = false;
            return;
        }
        C0214q c0214q = signUpTermsContentSection.k;
        if (c0214q == null) {
            h.n("consentBinding");
            throw null;
        }
        CheckBox checkBox = (CheckBox) c0214q.f2005f;
        checkBox.setChecked(!checkBox.isChecked());
    }

    public static final void e(SignUpTermsContentSection signUpTermsContentSection) {
        if (signUpTermsContentSection.f31299e) {
            signUpTermsContentSection.f31299e = false;
            return;
        }
        C0214q c0214q = signUpTermsContentSection.k;
        if (c0214q == null) {
            h.n("consentBinding");
            throw null;
        }
        CheckBox checkBox = (CheckBox) c0214q.f2006g;
        checkBox.setChecked(!checkBox.isChecked());
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public final void f() {
        C0214q c0214q = this.k;
        if (c0214q == null) {
            h.n("consentBinding");
            throw null;
        }
        CheckBox checkBox = (CheckBox) c0214q.f2005f;
        CheckBox checkBox2 = (CheckBox) c0214q.f2006g;
        ((ConstraintLayout) c0214q.f2007h).setEnabled(checkBox2.isChecked());
        c0214q.c.setEnabled(checkBox.isChecked());
        Eb.a aVar = this.j;
        if (aVar == null) {
            h.n("binding");
            throw null;
        }
        Button button = (Button) aVar.f1356e;
        boolean zIsChecked = checkBox2.isChecked();
        boolean zIsChecked2 = checkBox.isChecked();
        this.f31301g.getClass();
        button.setEnabled(zIsChecked && zIsChecked2);
    }
}
