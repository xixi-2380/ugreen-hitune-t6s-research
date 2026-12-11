package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class W implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8667b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8668d;

    public W(float f10, float f11, float f12, float f13) {
        this.f8666a = f10;
        this.f8667b = f11;
        this.c = f12;
        this.f8668d = f13;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float a() {
        return this.f8668d;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float b(LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? this.f8666a : this.c;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float c(LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? this.c : this.f8666a;
    }

    @Override // androidx.compose.foundation.layout.U
    public final float d() {
        return this.f8667b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof W)) {
            return false;
        }
        W w = (W) obj;
        return T.e.a(this.f8666a, w.f8666a) && T.e.a(this.f8667b, w.f8667b) && T.e.a(this.c, w.c) && T.e.a(this.f8668d, w.f8668d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f8668d) + d1.b(d1.b(Float.hashCode(this.f8666a) * 31, this.f8667b, 31), this.c, 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) T.e.b(this.f8666a)) + ", top=" + ((Object) T.e.b(this.f8667b)) + ", end=" + ((Object) T.e.b(this.c)) + ", bottom=" + ((Object) T.e.b(this.f8668d)) + ')';
    }
}
