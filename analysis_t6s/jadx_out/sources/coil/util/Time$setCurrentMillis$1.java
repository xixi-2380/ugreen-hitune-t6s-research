package coil.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class Time$setCurrentMillis$1 extends Lambda implements p051dc.a {
    final /* synthetic */ long $currentMillis;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Time$setCurrentMillis$1(long j) {
        super(0);
        this.$currentMillis = j;
    }

    @Override // p051dc.a
    public final Long invoke() {
        return Long.valueOf(this.$currentMillis);
    }
}
