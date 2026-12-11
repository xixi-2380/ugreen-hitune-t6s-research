package Y0;

import android.view.ViewGroup;

/* JADX INFO: renamed from: Y0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0278d extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5979a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f5980b;

    public C0278d(ViewGroup viewGroup) {
        this.f5980b = viewGroup;
    }

    @Override // Y0.y, Y0.u
    public final void a(x xVar) {
        if (!this.f5979a) {
            p078fc.b.Z(this.f5980b, false);
        }
        xVar.B(this);
    }

    @Override // Y0.y, Y0.u
    public final void b() {
        p078fc.b.Z(this.f5980b, false);
    }

    @Override // Y0.y, Y0.u
    public final void d() {
        p078fc.b.Z(this.f5980b, true);
    }

    @Override // Y0.y, Y0.u
    public final void e(x xVar) {
        p078fc.b.Z(this.f5980b, false);
        this.f5979a = true;
    }
}
