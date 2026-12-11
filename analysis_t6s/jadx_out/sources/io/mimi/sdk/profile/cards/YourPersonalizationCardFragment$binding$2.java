package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p186ob.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class YourPersonalizationCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final YourPersonalizationCardFragment$binding$2 INSTANCE = new YourPersonalizationCardFragment$binding$2();

    public YourPersonalizationCardFragment$binding$2() {
        super(1, r.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentYourPersonalizationCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final r invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id._textContainer;
        if (((ConstraintLayout) p095h3.d.t(R.id._textContainer, p3)) != null) {
            i3 = R.id.soundLevelBars;
            SoundLevelBarsView soundLevelBarsView = (SoundLevelBarsView) p095h3.d.t(R.id.soundLevelBars, p3);
            if (soundLevelBarsView != null) {
                i3 = R.id.subtitle;
                TextView textView = (TextView) p095h3.d.t(R.id.subtitle, p3);
                if (textView != null) {
                    i3 = R.id.title;
                    TextView textView2 = (TextView) p095h3.d.t(R.id.title, p3);
                    if (textView2 != null) {
                        return new r((CardView) p3, soundLevelBarsView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
