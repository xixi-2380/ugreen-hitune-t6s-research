package androidx.compose.ui.input.pointer;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11440a;

    public /* synthetic */ v(int i3) {
        this.f11440a = i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f11440a == ((v) obj).f11440a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11440a);
    }

    public final String toString() {
        return d1.o("PointerKeyboardModifiers(packedValue=", this.f11440a, ')');
    }
}
