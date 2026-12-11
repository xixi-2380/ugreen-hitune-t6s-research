package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import io.mimi.sdk.testflow.shared.ThumbColorableSeekBar;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class SoundPersonalizationCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final SoundPersonalizationCardFragment$binding$2 INSTANCE = new SoundPersonalizationCardFragment$binding$2();

    public SoundPersonalizationCardFragment$binding$2() {
        super(1, p186ob.o.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentSoundPersonalizationCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p186ob.o invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id.btnPresetRecommended;
        ImageButton imageButton = (ImageButton) p095h3.d.t(R.id.btnPresetRecommended, p3);
        if (imageButton != null) {
            i3 = R.id.btnPresetRicher;
            ImageButton imageButton2 = (ImageButton) p095h3.d.t(R.id.btnPresetRicher, p3);
            if (imageButton2 != null) {
                i3 = R.id.btnPresetSofter;
                ImageButton imageButton3 = (ImageButton) p095h3.d.t(R.id.btnPresetSofter, p3);
                if (imageButton3 != null) {
                    i3 = R.id.mimiIntensitySliderTitle;
                    TextView textView = (TextView) p095h3.d.t(R.id.mimiIntensitySliderTitle, p3);
                    if (textView != null) {
                        i3 = R.id.mimiPersonalizationSeekBar;
                        ThumbColorableSeekBar thumbColorableSeekBar = (ThumbColorableSeekBar) p095h3.d.t(R.id.mimiPersonalizationSeekBar, p3);
                        if (thumbColorableSeekBar != null) {
                            i3 = R.id.mimiPlayerView;
                            MimiPlayerView mimiPlayerView = (MimiPlayerView) p095h3.d.t(R.id.mimiPlayerView, p3);
                            if (mimiPlayerView != null) {
                                i3 = R.id.personalizationSwitch;
                                SwitchCompat switchCompat = (SwitchCompat) p095h3.d.t(R.id.personalizationSwitch, p3);
                                if (switchCompat != null) {
                                    i3 = R.id.presetBtnGroupBackground;
                                    LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.presetBtnGroupBackground, p3);
                                    if (linearLayout != null) {
                                        i3 = R.id.presetTextLabelGroup;
                                        LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.presetTextLabelGroup, p3);
                                        if (linearLayout2 != null) {
                                            CardView cardView = (CardView) p3;
                                            i3 = R.id.titleTv;
                                            TextView textView2 = (TextView) p095h3.d.t(R.id.titleTv, p3);
                                            if (textView2 != null) {
                                                i3 = R.id.txtLabelRecommended;
                                                TextView textView3 = (TextView) p095h3.d.t(R.id.txtLabelRecommended, p3);
                                                if (textView3 != null) {
                                                    i3 = R.id.txtLabelRicher;
                                                    TextView textView4 = (TextView) p095h3.d.t(R.id.txtLabelRicher, p3);
                                                    if (textView4 != null) {
                                                        i3 = R.id.txtLabelSofter;
                                                        TextView textView5 = (TextView) p095h3.d.t(R.id.txtLabelSofter, p3);
                                                        if (textView5 != null) {
                                                            return new p186ob.o(cardView, imageButton, imageButton2, imageButton3, textView, thumbColorableSeekBar, mimiPlayerView, switchCompat, linearLayout, linearLayout2, cardView, textView2, textView3, textView4, textView5);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
