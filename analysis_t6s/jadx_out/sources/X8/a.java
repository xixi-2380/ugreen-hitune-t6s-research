package X8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5751b;

    public /* synthetic */ a(c cVar, int i3) {
        this.f5750a = i3;
        this.f5751b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5750a) {
            case 0:
                this.f5751b.f5753a.H();
                break;
            case 1:
                this.f5751b.f5753a.I();
                break;
            default:
                this.f5751b.f5753a.H();
                break;
        }
    }
}
