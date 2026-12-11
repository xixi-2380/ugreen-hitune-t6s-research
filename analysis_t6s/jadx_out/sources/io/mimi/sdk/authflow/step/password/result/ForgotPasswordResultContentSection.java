package io.mimi.sdk.authflow.step.password.result;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.authflow.step.BaseContentSection;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/password/result/ForgotPasswordResultContentSection;", "Lio/mimi/sdk/authflow/step/BaseContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ForgotPasswordResultContentSection extends BaseContentSection {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Eb.a f31263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordResultContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.c = R.layout.mimi_content_forgot_password_result;
        this.f31264e = d.b(new p051dc.a() { // from class: io.mimi.sdk.authflow.step.password.result.ForgotPasswordResultContentSection$activityIndicator$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.ux.util.d invoke() {
                Eb.a aVar = this.this$0.f31263d;
                if (aVar != null) {
                    return new io.mimi.sdk.ux.util.d((LottieAnimationView) aVar.c, 14);
                }
                h.n("resultBinding");
                throw null;
            }
        });
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getC() {
        return this.c;
    }
}
