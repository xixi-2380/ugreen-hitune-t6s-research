package R1;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayDeque f4411b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4412a;

    static {
        char[] cArr = p071f2.n.f30308a;
        f4411b = new ArrayDeque(0);
    }

    public static p a(Object obj) {
        p pVar;
        ArrayDeque arrayDeque = f4411b;
        synchronized (arrayDeque) {
            pVar = (p) arrayDeque.poll();
        }
        if (pVar == null) {
            pVar = new p();
        }
        pVar.f4412a = obj;
        return pVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p) && this.f4412a.equals(((p) obj).f4412a);
    }

    public final int hashCode() {
        return this.f4412a.hashCode();
    }
}
