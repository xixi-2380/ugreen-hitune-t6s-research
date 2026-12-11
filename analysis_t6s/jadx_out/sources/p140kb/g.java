package p140kb;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33815b;

    public g(boolean z10, int i3) {
        this.f33814a = z10;
        this.f33815b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f33814a == gVar.f33814a && this.f33815b == gVar.f33815b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z10 = this.f33814a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return Integer.hashCode(this.f33815b) + (r3 * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OvadModuleState(isEnabled=");
        sb2.append(this.f33814a);
        sb2.append(", attenuation=");
        return c.m(sb2, this.f33815b, ')');
    }
}
