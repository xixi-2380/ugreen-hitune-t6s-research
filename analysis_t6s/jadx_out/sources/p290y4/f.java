package p290y4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f39338b;

    public f(int i3, b bVar) {
        this.f39337a = i3;
        this.f39338b = bVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f39337a, ((f) obj).f39337a);
    }
}
