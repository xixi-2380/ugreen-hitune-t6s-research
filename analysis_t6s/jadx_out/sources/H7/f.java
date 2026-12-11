package H7;

import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p095h3.d[] f2488a = {new G7.a(4), new G7.a(8), new G7.a(2), new G7.a(5), new G7.a(6), new G7.a(7), new G7.a(0), new G7.a(3), new G7.a(1)};

    public static WritableMap a(G7.e eVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("handlerTag", eVar.f2171d);
        writableMapCreateMap.putInt("state", eVar.f2173f);
        writableMapCreateMap.putInt("numberOfTouches", eVar.f2180o);
        writableMapCreateMap.putInt("eventType", eVar.f2179n);
        writableMapCreateMap.putInt("pointerType", eVar.f2163D);
        WritableArray writableArray = eVar.f2177l;
        eVar.f2177l = null;
        if (writableArray != null) {
            writableMapCreateMap.putArray("changedTouches", writableArray);
        }
        WritableArray writableArray2 = eVar.f2178m;
        eVar.f2178m = null;
        if (writableArray2 != null) {
            writableMapCreateMap.putArray("allTouches", writableArray2);
        }
        if (eVar.f2167H && eVar.f2173f == 4) {
            writableMapCreateMap.putInt("state", 2);
        }
        return writableMapCreateMap;
    }

    public static WritableMap b(I7.b dataBuilder, int i3, int i10) {
        kotlin.jvm.internal.h.g(dataBuilder, "dataBuilder");
        WritableMap writableMapCreateMap = Arguments.createMap();
        dataBuilder.a(writableMapCreateMap);
        writableMapCreateMap.putInt("state", i3);
        writableMapCreateMap.putInt("oldState", i10);
        return writableMapCreateMap;
    }

    public static d c(G7.e eVar, I7.b dataBuilder, boolean z10) {
        kotlin.jvm.internal.h.g(dataBuilder, "dataBuilder");
        d dVar = (d) d.f2483d.acquire();
        if (dVar == null) {
            dVar = new d();
        }
        View view = eVar.f2172e;
        kotlin.jvm.internal.h.d(view);
        dVar.init(UIManagerHelper.getSurfaceId(view), view.getId());
        dVar.f2484a = dataBuilder;
        dVar.c = z10;
        dVar.f2485b = eVar.f2184s;
        return dVar;
    }
}
