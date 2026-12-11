package L3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f3174b;

    public /* synthetic */ b(i iVar, int i3) {
        this.f3173a = i3;
        this.f3174b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3173a) {
            case 0:
                i iVar = this.f3174b;
                iVar.onLayout(false, iVar.getLeft(), iVar.getTop(), iVar.getRight(), iVar.getBottom());
                break;
            default:
                this.f3174b.b();
                break;
        }
    }
}
