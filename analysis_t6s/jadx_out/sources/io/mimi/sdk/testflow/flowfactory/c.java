package io.mimi.sdk.testflow.flowfactory;

import androidx.appcompat.widget.d1;
import io.mimi.hte.EarSideType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EarSideType f32064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32065b;

    public c(EarSideType side, boolean z10) {
        kotlin.jvm.internal.h.g(side, "side");
        this.f32064a = side;
        this.f32065b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f32064a == cVar.f32064a && this.f32065b == cVar.f32065b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f32064a.hashCode() * 31;
        boolean z10 = this.f32065b;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EarInfo(side=");
        sb2.append(this.f32064a);
        sb2.append(", isFirstSide=");
        return d1.u(sb2, this.f32065b, ')');
    }
}
