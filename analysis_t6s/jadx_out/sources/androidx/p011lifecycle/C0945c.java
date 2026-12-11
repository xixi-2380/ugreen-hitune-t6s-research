package androidx.p011lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0945c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f13191a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13192b;

    public C0945c(HashMap map) {
        this.f13192b = map;
        for (Map.Entry entry : map.entrySet()) {
            Lifecycle$Event lifecycle$Event = (Lifecycle$Event) entry.getValue();
            List arrayList = (List) this.f13191a.get(lifecycle$Event);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f13191a.put(lifecycle$Event, arrayList);
            }
            arrayList.add((C0946d) entry.getKey());
        }
    }

    public static void a(List list, C c, Lifecycle$Event lifecycle$Event, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0946d c0946d = (C0946d) list.get(size);
                Method method = c0946d.f13196b;
                try {
                    int i3 = c0946d.f13195a;
                    if (i3 == 0) {
                        method.invoke(obj, null);
                    } else if (i3 == 1) {
                        method.invoke(obj, c);
                    } else if (i3 == 2) {
                        method.invoke(obj, c, lifecycle$Event);
                    }
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException("Failed to call observer method", e11.getCause());
                }
            }
        }
    }
}
