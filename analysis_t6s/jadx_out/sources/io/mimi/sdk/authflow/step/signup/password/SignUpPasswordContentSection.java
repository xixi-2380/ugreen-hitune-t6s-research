package io.mimi.sdk.authflow.step.signup.password;

import Eb.f;
import android.view.View;
import com.ugreen.iot.R;
import io.mimi.sdk.authflow.step.BaseKeyboardAwareContentSection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/signup/password/SignUpPasswordContentSection;", "Lio/mimi/sdk/authflow/step/BaseKeyboardAwareContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SignUpPasswordContentSection extends BaseKeyboardAwareContentSection {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function2 f31276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f31277g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignUpPasswordContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.f31275e = R.layout.mimi_content_signup_password;
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF31275e() {
        return this.f31275e;
    }
}
