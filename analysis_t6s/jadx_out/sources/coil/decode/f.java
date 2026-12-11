package coil.decode;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f14215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14216b;

    public f(Drawable drawable, boolean z10) {
        this.f14215a = drawable;
        this.f14216b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f14215a, fVar.f14215a) && this.f14216b == fVar.f14216b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f14216b) + (this.f14215a.hashCode() * 31);
    }
}
