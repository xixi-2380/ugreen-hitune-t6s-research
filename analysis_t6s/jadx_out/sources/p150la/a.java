package p150la;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f35664b;

    public /* synthetic */ a(d dVar, int i3) {
        this.f35663a = i3;
        this.f35664b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35663a) {
            case 0:
                this.f35664b.f35667a.getClass();
                break;
            case 1:
                this.f35664b.f35667a.I();
                break;
            default:
                this.f35664b.f35667a.H();
                break;
        }
    }
}
