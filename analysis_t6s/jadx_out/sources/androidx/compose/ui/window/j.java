package androidx.compose.ui.window;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12517b;
    public final SecureFlagPolicy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12519e;

    public j(SecureFlagPolicy secureFlagPolicy, boolean z10) {
        this.f12516a = true;
        this.f12517b = true;
        this.c = secureFlagPolicy;
        this.f12518d = z10;
        this.f12519e = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f12516a == jVar.f12516a && this.f12517b == jVar.f12517b && this.c == jVar.c && this.f12518d == jVar.f12518d && this.f12519e == jVar.f12519e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12519e) + d1.e((this.c.hashCode() + d1.e(Boolean.hashCode(this.f12516a) * 31, 31, this.f12517b)) * 31, 31, this.f12518d);
    }

    public j() {
        this(SecureFlagPolicy.Inherit, true);
    }
}
