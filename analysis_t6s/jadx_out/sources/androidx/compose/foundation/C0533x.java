package androidx.compose.foundation;

/* JADX INFO: renamed from: androidx.compose.foundation.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0533x extends AbstractC0414b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p051dc.a f9721t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0493t f9722u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0534y f9723v;

    public C0533x(androidx.compose.foundation.interaction.m mVar, androidx.compose.ui.semantics.h hVar, p051dc.a aVar, p051dc.a aVar2, p051dc.a aVar3, String str, String str2, boolean z10) {
        super(mVar, z10, aVar);
        this.f9721t = aVar2;
        C0493t c0493t = new C0493t(z10, str2, hVar, aVar, str, aVar2);
        M0(c0493t);
        this.f9722u = c0493t;
        C0413a c0413a = this.f8396s;
        p051dc.a aVar4 = this.f9721t;
        C0534y c0534y = new C0534y(z10, mVar, aVar, c0413a);
        c0534y.f9724v = aVar4;
        c0534y.w = aVar3;
        M0(c0534y);
        this.f9723v = c0534y;
    }

    @Override // androidx.compose.foundation.AbstractC0414b
    public final AbstractC0415c P0() {
        return this.f9723v;
    }
}
