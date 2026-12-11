package kotlinx.coroutines.channels;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f35115b = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35116a;

    public static final Throwable a(Object obj) {
        h hVar = obj instanceof h ? (h) obj : null;
        if (hVar != null) {
            return hVar.f35114a;
        }
        return null;
    }

    public static final Object b(Object obj) {
        if (obj instanceof i) {
            return null;
        }
        return obj;
    }

    public static String c(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return kotlin.jvm.internal.h.b(this.f35116a, ((j) obj).f35116a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f35116a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return c(this.f35116a);
    }
}
