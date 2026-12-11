package Z4;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends p081g0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p058e3.a f6546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f6547i;

    public c(e eVar, p058e3.a aVar) {
        this.f6547i = eVar;
        this.f6546h = aVar;
    }

    @Override // p081g0.b
    public final void g(int i3) {
        this.f6547i.f6560m = true;
        this.f6546h.u(i3);
    }

    @Override // p081g0.b
    public final void h(Typeface typeface) {
        e eVar = this.f6547i;
        eVar.f6561n = Typeface.create(typeface, eVar.c);
        eVar.f6560m = true;
        this.f6546h.v(eVar.f6561n, false);
    }
}
