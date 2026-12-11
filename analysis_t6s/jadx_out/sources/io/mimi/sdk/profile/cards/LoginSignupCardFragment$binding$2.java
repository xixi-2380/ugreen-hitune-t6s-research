package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class LoginSignupCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final LoginSignupCardFragment$binding$2 INSTANCE = new LoginSignupCardFragment$binding$2();

    public LoginSignupCardFragment$binding$2() {
        super(1, p186ob.g.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentLoginSignupCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p186ob.g invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id._subtitle;
        TextView textView = (TextView) p095h3.d.t(R.id._subtitle, p3);
        if (textView != null) {
            i3 = R.id._title;
            TextView textView2 = (TextView) p095h3.d.t(R.id._title, p3);
            if (textView2 != null) {
                i3 = R.id.registerLogInBtn;
                Button button = (Button) p095h3.d.t(R.id.registerLogInBtn, p3);
                if (button != null) {
                    i3 = R.id.registerSignUpBtn;
                    Button button2 = (Button) p095h3.d.t(R.id.registerSignUpBtn, p3);
                    if (button2 != null) {
                        return new p186ob.g((CardView) p3, textView, textView2, button, button2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
