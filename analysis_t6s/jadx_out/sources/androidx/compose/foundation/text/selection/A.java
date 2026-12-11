package androidx.compose.foundation.text.selection;

import com.ugreen.data.DeviceBean;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f9364b;

    public /* synthetic */ A(LinkedHashMap linkedHashMap, int i3) {
        this.f9363a = i3;
        this.f9364b = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9363a) {
            case 0:
                Long lValueOf = Long.valueOf(((Number) obj).longValue());
                LinkedHashMap linkedHashMap = this.f9364b;
                return R5.a.l((Comparable) linkedHashMap.get(lValueOf), (Comparable) linkedHashMap.get(Long.valueOf(((Number) obj2).longValue())));
            default:
                String mac = ((DeviceBean) obj).getMac();
                if (mac == null) {
                    mac = "";
                }
                LinkedHashMap linkedHashMap2 = this.f9364b;
                Integer num = (Integer) linkedHashMap2.get(mac);
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                String mac2 = ((DeviceBean) obj2).getMac();
                Integer num2 = (Integer) linkedHashMap2.get(mac2 != null ? mac2 : "");
                return R5.a.l(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
        }
    }
}
