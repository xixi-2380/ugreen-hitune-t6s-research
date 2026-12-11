package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f7915b;

    public /* synthetic */ m1(Toolbar toolbar, int i3) {
        this.f7914a = i3;
        this.f7915b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7914a) {
            case 0:
                o1 o1Var = this.f7915b.f7740M;
                p167n.l lVar = o1Var == null ? null : o1Var.f7924b;
                if (lVar != null) {
                    lVar.collapseActionView();
                }
                break;
            default:
                this.f7915b.n();
                break;
        }
    }
}
