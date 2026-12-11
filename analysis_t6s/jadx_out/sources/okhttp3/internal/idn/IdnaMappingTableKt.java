package okhttp3.internal.idn;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005H\u0086\bø\u0001\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"binarySearch", "", "position", "limit", "compare", "Lkotlin/Function1;", "read14BitInt", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class IdnaMappingTableKt {
    public static final int binarySearch(int i3, int i10, Function1 compare) {
        h.g(compare, "compare");
        int i11 = i10 - 1;
        while (i3 <= i11) {
            int i12 = (i3 + i11) / 2;
            int iIntValue = ((Number) compare.invoke(Integer.valueOf(i12))).intValue();
            if (iIntValue < 0) {
                i11 = i12 - 1;
            } else {
                if (iIntValue <= 0) {
                    return i12;
                }
                i3 = i12 + 1;
            }
        }
        return (-i3) - 1;
    }

    public static final int read14BitInt(String str, int i3) {
        h.g(str, "<this>");
        char cCharAt = str.charAt(i3);
        return (cCharAt << 7) + str.charAt(i3 + 1);
    }
}
