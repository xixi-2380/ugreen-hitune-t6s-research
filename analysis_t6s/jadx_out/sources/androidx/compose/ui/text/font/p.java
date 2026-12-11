package androidx.compose.ui.text.font;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12263a;

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f12263a == ((p) obj).f12263a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12263a);
    }

    public final String toString() {
        int i3 = this.f12263a;
        if (i3 == 0) {
            return ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        return i3 == 1 ? "Italic" : "Invalid";
    }
}
