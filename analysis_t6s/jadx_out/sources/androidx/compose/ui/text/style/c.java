package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12405a;

    public c(long j) {
        this.f12405a = j;
        if (j == C0737u.f11263f) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // androidx.compose.ui.text.style.m
    public final float a() {
        return C0737u.d(this.f12405a);
    }

    @Override // androidx.compose.ui.text.style.m
    public final long b() {
        return this.f12405a;
    }

    @Override // androidx.compose.ui.text.style.m
    public final AbstractC0734q d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && C0737u.c(this.f12405a, ((c) obj).f12405a);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f12405a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C0737u.i(this.f12405a)) + ')';
    }
}
