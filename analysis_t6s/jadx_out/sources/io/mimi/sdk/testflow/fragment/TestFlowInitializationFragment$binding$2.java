package io.mimi.sdk.testflow.fragment;

import Eb.j;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class TestFlowInitializationFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final TestFlowInitializationFragment$binding$2 INSTANCE = new TestFlowInitializationFragment$binding$2();

    public TestFlowInitializationFragment$binding$2() {
        super(1, j.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/testflow/databinding/MimiFragmentTestFlowInitializationBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final j invoke(View p3) {
        h.g(p3, "p0");
        int i3 = R.id.include_bottomButtons;
        View viewT = p095h3.d.t(R.id.include_bottomButtons, p3);
        if (viewT != null) {
            Eb.b bVarB = Eb.b.b(viewT);
            i3 = R.id.include_title_subtitle;
            View viewT2 = p095h3.d.t(R.id.include_title_subtitle, p3);
            if (viewT2 != null) {
                Eb.b bVarA = Eb.b.a(viewT2);
                i3 = R.id.mimi_includes_group;
                Group group = (Group) p095h3.d.t(R.id.mimi_includes_group, p3);
                if (group != null) {
                    i3 = R.id.mimi_progress_indicator;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.mimi_progress_indicator, p3);
                    if (lottieAnimationView != null) {
                        return new j((ConstraintLayout) p3, bVarB, bVarA, group, lottieAnimationView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
