package androidx.compose.material3;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", TmpConstant.PROPERTY_VALUE, "Landroidx/compose/material3/M0;", "invoke", "(Ljava/util/List;)Landroidx/compose/material3/M0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerStateImpl$Companion$Saver$2 extends Lambda implements Function1 {
    final /* synthetic */ Locale $locale;
    final /* synthetic */ D2 $selectableDates;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerStateImpl$Companion$Saver$2(D2 d10, Locale locale) {
        super(1);
        this.$selectableDates = d10;
        this.$locale = locale;
    }

    @Override // kotlin.jvm.functions.Function1
    public final M0 invoke(List<? extends Object> list) {
        Long l3 = (Long) list.get(0);
        Long l10 = (Long) list.get(1);
        Long l11 = (Long) list.get(2);
        Object obj = list.get(3);
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(4);
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        p119ic.i iVar = new p119ic.i(iIntValue, ((Integer) obj2).intValue(), 1);
        Object obj3 = list.get(5);
        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Int");
        return new M0(l3, l10, l11, iVar, ((Integer) obj3).intValue(), this.$selectableDates, this.$locale);
    }
}
