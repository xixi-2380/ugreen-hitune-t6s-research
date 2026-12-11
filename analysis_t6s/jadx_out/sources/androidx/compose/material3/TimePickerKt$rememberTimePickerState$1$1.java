package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/D3;", "invoke", "()Landroidx/compose/material3/D3;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt$rememberTimePickerState$1$1 extends Lambda implements p051dc.a {
    final /* synthetic */ int $initialHour;
    final /* synthetic */ int $initialMinute;
    final /* synthetic */ boolean $is24Hour;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$rememberTimePickerState$1$1(int i3, int i10, boolean z10) {
        super(0);
        this.$initialHour = i3;
        this.$initialMinute = i10;
        this.$is24Hour = z10;
    }

    @Override // p051dc.a
    public final D3 invoke() {
        return new D3(this.$initialHour, this.$initialMinute, this.$is24Hour);
    }
}
