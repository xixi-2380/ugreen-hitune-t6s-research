package io.mimi.sdk.core.internal.processing.recommendation;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31461b;
    public final boolean c;

    public a(boolean z10, boolean z11, boolean z12) {
        this.f31460a = z10;
        this.f31461b = z11;
        this.c = z12;
    }

    public static a b(a aVar, boolean z10, boolean z11, int i3) {
        boolean z12 = aVar.f31460a;
        if ((i3 & 2) != 0) {
            z10 = aVar.f31461b;
        }
        if ((i3 & 4) != 0) {
            z11 = aVar.c;
        }
        aVar.getClass();
        return new a(z12, z10, z11);
    }

    public final boolean a() {
        return this.f31460a || this.f31461b || this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f31460a == aVar.f31460a && this.f31461b == aVar.f31461b && this.c == aVar.c;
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
        boolean z10 = this.f31460a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i3 = r3 * 31;
        boolean z11 = this.f31461b;
        ?? r5 = z11;
        if (z11) {
            r5 = 1;
        }
        int i10 = (i3 + r5) * 31;
        boolean z12 = this.c;
        return i10 + (z12 ? 1 : z12);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersonalizationCapability(hasYearOfBirth=");
        sb2.append(this.f31460a);
        sb2.append(", hasTestResults=");
        sb2.append(this.f31461b);
        sb2.append(", hasActiveGroup=");
        return d1.u(sb2, this.c, ')');
    }
}
