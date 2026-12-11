package io.mimi.sdk.testflow.steps.testcompleted;

import android.view.View;
import android.widget.Button;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.ContentSection;
import io.mimi.sdk.ux.util.e;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/testflow/steps/testcompleted/CompletedContentSection;", "Lio/mimi/sdk/ux/flow/view/ContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompletedContentSection extends ContentSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32470b;
    public p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p051dc.a f32471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Eb.c f32472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Eb.b f32473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Eb.b f32474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f32475h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.f32470b = R.layout.mimi_content_hearing_test_complete;
        this.f32475h = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.testcompleted.CompletedContentSection$activityIndicator$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.ux.util.d invoke() {
                Eb.c cVar = this.this$0.f32472e;
                if (cVar != null) {
                    return new io.mimi.sdk.ux.util.d((LottieAnimationView) cVar.c, 6);
                }
                h.n("binding");
                throw null;
            }
        });
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32470b() {
        return this.f32470b;
    }

    public final void c(p051dc.a aVar) {
        Eb.b bVar = this.f32474g;
        if (bVar == null) {
            h.n("bottomButtonsBinding");
            throw null;
        }
        Button button = (Button) bVar.c;
        button.setText(R.string.mimi_flow_complete_failure_action_exit);
        e.a(button, aVar);
    }

    public final void d(boolean z10) {
        Eb.b bVar = this.f32474g;
        if (bVar != null) {
            ((Button) bVar.c).setVisibility(!z10 ? 4 : 0);
        } else {
            h.n("bottomButtonsBinding");
            throw null;
        }
    }

    public final void e(boolean z10) {
        Eb.b bVar = this.f32474g;
        if (bVar != null) {
            ((Button) bVar.f1359d).setVisibility(!z10 ? 4 : 0);
        } else {
            h.n("bottomButtonsBinding");
            throw null;
        }
    }
}
