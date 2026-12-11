package p146l4;

import Q3.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f35608b;
    public final /* synthetic */ u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2144h f35609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f35610e;

    public /* synthetic */ r(f fVar, u uVar, C2144h c2144h, m mVar, int i3) {
        this.f35607a = i3;
        this.f35608b = fVar;
        this.c = uVar;
        this.f35609d = c2144h;
        this.f35610e = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35607a) {
            case 0:
                f fVar = this.f35608b;
                this.c.y(fVar.f4200a, fVar.f4201b, this.f35609d, this.f35610e);
                break;
            case 1:
                f fVar2 = this.f35608b;
                this.c.t(fVar2.f4200a, fVar2.f4201b, this.f35609d, this.f35610e);
                break;
            default:
                f fVar3 = this.f35608b;
                this.c.u(fVar3.f4200a, fVar3.f4201b, this.f35609d, this.f35610e);
                break;
        }
    }
}
