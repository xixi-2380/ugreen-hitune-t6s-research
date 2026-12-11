package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureFlagPolicy f9962a;

    public O1(SecureFlagPolicy secureFlagPolicy) {
        this.f9962a = secureFlagPolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O1) {
            return this.f9962a == ((O1) obj).f9962a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + androidx.appcompat.widget.d1.e(this.f9962a.hashCode() * 31, 31, true);
    }
}
