package io.mimi.sdk.profile.personalized;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class PersonalizedProfileFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final PersonalizedProfileFragment$binding$2 INSTANCE = new PersonalizedProfileFragment$binding$2();

    public PersonalizedProfileFragment$binding$2() {
        super(1, p186ob.j.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentProfilePersonalizedBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p186ob.j invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewT = p095h3.d.t(R.id.onboardedCardList, p3);
        if (viewT == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(R.id.onboardedCardList)));
        }
        LinearLayout linearLayout = (LinearLayout) viewT;
        Button button = (Button) p095h3.d.t(R.id.disclaimerBtn, viewT);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(R.id.disclaimerBtn)));
        }
        return new p186ob.j((ScrollView) p3, new Eb.i(linearLayout, button, 1));
    }
}
