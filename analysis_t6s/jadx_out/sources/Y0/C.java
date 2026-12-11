package Y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f5949b;

    public /* synthetic */ C() {
        this.f5948a = 1;
    }

    @Override // Y0.y, Y0.u
    public void a(x xVar) {
        switch (this.f5948a) {
            case 1:
                D d10 = (D) this.f5949b;
                int i3 = d10.f5952G - 1;
                d10.f5952G = i3;
                if (i3 == 0) {
                    d10.f5953H = false;
                    d10.n();
                }
                xVar.B(this);
                break;
            case 2:
                this.f5949b.E();
                xVar.B(this);
                break;
        }
    }

    @Override // Y0.y, Y0.u
    public void c(x xVar) {
        switch (this.f5948a) {
            case 1:
                D d10 = (D) this.f5949b;
                if (!d10.f5953H) {
                    d10.M();
                    d10.f5953H = true;
                }
                break;
        }
    }

    @Override // Y0.y, Y0.u
    public void e(x xVar) {
        switch (this.f5948a) {
            case 0:
                D d10 = (D) this.f5949b;
                d10.f5950E.remove(xVar);
                if (!d10.t()) {
                    d10.y(d10, w.f6023f1, false);
                    d10.f6044r = true;
                    d10.y(d10, w.f6022e1, false);
                }
                break;
        }
    }

    public /* synthetic */ C(x xVar, int i3) {
        this.f5948a = i3;
        this.f5949b = xVar;
    }
}
