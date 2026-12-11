package io.mimi.sdk.authflow.step.login;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.authflow.step.BaseKeyboardAwareContentSection;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/login/LoginContentSection;", "Lio/mimi/sdk/authflow/step/BaseKeyboardAwareContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LoginContentSection extends BaseKeyboardAwareContentSection {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function2 f31229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Eb.f f31230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Eb.b f31231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ka.b f31232i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.f31228e = R.layout.mimi_content_login;
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF31228e() {
        return this.f31228e;
    }

    public final void g() {
        i(false);
        Ka.b bVar = this.f31232i;
        if (bVar == null) {
            h.n("binding");
            throw null;
        }
        LottieAnimationView lottieAnimationView = bVar.f3106b;
        new io.mimi.sdk.ux.util.d(lottieAnimationView, 14).c = null;
        lottieAnimationView.setImageDrawable(null);
    }

    public final void h() {
        i(true);
        Ka.b bVar = this.f31232i;
        if (bVar != null) {
            new io.mimi.sdk.ux.util.d(bVar.f3106b, 14).b(ActivityIndicator$State.RUNNING, true);
        } else {
            h.n("binding");
            throw null;
        }
    }

    public final void i(boolean z10) {
        Ka.b bVar = this.f31232i;
        if (bVar == null) {
            h.n("binding");
            throw null;
        }
        bVar.f3106b.setVisibility(!z10 ? 4 : 0);
        View[] viewArr = {bVar.f3111h, bVar.f3109f, bVar.f3107d, bVar.c};
        for (int i3 = 0; i3 < 4; i3++) {
            viewArr[i3].setVisibility(z10 ? 4 : 0);
        }
    }
}
