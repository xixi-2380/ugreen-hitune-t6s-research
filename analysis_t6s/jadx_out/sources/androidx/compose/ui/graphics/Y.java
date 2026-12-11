package androidx.compose.ui.graphics;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC0734q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11159a;

    public Y(long j) {
        this.f11159a = j;
    }

    @Override // androidx.compose.ui.graphics.AbstractC0734q
    public final void a(float f10, long j, C4.u uVar) {
        uVar.l(1.0f);
        long jB = this.f11159a;
        if (f10 != 1.0f) {
            jB = C0737u.b(C0737u.d(jB) * f10, jB);
        }
        uVar.p(jB);
        if (((Shader) uVar.f640e) != null) {
            uVar.t(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Y) {
            return C0737u.c(this.f11159a, ((Y) obj).f11159a);
        }
        return false;
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f11159a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C0737u.i(this.f11159a)) + ')';
    }
}
