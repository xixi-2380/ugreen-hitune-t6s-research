package androidx.compose.foundation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC0414b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0493t f9155t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0492s f9156u;

    public r(androidx.compose.foundation.interaction.m mVar, boolean z10, String str, androidx.compose.ui.semantics.h hVar, p051dc.a aVar) {
        super(mVar, z10, aVar);
        C0493t c0493t = new C0493t(z10, str, hVar, aVar, null, null);
        M0(c0493t);
        this.f9155t = c0493t;
        C0492s c0492s = new C0492s(z10, mVar, aVar, this.f8396s);
        M0(c0492s);
        this.f9156u = c0492s;
    }

    @Override // androidx.compose.foundation.AbstractC0414b
    public final AbstractC0415c P0() {
        return this.f9156u;
    }
}
