package androidx.compose.material3;

import androidx.compose.runtime.C0682i0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/M0;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/M0;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerStateImpl$Companion$Saver$1 extends Lambda implements Function2 {
    public static final DateRangePickerStateImpl$Companion$Saver$1 INSTANCE = new DateRangePickerStateImpl$Companion$Saver$1();

    public DateRangePickerStateImpl$Companion$Saver$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final List<Object> invoke(androidx.compose.runtime.saveable.l lVar, M0 m2) {
        Long lE = m2.e();
        Long lD = m2.d();
        Long lValueOf = Long.valueOf(((O) ((C0682i0) m2.f3201d).getValue()).f9953e);
        p119ic.i iVar = (p119ic.i) m2.f3200b;
        return kotlin.collections.t.b0(lE, lD, lValueOf, Integer.valueOf(iVar.f31153a), Integer.valueOf(iVar.f31154b), Integer.valueOf(m2.c()));
    }
}
