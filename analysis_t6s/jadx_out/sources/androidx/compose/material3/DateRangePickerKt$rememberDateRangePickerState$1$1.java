package androidx.compose.material3;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/M0;", "invoke", "()Landroidx/compose/material3/M0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerKt$rememberDateRangePickerState$1$1 extends Lambda implements p051dc.a {
    final /* synthetic */ int $initialDisplayMode;
    final /* synthetic */ Long $initialDisplayedMonthMillis;
    final /* synthetic */ Long $initialSelectedEndDateMillis;
    final /* synthetic */ Long $initialSelectedStartDateMillis;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ D2 $selectableDates;
    final /* synthetic */ p119ic.i $yearRange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerKt$rememberDateRangePickerState$1$1(Long l3, Long l10, Long l11, p119ic.i iVar, int i3, D2 d10, Locale locale) {
        super(0);
        this.$initialSelectedStartDateMillis = l3;
        this.$initialSelectedEndDateMillis = l10;
        this.$initialDisplayedMonthMillis = l11;
        this.$yearRange = iVar;
        this.$initialDisplayMode = i3;
        this.$selectableDates = d10;
        this.$locale = locale;
    }

    @Override // p051dc.a
    public final M0 invoke() {
        return new M0(this.$initialSelectedStartDateMillis, this.$initialSelectedEndDateMillis, this.$initialDisplayedMonthMillis, this.$yearRange, this.$initialDisplayMode, this.$selectableDates, this.$locale);
    }
}
