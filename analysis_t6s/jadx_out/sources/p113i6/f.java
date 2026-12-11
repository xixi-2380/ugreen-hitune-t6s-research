package p113i6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f31083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[][] f31084b;

    public f(h hVar, String[][] strArr) {
        this.f31083a = hVar;
        this.f31084b = strArr;
    }

    public final boolean a() {
        boolean zA = true;
        for (String[] strArr : this.f31084b) {
            zA &= this.f31083a.a(strArr);
        }
        return zA;
    }
}
