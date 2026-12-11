package kotlinx.coroutines.channels;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f35114a;

    public h(Throwable th) {
        this.f35114a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return kotlin.jvm.internal.h.b(this.f35114a, ((h) obj).f35114a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f35114a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // kotlinx.coroutines.channels.i
    public final String toString() {
        return "Closed(" + this.f35114a + ')';
    }
}
