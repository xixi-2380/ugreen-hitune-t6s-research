package H7;

import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f2491a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f2492b = new SparseArray();
    public final SparseArray c = new SparseArray();

    public final synchronized boolean a(int i3, int i10, int i11) {
        boolean z10;
        G7.e eVar = (G7.e) this.f2491a.get(i3);
        if (eVar != null) {
            b(eVar);
            eVar.k = i11;
            g(i10, eVar);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10;
    }

    public final synchronized void b(G7.e eVar) {
        try {
            Integer num = (Integer) this.f2492b.get(eVar.f2171d);
            if (num != null) {
                this.f2492b.remove(eVar.f2171d);
                ArrayList arrayList = (ArrayList) this.c.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(eVar);
                    }
                    if (arrayList.size() == 0) {
                        this.c.remove(num.intValue());
                    }
                }
            }
            if (eVar.f2172e != null) {
                UiThreadUtil.runOnUiThread(new G7.c(1, eVar));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(int i3) {
        G7.e eVar = (G7.e) this.f2491a.get(i3);
        if (eVar != null) {
            b(eVar);
            this.f2491a.remove(i3);
        }
    }

    public final synchronized G7.e d(int i3) {
        return (G7.e) this.f2491a.get(i3);
    }

    public final synchronized ArrayList e(View view) {
        ArrayList arrayList;
        int id2 = view.getId();
        synchronized (this) {
            arrayList = (ArrayList) this.c.get(id2);
        }
        return arrayList;
        return arrayList;
    }

    public final synchronized void f(G7.e eVar) {
        this.f2491a.put(eVar.f2171d, eVar);
    }

    public final synchronized void g(int i3, G7.e eVar) {
        try {
            if (this.f2492b.get(eVar.f2171d) != null) {
                throw new IllegalStateException(("Handler " + eVar + " already attached").toString());
            }
            this.f2492b.put(eVar.f2171d, Integer.valueOf(i3));
            Object obj = this.c.get(i3);
            if (obj == null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(eVar);
                this.c.put(i3, arrayList);
            } else {
                synchronized (obj) {
                    ((ArrayList) obj).add(eVar);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
