package androidx.core.view;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0885m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f12766a;

    public C0885m(DisplayCutout displayCutout) {
        this.f12766a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0885m.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f12766a, ((C0885m) obj).f12766a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f12766a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f12766a + "}";
    }
}
