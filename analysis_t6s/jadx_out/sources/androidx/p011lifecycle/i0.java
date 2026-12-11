package androidx.p011lifecycle;

import D0.d;
import D0.e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f13211a = new d(0);

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        d dVar = this.f13211a;
        if (dVar != null) {
            if (dVar.f792a) {
                d.b(autoCloseable);
                return;
            }
            synchronized (((e) dVar.f793b)) {
                autoCloseable2 = (AutoCloseable) ((LinkedHashMap) dVar.c).put(str, autoCloseable);
            }
            d.b(autoCloseable2);
        }
    }

    public final void b() {
        d dVar = this.f13211a;
        if (dVar != null && !dVar.f792a) {
            dVar.f792a = true;
            synchronized (((e) dVar.f793b)) {
                try {
                    Iterator it = ((LinkedHashMap) dVar.c).values().iterator();
                    while (it.hasNext()) {
                        d.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = ((LinkedHashSet) dVar.f794d).iterator();
                    while (it2.hasNext()) {
                        d.b((AutoCloseable) it2.next());
                    }
                    ((LinkedHashSet) dVar.f794d).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f();
    }

    public final AutoCloseable d(String str) {
        AutoCloseable autoCloseable;
        d dVar = this.f13211a;
        if (dVar == null) {
            return null;
        }
        synchronized (((e) dVar.f793b)) {
            autoCloseable = (AutoCloseable) ((LinkedHashMap) dVar.c).get(str);
        }
        return autoCloseable;
    }

    public void f() {
    }
}
