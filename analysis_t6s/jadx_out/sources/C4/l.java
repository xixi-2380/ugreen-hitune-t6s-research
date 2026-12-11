package C4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0171f f608b = new C0171f(0);
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f609d;

    public l(Object obj) {
        this.f607a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return this.f607a.equals(((l) obj).f607a);
    }

    public final int hashCode() {
        return this.f607a.hashCode();
    }
}
