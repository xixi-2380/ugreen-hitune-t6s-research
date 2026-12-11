package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/l;", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "<anonymous parameter 1>", "invoke", "(Landroidx/compose/ui/layout/l;II)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FlowLayoutKt$intrinsicCrossAxisSize$2 extends Lambda implements p051dc.o {
    final /* synthetic */ int[] $crossAxisSizes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayoutKt$intrinsicCrossAxisSize$2(int[] iArr) {
        super(3);
        this.$crossAxisSizes = iArr;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((InterfaceC0755l) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }

    public final Integer invoke(InterfaceC0755l interfaceC0755l, int i3, int i10) {
        return Integer.valueOf(this.$crossAxisSizes[i3]);
    }
}
