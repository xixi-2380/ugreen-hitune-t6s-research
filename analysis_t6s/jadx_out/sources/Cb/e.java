package Cb;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.testflow.flowfactory.f f714b;
    public final boolean c;

    public e(h configuration, io.mimi.sdk.testflow.flowfactory.f fVar, boolean z10) {
        kotlin.jvm.internal.h.g(configuration, "configuration");
        this.f713a = configuration;
        this.f714b = fVar;
        this.c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f713a, eVar.f713a) && kotlin.jvm.internal.h.b(this.f714b, eVar.f714b) && this.c == eVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int iHashCode = (this.f714b.hashCode() + (this.f713a.hashCode() * 31)) * 31;
        boolean z10 = this.c;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartTestFlow(configuration=");
        sb2.append(this.f713a);
        sb2.append(", mutableTestFlowData=");
        sb2.append(this.f714b);
        sb2.append(", fromUserTestSelection=");
        return d1.u(sb2, this.c, ')');
    }
}
