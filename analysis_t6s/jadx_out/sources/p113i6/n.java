package p113i6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f31098b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31100e;

    public n(g gVar, i iVar, int i3, int i10, boolean z10) {
        this.f31097a = gVar;
        this.f31098b = iVar;
        this.f31099d = i3;
        this.f31100e = i10;
        this.c = z10;
    }

    @Override // p113i6.l
    public final boolean a() {
        if (this.c) {
            return true;
        }
        return (this.f31100e < 29 && this.f31099d < 23) || this.f31097a.a();
    }

    @Override // p113i6.l
    public final boolean b() {
        i iVar = this.f31098b;
        boolean zA = true;
        for (String[] strArr : iVar.f31090b) {
            zA &= iVar.f31089a.a(strArr);
        }
        return zA;
    }
}
