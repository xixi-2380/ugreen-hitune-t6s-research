package p032c6;

import Z5.j;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends WeakReference {
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean equals(Object obj) {
        if (!(obj instanceof WeakReference)) {
            return false;
        }
        j jVar = (j) get();
        Object obj2 = ((WeakReference) obj).get();
        return jVar != null && (obj2 instanceof j) && jVar.a().equals(((j) obj2).a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        if (get() != 0) {
            return ((j) get()).hashCode();
        }
        return 0;
    }
}
