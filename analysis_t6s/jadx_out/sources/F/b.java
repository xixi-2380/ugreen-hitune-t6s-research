package F;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1546a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1547b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1549e;

    public /* synthetic */ b() {
    }

    public void a(float f10, float f11, float f12, float f13) {
        this.f1547b = Math.max(f10, this.f1547b);
        this.c = Math.max(f11, this.c);
        this.f1548d = Math.min(f12, this.f1548d);
        this.f1549e = Math.min(f13, this.f1549e);
    }

    public boolean b() {
        return this.f1547b >= this.f1548d || this.c >= this.f1549e;
    }

    public float c() {
        return this.f1547b + this.f1548d;
    }

    public float d() {
        return this.c + this.f1549e;
    }

    public final String toString() {
        switch (this.f1546a) {
            case 0:
                return "MutableRect(" + R5.a.X(this.f1547b) + ", " + R5.a.X(this.c) + ", " + R5.a.X(this.f1548d) + ", " + R5.a.X(this.f1549e) + ')';
            default:
                return "[" + this.f1547b + " " + this.c + " " + this.f1548d + " " + this.f1549e + "]";
        }
    }

    public b(float f10, float f11, float f12, float f13) {
        this.f1547b = f10;
        this.c = f11;
        this.f1548d = f12;
        this.f1549e = f13;
    }

    public b(b bVar) {
        this.f1547b = bVar.f1547b;
        this.c = bVar.c;
        this.f1548d = bVar.f1548d;
        this.f1549e = bVar.f1549e;
    }
}
