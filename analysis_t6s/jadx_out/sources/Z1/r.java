package Z1;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6476a = Collections.newSetFromMap(new WeakHashMap());

    @Override // Z1.h
    public final void onDestroy() {
        Iterator it = p071f2.n.e(this.f6476a).iterator();
        while (it.hasNext()) {
            ((p028c2.e) it.next()).onDestroy();
        }
    }

    @Override // Z1.h
    public final void onStart() {
        Iterator it = p071f2.n.e(this.f6476a).iterator();
        while (it.hasNext()) {
            ((p028c2.e) it.next()).onStart();
        }
    }

    @Override // Z1.h
    public final void onStop() {
        Iterator it = p071f2.n.e(this.f6476a).iterator();
        while (it.hasNext()) {
            ((p028c2.e) it.next()).onStop();
        }
    }
}
