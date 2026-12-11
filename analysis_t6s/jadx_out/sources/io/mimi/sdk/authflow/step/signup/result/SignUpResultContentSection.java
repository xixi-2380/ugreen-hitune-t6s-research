package io.mimi.sdk.authflow.step.signup.result;

import Eb.c;
import Eb.f;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.authflow.step.BaseContentSection;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/signup/result/SignUpResultContentSection;", "Lio/mimi/sdk/authflow/step/BaseContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SignUpResultContentSection extends BaseContentSection {
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f31286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f31287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Eb.a f31288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31289g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignUpResultContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.c = R.layout.mimi_content_signup_result;
        this.f31289g = d.b(new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection$activityIndicator$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.ux.util.d invoke() {
                Eb.a aVar = this.this$0.f31288f;
                if (aVar != null) {
                    return new io.mimi.sdk.ux.util.d((LottieAnimationView) aVar.c, 6);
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

    public final void d() {
        e(false, true);
        Eb.a aVar = this.f31288f;
        if (aVar == null) {
            h.n("resultBinding");
            throw null;
        }
        ((TextView) aVar.f1356e).setVisibility(4);
        ((TextView) aVar.f1355d).setText(this.f32602a.getContext().getString(R.string.mimi_signup_complete_prompt_success));
        ((io.mimi.sdk.ux.util.d) this.f31289g.getValue()).b(ActivityIndicator$State.SUCCESS, false);
    }

    public final void e(boolean z10, boolean z11) {
        f fVar = this.f31287e;
        if (fVar == null) {
            h.n("binding");
            throw null;
        }
        Button button = (Button) fVar.c;
        Button button2 = (Button) fVar.f1382f;
        Button button3 = (Button) fVar.f1381e;
        Button button4 = (Button) fVar.f1380d;
        Eb.a aVar = this.f31288f;
        if (aVar == null) {
            h.n("resultBinding");
            throw null;
        }
        TextView textView = (TextView) aVar.f1355d;
        c cVar = this.f31226b;
        if (cVar == null) {
            h.n("closeGuidesBinding");
            throw null;
        }
        View[] viewArr = {textView, button4, button3, button2, (ImageView) cVar.c, button};
        for (int i3 = 0; i3 < 6; i3++) {
            viewArr[i3].setVisibility(z10 ? 4 : 0);
        }
        if (z10) {
            return;
        }
        button.setVisibility(z11 ? 8 : 0);
        button2.setVisibility(z11 ? 8 : 0);
        button4.setVisibility(z11 ? 0 : 8);
        button3.setVisibility(z11 ? 0 : 8);
    }
}
