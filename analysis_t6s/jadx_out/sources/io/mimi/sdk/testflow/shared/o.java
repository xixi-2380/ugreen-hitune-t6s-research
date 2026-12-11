package io.mimi.sdk.testflow.shared;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32223b;
    public final boolean c;

    public o(Object obj, Object obj2, boolean z10) {
        this.f32222a = obj;
        this.f32223b = obj2;
        this.c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.h.b(this.f32222a, oVar.f32222a) && kotlin.jvm.internal.h.b(this.f32223b, oVar.f32223b) && this.c == oVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    public final int hashCode() {
        Object obj = this.f32222a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f32223b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        boolean z10 = this.c;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode2 + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Spec(from=");
        sb2.append(this.f32222a);
        sb2.append(", to=");
        sb2.append(this.f32223b);
        sb2.append(", bidirectional=");
        return d1.u(sb2, this.c, ')');
    }
}
