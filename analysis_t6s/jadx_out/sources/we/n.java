package we;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f38343b;
    public volatile boolean c = true;

    public n(Object obj, l lVar) {
        this.f38342a = obj;
        this.f38343b = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f38342a == nVar.f38342a && this.f38343b.equals(nVar.f38343b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f38343b.f38339f.hashCode() + this.f38342a.hashCode();
    }
}
