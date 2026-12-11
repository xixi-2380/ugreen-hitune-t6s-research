package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.widget.StyledTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p186ob.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class YourAccountCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final YourAccountCardFragment$binding$2 INSTANCE = new YourAccountCardFragment$binding$2();

    public YourAccountCardFragment$binding$2() {
        super(1, p.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentYourAccountCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id._email;
        if (((StyledTextView) p095h3.d.t(R.id._email, p3)) != null) {
            i3 = R.id._title;
            TextView textView = (TextView) p095h3.d.t(R.id._title, p3);
            if (textView != null) {
                i3 = R.id.emailView;
                TextView textView2 = (TextView) p095h3.d.t(R.id.emailView, p3);
                if (textView2 != null) {
                    i3 = R.id.manageAccountBtn;
                    Button button = (Button) p095h3.d.t(R.id.manageAccountBtn, p3);
                    if (button != null) {
                        i3 = R.id.manageAccountProgressIndicator;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.manageAccountProgressIndicator, p3);
                        if (lottieAnimationView != null) {
                            return new p((CardView) p3, textView, textView2, button, lottieAnimationView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
