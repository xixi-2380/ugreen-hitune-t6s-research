package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0319c1 f7721b;

    public /* synthetic */ S0(AbstractC0319c1 abstractC0319c1, int i3) {
        this.f7720a = i3;
        this.f7721b = abstractC0319c1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7720a) {
            case 0:
                this.f7721b.t();
                break;
            default:
                p217r0.a aVar = this.f7721b.f7818Q;
                if (aVar instanceof f1) {
                    aVar.b(null);
                }
                break;
        }
    }
}
