package androidx.compose.ui.viewinterop;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f12480b;

    public /* synthetic */ a(p051dc.a aVar, int i3) {
        this.f12479a = i3;
        this.f12480b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12479a) {
            case 0:
                this.f12480b.invoke();
                break;
            default:
                this.f12480b.invoke();
                break;
        }
    }
}
