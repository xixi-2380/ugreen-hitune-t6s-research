package androidx.compose.ui.focus;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11069a;

    public static String a(int i3) {
        if (i3 == 1) {
            return "Next";
        }
        if (i3 == 2) {
            return "Previous";
        }
        if (i3 == 3) {
            return "Left";
        }
        if (i3 == 4) {
            return "Right";
        }
        if (i3 == 5) {
            return "Up";
        }
        if (i3 == 6) {
            return "Down";
        }
        if (i3 == 7) {
            return ReactEditTextInputConnectionWrapper.ENTER_KEY_VALUE;
        }
        return i3 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f11069a == ((c) obj).f11069a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11069a);
    }

    public final String toString() {
        return a(this.f11069a);
    }
}
