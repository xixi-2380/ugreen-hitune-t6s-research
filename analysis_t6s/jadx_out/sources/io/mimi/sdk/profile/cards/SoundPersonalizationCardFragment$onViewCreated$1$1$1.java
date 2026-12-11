package io.mimi.sdk.profile.cards;

import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class SoundPersonalizationCardFragment$onViewCreated$1$1$1 extends FunctionReferenceImpl implements Function1 {
    public SoundPersonalizationCardFragment$onViewCreated$1$1$1(Object obj) {
        super(1, obj, SoundPersonalizationCardFragment.class, "handleIsEnabledChange", "handleIsEnabledChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(boolean z10) {
        SoundPersonalizationCardFragment soundPersonalizationCardFragment = (SoundPersonalizationCardFragment) this.receiver;
        y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
        p186ob.o oVarI = soundPersonalizationCardFragment.i();
        io.mimi.sdk.profile.personalized.j.a(oVarI.f36358d, z10);
        io.mimi.sdk.profile.personalized.j.a(oVarI.f36357b, z10);
        io.mimi.sdk.profile.personalized.j.a(oVarI.c, z10);
        p186ob.o oVarI2 = soundPersonalizationCardFragment.i();
        io.mimi.sdk.profile.personalized.j.a(oVarI2.f36367o, z10);
        io.mimi.sdk.profile.personalized.j.a(oVarI2.f36365m, z10);
        io.mimi.sdk.profile.personalized.j.a(oVarI2.f36366n, z10);
        MimiPlayerView mimiPlayerView = soundPersonalizationCardFragment.i().f36361g;
        ((TextView) mimiPlayerView.f31841a.f1355d).setText(mimiPlayerView.getContext().getString(z10 ? R.string.mimi_audio_player_description_after : R.string.mimi_audio_player_description_before));
        p186ob.o oVarI3 = soundPersonalizationCardFragment.i();
        io.mimi.sdk.profile.personalized.j.a(oVarI3.f36359e, z10);
        io.mimi.sdk.profile.personalized.j.a(oVarI3.f36360f, z10);
    }
}
