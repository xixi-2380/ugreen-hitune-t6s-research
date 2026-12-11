package androidx.compose.runtime.saveable;

import com.google.common.reflect.x;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f10891b;
    public final LinkedHashMap c;

    public h(Map map, Function1 function1) {
        this.f10890a = function1;
        this.f10891b = map != null ? E.U(map) : new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    public final Map a() {
        LinkedHashMap linkedHashMapU = E.U(this.f10891b);
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((p051dc.a) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!c(objInvoke)) {
                        throw new IllegalStateException(a.a(objInvoke).toString());
                    }
                    linkedHashMapU.put(str, t.X(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    Object objInvoke2 = ((p051dc.a) list.get(i3)).invoke();
                    if (objInvoke2 != null && !c(objInvoke2)) {
                        throw new IllegalStateException(a.a(objInvoke2).toString());
                    }
                    arrayList.add(objInvoke2);
                }
                linkedHashMapU.put(str, arrayList);
            }
        }
        return linkedHashMapU;
    }

    @Override // androidx.compose.runtime.saveable.g
    public final boolean c(Object obj) {
        return ((Boolean) this.f10890a.invoke(obj)).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.g
    public final Object d(String str) {
        LinkedHashMap linkedHashMap = this.f10891b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    @Override // androidx.compose.runtime.saveable.g
    public final f e(String str, p051dc.a aVar) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!F0.a.L(str.charAt(i3))) {
                LinkedHashMap linkedHashMap = this.c;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(aVar);
                return new x(11, this, str, aVar);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
