package io.mimi.sdk.profile.introduction;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import p095h3.d;
import p186ob.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class IntroductionFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final IntroductionFragment$binding$2 INSTANCE = new IntroductionFragment$binding$2();

    public IntroductionFragment$binding$2() {
        super(1, e.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentIntroductionBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final e invoke(View p3) {
        h.g(p3, "p0");
        TextView textView = (TextView) d.t(R.id.descriptionTv, p3);
        int i3 = R.id.getStartedBtn;
        Button button = (Button) d.t(R.id.getStartedBtn, p3);
        if (button != null) {
            i3 = R.id.subtitleTv;
            TextView textView2 = (TextView) d.t(R.id.subtitleTv, p3);
            if (textView2 != null) {
                return new e((ConstraintLayout) p3, textView, button, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
