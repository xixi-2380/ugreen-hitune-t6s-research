package io.mimi.sdk.ux.flow;

import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32597b;

    public q(String str, int i3) {
        str = (i3 & 1) != 0 ? "" : str;
        boolean z10 = (i3 & 2) == 0;
        this.f32596a = str;
        this.f32597b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f32596a.equals(qVar.f32596a) && this.f32597b == qVar.f32597b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final int hashCode() {
        int iHashCode = this.f32596a.hashCode() * 31;
        boolean z10 = this.f32597b;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return ((iHashCode + r3) * 31) + 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ToolbarData(title=");
        sb2.append(this.f32596a);
        sb2.append(", isUpButtonVisible=");
        return AbstractC1141j.q(sb2, this.f32597b, ", isTitleVisible=true)");
    }
}
