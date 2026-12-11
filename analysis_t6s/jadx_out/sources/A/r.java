package A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f40d;

    public r(h hVar) {
        this.f40d = hVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.c;
        this.c = i3 + 2;
        Object[] objArr = this.f37a;
        return new b(this.f40d, objArr[i3], objArr[i3 + 1]);
    }
}
