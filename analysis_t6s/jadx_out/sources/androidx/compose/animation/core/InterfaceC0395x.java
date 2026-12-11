package androidx.compose.animation.core;

/* JADX INFO: renamed from: androidx.compose.animation.core.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0395x extends InterfaceC0379g {
    @Override // androidx.compose.animation.core.InterfaceC0379g
    default c0 a(Z z10) {
        return new D1.e(this);
    }

    default float b(float f10, float f11, float f12) {
        return d(e(f10, f11, f12), f10, f11, f12);
    }

    float c(long j, float f10, float f11, float f12);

    float d(long j, float f10, float f11, float f12);

    long e(float f10, float f11, float f12);
}
