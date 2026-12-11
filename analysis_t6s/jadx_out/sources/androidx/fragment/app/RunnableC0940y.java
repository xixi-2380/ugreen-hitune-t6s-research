package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0940y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f13135b;

    public /* synthetic */ RunnableC0940y(int i3, H h10) {
        this.f13134a = i3;
        this.f13135b = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13134a) {
            case 0:
                this.f13135b.startPostponedEnterTransition();
                break;
            default:
                this.f13135b.callStartTransitionListener(false);
                break;
        }
    }
}
