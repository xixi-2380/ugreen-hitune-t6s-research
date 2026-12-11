package H7;

import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f2489a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f2490b = new SparseArray();
    public final SparseArray c = new SparseArray();

    public static int[] b(ReadableMap readableMap, String str) {
        ReadableArray array = readableMap.getArray(str);
        kotlin.jvm.internal.h.d(array);
        int size = array.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = array.getInt(i3);
        }
        return iArr;
    }

    public final void a(G7.e eVar, ReadableMap config) {
        kotlin.jvm.internal.h.g(config, "config");
        eVar.f2162C = this;
        if (config.hasKey("waitFor")) {
            this.f2489a.put(eVar.f2171d, b(config, "waitFor"));
        }
        if (config.hasKey("simultaneousHandlers")) {
            this.f2490b.put(eVar.f2171d, b(config, "simultaneousHandlers"));
        }
        if (config.hasKey("blocksHandlers")) {
            this.c.put(eVar.f2171d, b(config, "blocksHandlers"));
        }
    }
}
