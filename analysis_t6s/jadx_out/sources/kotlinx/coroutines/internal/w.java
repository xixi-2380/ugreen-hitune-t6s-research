package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements kotlin.coroutines.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f35313a;

    public w(ThreadLocal threadLocal) {
        this.f35313a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && kotlin.jvm.internal.h.b(this.f35313a, ((w) obj).f35313a);
    }

    public final int hashCode() {
        return this.f35313a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f35313a + ')';
    }
}
