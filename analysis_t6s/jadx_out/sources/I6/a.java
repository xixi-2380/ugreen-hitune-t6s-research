package I6;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends J6.b {
    public static final ArrayList c;

    static {
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        arrayList.add(new R6.a(0, true, "Patch (Both MP and OTA)", -1, 7));
        arrayList.add(new R6.a(1, true, "App bank 0 image (Both MP and OTA)", -1, 7));
        arrayList.add(new R6.a(2, true, "APP bank 1 image (OTA)", -1, 7));
        arrayList.add(new R6.a(3, true, "User data (MP)", -1, 7));
        arrayList.add(new R6.a(4, true, "Patch extension image (Both MP and OTA)", -1, 7));
        arrayList.add(new R6.a(5, true, "Config file (MP)", -1, 7));
        arrayList.add(new R6.a(6, true, "External Flash (MP)", -1, 7));
    }

    public static R6.a X(int i3) {
        ArrayList arrayList = c;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            R6.a aVar = (R6.a) obj;
            if (aVar.f4495a == i3) {
                return aVar;
            }
        }
        return null;
    }
}
