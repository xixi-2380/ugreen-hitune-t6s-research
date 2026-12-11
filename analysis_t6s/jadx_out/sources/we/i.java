package we;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f38330d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f38331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f38332b;
    public i c;

    public static i a(n nVar, Object obj) {
        ArrayList arrayList = f38330d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    i iVar = new i();
                    iVar.f38331a = obj;
                    iVar.f38332b = nVar;
                    return iVar;
                }
                i iVar2 = (i) arrayList.remove(size - 1);
                iVar2.f38331a = obj;
                iVar2.f38332b = nVar;
                iVar2.c = null;
                return iVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
