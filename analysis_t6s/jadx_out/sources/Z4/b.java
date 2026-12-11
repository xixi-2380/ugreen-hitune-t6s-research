package Z4;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends p058e3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Typeface f6544b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6545d;

    public b(a aVar, Typeface typeface) {
        this.f6544b = typeface;
        this.c = aVar;
    }

    @Override // p058e3.a
    public final void u(int i3) {
        if (this.f6545d) {
            return;
        }
        this.c.t(this.f6544b);
    }

    @Override // p058e3.a
    public final void v(Typeface typeface, boolean z10) {
        if (this.f6545d) {
            return;
        }
        this.c.t(typeface);
    }
}
