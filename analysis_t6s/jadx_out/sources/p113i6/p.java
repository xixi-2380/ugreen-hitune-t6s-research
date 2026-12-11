package p113i6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f31106b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31107d;

    public p(g gVar, i iVar, boolean z10, boolean z11) {
        this.f31105a = gVar;
        this.f31106b = iVar;
        this.c = z10;
        this.f31107d = z11;
    }

    @Override // p113i6.l
    public final boolean a() {
        return !(this.c ? false : this.f31107d ^ true) || this.f31105a.a();
    }

    @Override // p113i6.l
    public final boolean b() {
        i iVar = this.f31106b;
        boolean zA = true;
        for (String[] strArr : iVar.f31090b) {
            zA &= iVar.f31089a.a(strArr);
        }
        return zA;
    }
}
