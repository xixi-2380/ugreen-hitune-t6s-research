package io.mimi.sdk.profile.onboarding;

import android.view.View;
import android.widget.Button;
import androidx.core.widget.NestedScrollView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class OnboardingFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final OnboardingFragment$binding$2 INSTANCE = new OnboardingFragment$binding$2();

    public OnboardingFragment$binding$2() {
        super(1, p186ob.i.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentOnboardingBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p186ob.i invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        Button button = (Button) p095h3.d.t(R.id.loginTv, p3);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(R.id.loginTv)));
        }
        NestedScrollView nestedScrollView = (NestedScrollView) p3;
        return new p186ob.i(nestedScrollView, button, nestedScrollView);
    }
}
