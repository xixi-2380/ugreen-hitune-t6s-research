package U9;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5246a;

    public c(i value) {
        kotlin.jvm.internal.h.g(value, "value");
        this.f5246a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.h.b(this.f5246a, ((c) obj).f5246a);
    }

    public final int hashCode() {
        return this.f5246a.hashCode();
    }

    public final String toString() {
        return "StateChanged(value=" + this.f5246a + ")";
    }
}
