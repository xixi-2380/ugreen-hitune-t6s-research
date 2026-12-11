package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "", "it", "invoke", "(Landroidx/compose/runtime/saveable/l;J)Ljava/lang/Long;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTextKt$selectionIdSaver$1 extends Lambda implements Function2 {
    final /* synthetic */ androidx.compose.foundation.text.selection.E $selectionRegistrar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$selectionIdSaver$1(androidx.compose.foundation.text.selection.E e10) {
        super(2);
        this.$selectionRegistrar = e10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((androidx.compose.runtime.saveable.l) obj, ((Number) obj2).longValue());
    }

    public final Long invoke(androidx.compose.runtime.saveable.l lVar, long j) {
        if (androidx.compose.foundation.text.selection.H.a(this.$selectionRegistrar, j)) {
            return Long.valueOf(j);
        }
        return null;
    }
}
