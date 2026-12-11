package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/M2;", "it", "Landroidx/compose/material3/SheetValue;", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/M2;)Landroidx/compose/material3/SheetValue;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SheetState$Companion$Saver$3 extends Lambda implements Function2 {
    public static final SheetState$Companion$Saver$3 INSTANCE = new SheetState$Companion$Saver$3();

    public SheetState$Companion$Saver$3() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final SheetValue invoke(androidx.compose.runtime.saveable.l lVar, M2 m2) {
        return m2.b();
    }
}
