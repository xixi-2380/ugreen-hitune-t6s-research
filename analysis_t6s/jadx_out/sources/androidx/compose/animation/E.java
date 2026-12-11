package androidx.compose.animation;

import androidx.compose.animation.core.InterfaceC0394w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0394w f8102b;

    public E(float f10, InterfaceC0394w interfaceC0394w) {
        this.f8101a = f10;
        this.f8102b = interfaceC0394w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return Float.compare(this.f8101a, e10.f8101a) == 0 && kotlin.jvm.internal.h.b(this.f8102b, e10.f8102b);
    }

    public final int hashCode() {
        return this.f8102b.hashCode() + (Float.hashCode(this.f8101a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f8101a + ", animationSpec=" + this.f8102b + ')';
    }
}
