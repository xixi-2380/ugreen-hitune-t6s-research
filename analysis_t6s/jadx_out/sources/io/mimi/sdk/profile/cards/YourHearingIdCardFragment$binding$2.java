package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p186ob.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class YourHearingIdCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final YourHearingIdCardFragment$binding$2 INSTANCE = new YourHearingIdCardFragment$binding$2();

    public YourHearingIdCardFragment$binding$2() {
        super(1, q.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentYourHearingIdCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final q invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id._lastTest;
        TextView textView = (TextView) p095h3.d.t(R.id._lastTest, p3);
        if (textView != null) {
            i3 = R.id._title;
            TextView textView2 = (TextView) p095h3.d.t(R.id._title, p3);
            if (textView2 != null) {
                i3 = R.id._yearOfBirth;
                TextView textView3 = (TextView) p095h3.d.t(R.id._yearOfBirth, p3);
                if (textView3 != null) {
                    i3 = R.id.connectIdToDeviceBtn;
                    Button button = (Button) p095h3.d.t(R.id.connectIdToDeviceBtn, p3);
                    if (button != null) {
                        i3 = R.id.lastTestTextView;
                        TextView textView4 = (TextView) p095h3.d.t(R.id.lastTestTextView, p3);
                        if (textView4 != null) {
                            i3 = R.id.yearOfBirth;
                            TextView textView5 = (TextView) p095h3.d.t(R.id.yearOfBirth, p3);
                            if (textView5 != null) {
                                i3 = R.id.yobGroup;
                                Group group = (Group) p095h3.d.t(R.id.yobGroup, p3);
                                if (group != null) {
                                    return new q((CardView) p3, textView, textView2, textView3, button, textView4, textView5, group);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
