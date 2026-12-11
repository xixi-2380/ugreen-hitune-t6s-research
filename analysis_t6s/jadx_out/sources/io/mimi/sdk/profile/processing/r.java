package io.mimi.sdk.profile.processing;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31900b;
    public final boolean c;

    public r(boolean z10, boolean z11, boolean z12) {
        this.f31899a = z10;
        this.f31900b = z11;
        this.c = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f31899a == rVar.f31899a && this.f31900b == rVar.f31900b && this.c == rVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        boolean z10 = this.f31899a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i3 = r3 * 31;
        boolean z11 = this.f31900b;
        ?? r5 = z11;
        if (z11) {
            r5 = 1;
        }
        int i10 = (i3 + r5) * 31;
        boolean z12 = this.c;
        return i10 + (z12 ? 1 : z12);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PresetAvailability(softer=");
        sb2.append(this.f31899a);
        sb2.append(", recommended=");
        sb2.append(this.f31900b);
        sb2.append(", richer=");
        return d1.u(sb2, this.c, ')');
    }
}
