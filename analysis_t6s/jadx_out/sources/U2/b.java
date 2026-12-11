package U2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f5080b;

    public /* synthetic */ b(e eVar, int i3) {
        this.f5079a = i3;
        this.f5080b = eVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f5079a) {
            case 0:
                return new d(this.f5080b);
            case 1:
                e eVar = this.f5080b;
                return eVar.f5088a.l(eVar.f5091e);
            default:
                e eVar2 = this.f5080b;
                return eVar2.f5088a.l(eVar2.f5092f);
        }
    }
}
