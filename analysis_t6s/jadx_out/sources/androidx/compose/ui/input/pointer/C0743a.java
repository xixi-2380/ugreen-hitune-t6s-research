package androidx.compose.ui.input.pointer;

/* JADX INFO: renamed from: androidx.compose.ui.input.pointer.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0743a implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11385b;

    public C0743a(int i3) {
        this.f11385b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0743a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f11385b == ((C0743a) obj).f11385b;
    }

    public final int hashCode() {
        return this.f11385b;
    }

    public final String toString() {
        return D0.c.m(new StringBuilder("AndroidPointerIcon(type="), this.f11385b, ')');
    }
}
