package androidx.compose.foundation;

import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f8427a;

    public g0(Magnifier magnifier) {
        this.f8427a = magnifier;
    }

    @Override // androidx.compose.foundation.e0
    public void a(long j, long j2, float f10) {
        this.f8427a.show(F.c.d(j), F.c.e(j));
    }

    public final void b() {
        this.f8427a.dismiss();
    }

    public final long c() {
        return F0.a.a(this.f8427a.getWidth(), this.f8427a.getHeight());
    }

    public final void d() {
        this.f8427a.update();
    }
}
