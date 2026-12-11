package androidx.compose.ui.window;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12544b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SecureFlagPolicy f12545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12547f;

    public s(boolean z10, int i3) {
        z10 = (i3 & 1) != 0 ? false : z10;
        SecureFlagPolicy secureFlagPolicy = SecureFlagPolicy.Inherit;
        boolean z11 = (i3 & 32) != 0;
        this.f12543a = z10;
        this.f12544b = true;
        this.c = true;
        this.f12545d = secureFlagPolicy;
        this.f12546e = true;
        this.f12547f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f12543a == sVar.f12543a && this.f12544b == sVar.f12544b && this.c == sVar.c && this.f12545d == sVar.f12545d && this.f12546e == sVar.f12546e && this.f12547f == sVar.f12547f;
    }

    public final int hashCode() {
        boolean z10 = this.f12544b;
        return Boolean.hashCode(false) + d1.e(d1.e((this.f12545d.hashCode() + d1.e(d1.e(d1.e(Boolean.hashCode(z10) * 31, 31, this.f12543a), 31, z10), 31, this.c)) * 31, 31, this.f12546e), 31, this.f12547f);
    }
}
