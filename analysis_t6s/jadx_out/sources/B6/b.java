package B6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f324b;

    public /* synthetic */ b(c cVar, int i3) {
        this.f323a = i3;
        this.f324b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f323a) {
            case 0:
                c cVar = this.f324b;
                int i3 = cVar.f333i;
                if (i3 != 1) {
                    if (i3 != 2) {
                        F6.b.j("ignore state:" + cVar.f333i, cVar.f327b);
                        cVar.f();
                    } else if (!c.d(cVar)) {
                        cVar.f();
                    } else {
                        cVar.g();
                    }
                } else if (c.d(cVar)) {
                    cVar.g();
                }
                break;
            default:
                c cVar2 = this.f324b;
                if (cVar2.f329e == null) {
                    F6.b.j("no callback registered", cVar2.f327b);
                }
                cVar2.j();
                break;
        }
    }
}
