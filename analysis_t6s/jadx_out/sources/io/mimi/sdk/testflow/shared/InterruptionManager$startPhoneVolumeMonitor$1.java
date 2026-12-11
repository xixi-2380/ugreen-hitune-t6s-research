package io.mimi.sdk.testflow.shared;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class InterruptionManager$startPhoneVolumeMonitor$1 extends FunctionReferenceImpl implements Function2 {
    public InterruptionManager$startPhoneVolumeMonitor$1(Object obj) {
        super(2, obj, k.class, "onMediaVolumeChanged", "onMediaVolumeChanged(II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(int i3, int i10) {
        k kVar = (k) this.receiver;
        if (kVar.f32204i.contains(Interruption.CONNECTIVITY)) {
            return;
        }
        Integer num = kVar.f32201f.f32164f;
        boolean z10 = num == null || i3 != num.intValue();
        Qa.b bVarC = kVar.c();
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "onMediaVolumeChanged: ", ", ", ", ");
        sbL.append(z10);
        p031c5.e.t(bVarC.f4320a, 4, sbL.toString(), null);
        Interruption interruption = Interruption.VOLUME;
        if (z10) {
            kVar.a(interruption);
        } else {
            kVar.g(interruption);
        }
    }
}
