package io.mimi.sdk.profile.cards;

import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class SoundPersonalizationCardFragment$onViewCreated$1$1$2 extends FunctionReferenceImpl implements Function1 {
    public SoundPersonalizationCardFragment$onViewCreated$1$1$2(Object obj) {
        super(1, obj, SoundPersonalizationCardFragment.class, "handleIntensitySliderChange", "handleIntensitySliderChange(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(int i3) {
        SoundPersonalizationCardFragment soundPersonalizationCardFragment = (SoundPersonalizationCardFragment) this.receiver;
        y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
        soundPersonalizationCardFragment.i().f36359e.setText(soundPersonalizationCardFragment.requireContext().getString(R.string.mimi_profile_finetuning_intensity_slider_label) + " - " + i3 + '%');
    }
}
