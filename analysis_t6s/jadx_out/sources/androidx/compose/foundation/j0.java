package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f8583a = new j0();

    @Override // androidx.compose.foundation.f0
    public final e0 a(View view, boolean z10, long j, float f10, float f11, boolean z11, T.b bVar, float f12) {
        if (z10) {
            return new i0(new Magnifier(view));
        }
        long jV0 = bVar.v0(j);
        float fK0 = bVar.k0(f10);
        float fK1 = bVar.k0(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jV0 != F.f.c) {
            builder.setSize(p078fc.b.X(F.f.d(jV0)), p078fc.b.X(F.f.b(jV0)));
        }
        if (!Float.isNaN(fK0)) {
            builder.setCornerRadius(fK0);
        }
        if (!Float.isNaN(fK1)) {
            builder.setElevation(fK1);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new i0(builder.build());
    }

    @Override // androidx.compose.foundation.f0
    public final boolean b() {
        return true;
    }
}
