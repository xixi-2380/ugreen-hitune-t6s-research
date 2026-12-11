package p139ka;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f33798b;

    public /* synthetic */ c(e eVar, int i3) {
        this.f33797a = i3;
        this.f33798b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33797a) {
            case 0:
                this.f33798b.f33800a.H();
                break;
            case 1:
                this.f33798b.f33800a.getClass();
                break;
            case 2:
                this.f33798b.f33800a.I();
                break;
            default:
                this.f33798b.f33800a.H();
                break;
        }
    }
}
