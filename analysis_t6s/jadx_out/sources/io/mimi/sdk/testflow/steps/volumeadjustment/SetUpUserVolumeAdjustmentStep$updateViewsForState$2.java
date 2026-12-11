package io.mimi.sdk.testflow.steps.volumeadjustment;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SetUpUserVolumeAdjustmentStep$updateViewsForState$2 extends FunctionReferenceImpl implements p051dc.a {
    public SetUpUserVolumeAdjustmentStep$updateViewsForState$2(Object obj) {
        super(0, obj, b.class, "playSoundButtonClicked", "playSoundButtonClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException {
        m699invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m699invoke() throws IllegalAccessException {
        ((b) this.receiver).f32510v.b(SetUpUserVolumeAdjustmentStep$VolumeStepState.PLAYING_SOUND);
    }
}
