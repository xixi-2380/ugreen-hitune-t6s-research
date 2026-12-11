package com.horcrux.svg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f22509b;

    public /* synthetic */ y0(int i3, Runnable runnable) {
        this.f22508a = i3;
        this.f22509b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22508a) {
            case 0:
                SvgView svgViewByTag = SvgViewManager.getSvgViewByTag(((z0) this.f22509b).f22518a);
                if (svgViewByTag != null) {
                    svgViewByTag.setToDataUrlTask(new y0(2, this));
                    break;
                }
                break;
            case 1:
                z0 z0Var = (z0) this.f22509b;
                SvgViewModule.toDataURL(z0Var.f22518a, z0Var.f22519b, z0Var.c, z0Var.f22520d + 1);
                break;
            default:
                z0 z0Var2 = (z0) ((y0) this.f22509b).f22509b;
                SvgViewModule.toDataURL(z0Var2.f22518a, z0Var2.f22519b, z0Var2.c, z0Var2.f22520d + 1);
                break;
        }
    }
}
