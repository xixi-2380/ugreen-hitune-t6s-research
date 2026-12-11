package j8;

import Nb.p;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Comparable {
    public b a() {
        return b.f33501a;
    }

    public abstract void b(p pVar, z zVar);

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a other = (a) obj;
        h.g(other, "other");
        other.a().getClass();
        a().getClass();
        return 0;
    }
}
