package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8428a;

    public /* synthetic */ A(int i3) {
        this.f8428a = i3;
    }

    public final float a(long j) {
        switch (this.f8428a) {
            case 0:
                return F.c.c(j);
            case 1:
                return Math.abs(F.c.d(j));
            default:
                return Math.abs(F.c.e(j));
        }
    }

    public final long b(float f10, long j) {
        switch (this.f8428a) {
            case 0:
                float fC = F.c.c(j);
                return F.c.f(j, F.c.h(f10, p000a.a.b(F.c.d(j) / fC, F.c.e(j) / fC)));
            case 1:
                return p000a.a.b(F.c.d(j) - (Math.signum(F.c.d(j)) * f10), F.c.e(j));
            default:
                return p000a.a.b(F.c.d(j), F.c.e(j) - (Math.signum(F.c.e(j)) * f10));
        }
    }
}
