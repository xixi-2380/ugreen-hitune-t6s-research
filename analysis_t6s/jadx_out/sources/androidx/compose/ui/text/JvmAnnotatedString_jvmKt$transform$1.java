package androidx.compose.ui.text;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "", "invoke", "(Ljava/util/List;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class JvmAnnotatedString_jvmKt$transform$1 extends Lambda implements Function1 {
    final /* synthetic */ Map<Integer, Integer> $offsetMap;
    final /* synthetic */ Ref$ObjectRef<String> $resultStr;
    final /* synthetic */ f $this_transform;
    final /* synthetic */ p051dc.o $transform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmAnnotatedString_jvmKt$transform$1(Ref$ObjectRef<String> ref$ObjectRef, p051dc.o oVar, f fVar, Map<Integer, Integer> map) {
        super(1);
        this.$resultStr = ref$ObjectRef;
        this.$transform = oVar;
        this.$this_transform = fVar;
        this.$offsetMap = map;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(List<Integer> list) {
        int iIntValue = list.get(0).intValue();
        int iIntValue2 = list.get(1).intValue();
        this.$resultStr.element = this.$resultStr.element + ((String) this.$transform.invoke(this.$this_transform.f12237a, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        return this.$offsetMap.put(Integer.valueOf(iIntValue2), Integer.valueOf(this.$resultStr.element.length()));
    }
}
