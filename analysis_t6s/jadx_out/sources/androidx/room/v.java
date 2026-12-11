package androidx.room;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13646a;

    public v(int i3) {
        switch (i3) {
            case 1:
                this.f13646a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f13646a = new LinkedHashMap();
                break;
        }
    }

    public void a(R0.a... migrations) {
        kotlin.jvm.internal.h.g(migrations, "migrations");
        for (R0.a aVar : migrations) {
            int i3 = aVar.startVersion;
            int i10 = aVar.endVersion;
            Integer numValueOf = Integer.valueOf(i3);
            LinkedHashMap linkedHashMap = this.f13646a;
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i10))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i10)) + " with " + aVar);
            }
            treeMap2.put(Integer.valueOf(i10), aVar);
        }
    }
}
