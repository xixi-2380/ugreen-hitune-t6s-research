package M5;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N5.b f3391b;
    public final /* synthetic */ d c;

    public /* synthetic */ a(d dVar, N5.b bVar, int i3) {
        this.f3390a = i3;
        this.c = dVar;
        this.f3391b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3390a) {
            case 0:
                this.c.c(this.f3391b);
                break;
            default:
                this.c.c(this.f3391b);
                break;
        }
    }
}
