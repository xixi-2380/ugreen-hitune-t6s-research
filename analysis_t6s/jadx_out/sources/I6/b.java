package I6;

import java.util.ArrayList;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends J6.b {
    public static final ArrayList c;

    static {
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        arrayList.add(new R6.a(0, true, "SOCV Config File", 257, 3));
        arrayList.add(new R6.a(1, true, "System Config", 256, 3));
        arrayList.add(new R6.a(2, true, "OTA Header", 2048, 516));
        arrayList.add(new R6.a(3, true, "Secure Boot Loader", 1792, 3));
        arrayList.add(new R6.a(4, true, "ROM Patch", 512, 3));
        arrayList.add(new R6.a(5, true, "App", 768, 3));
        arrayList.add(new R6.a(6, false, "APP Data1 File", 2305, 3));
        arrayList.add(new R6.a(7, false, "APP Data2 File", 2306, 3));
        arrayList.add(new R6.a(8, false, "APP Data3 File", 2307, 3));
        arrayList.add(new R6.a(9, false, "APP Data4 File", 2308, 3));
        arrayList.add(new R6.a(10, false, "APP Data5 File", 2309, 3));
        arrayList.add(new R6.a(11, false, "APP Data6 File", 2310, 3));
        arrayList.add(new R6.a(12, true, "Upper Stack", 2560, 3));
        arrayList.add(new R6.a(13, true, "Stack Patch", 515, 3));
        arrayList.add(new R6.a(14, "User Data 1", 65534, 61441, true, 3, false));
        arrayList.add(new R6.a(15, "User Data 2", Utf8.REPLACEMENT_CODE_POINT, 61442, true, 3, false));
    }
}
