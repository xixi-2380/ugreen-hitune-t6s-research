package io.mimi.sdk.ux.flow.view;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class StepFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final StepFragment$binding$2 INSTANCE = new StepFragment$binding$2();

    public StepFragment$binding$2() {
        super(1, Lb.a.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/ux/databinding/MimiFragmentStepBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Lb.a invoke(View p3) {
        h.g(p3, "p0");
        int i3 = R.id.contentContainer;
        FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.contentContainer, p3);
        if (frameLayout != null) {
            i3 = R.id.footerContainer;
            FrameLayout frameLayout2 = (FrameLayout) p095h3.d.t(R.id.footerContainer, p3);
            if (frameLayout2 != null) {
                i3 = R.id.headerContainer;
                FrameLayout frameLayout3 = (FrameLayout) p095h3.d.t(R.id.headerContainer, p3);
                if (frameLayout3 != null) {
                    return new Lb.a((RelativeLayout) p3, frameLayout, frameLayout2, frameLayout3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
