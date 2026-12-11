package io.mimi.sdk.ux.flow;

import android.view.View;
import android.widget.Button;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.FooterSection;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/ux/flow/ButtonFooterSection;", "Lio/mimi/sdk/ux/flow/view/FooterSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ButtonFooterSection extends FooterSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32560b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonFooterSection(View view) {
        super(view);
        kotlin.jvm.internal.h.g(view, "view");
        this.f32560b = R.layout.mimi_view_footer_next;
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32470b() {
        return this.f32560b;
    }

    @Override // io.mimi.sdk.ux.flow.view.FooterSection
    public final void b(p051dc.a aVar) {
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        View viewFindViewById = this.f32602a.findViewById(R.id.buttonNext);
        kotlin.jvm.internal.h.f(viewFindViewById, "view.findViewById<Button>(R.id.buttonNext)");
        io.mimi.sdk.ux.util.e.c(viewFindViewById, aVar);
    }

    @Override // io.mimi.sdk.ux.flow.view.FooterSection
    public final void c(boolean z10) {
        f(z10 ? io.mimi.sdk.ux.flow.view.c.f32604e : io.mimi.sdk.ux.flow.view.b.f32603e);
    }

    @Override // io.mimi.sdk.ux.flow.view.FooterSection
    public final void d(String title) {
        kotlin.jvm.internal.h.g(title, "title");
        ((Button) this.f32602a.findViewById(R.id.buttonNext)).setText(title);
    }

    public final void e(boolean z10) {
        View view = this.f32602a;
        LottieAnimationView setButtonEnabled$lambda$1 = (LottieAnimationView) view.findViewById(R.id.progressIndicatorNext);
        kotlin.jvm.internal.h.f(setButtonEnabled$lambda$1, "setButtonEnabled$lambda$1");
        setButtonEnabled$lambda$1.setVisibility(8);
        setButtonEnabled$lambda$1.setImageDrawable(null);
        Button setButtonEnabled$lambda$2 = (Button) view.findViewById(R.id.buttonNext);
        kotlin.jvm.internal.h.f(setButtonEnabled$lambda$2, "setButtonEnabled$lambda$2");
        setButtonEnabled$lambda$2.setVisibility(0);
        setButtonEnabled$lambda$2.setEnabled(z10);
    }

    public final void f(com.bumptech.glide.c cVar) {
        if (cVar instanceof io.mimi.sdk.ux.flow.view.c) {
            e(true);
            return;
        }
        if (cVar instanceof io.mimi.sdk.ux.flow.view.b) {
            e(false);
            return;
        }
        if (cVar instanceof io.mimi.sdk.ux.flow.view.d) {
            View view = this.f32602a;
            View viewFindViewById = view.findViewById(R.id.buttonNext);
            kotlin.jvm.internal.h.f(viewFindViewById, "view.findViewById<Button>(R.id.buttonNext)");
            viewFindViewById.setVisibility(4);
            LottieAnimationView showInProgress$lambda$0 = (LottieAnimationView) view.findViewById(R.id.progressIndicatorNext);
            kotlin.jvm.internal.h.f(showInProgress$lambda$0, "showInProgress$lambda$0");
            showInProgress$lambda$0.setVisibility(0);
            new io.mimi.sdk.ux.util.d(showInProgress$lambda$0, 14).b(ActivityIndicator$State.RUNNING, false);
        }
    }
}
