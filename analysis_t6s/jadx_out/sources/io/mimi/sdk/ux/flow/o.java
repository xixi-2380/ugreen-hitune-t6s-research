package io.mimi.sdk.ux.flow;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32588b;
    public final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32589d;

    public o() {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f32587a = arrayList;
        this.f32588b = 0;
        this.c = linkedHashMap;
        this.f32589d = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.h.b(this.f32587a, oVar.f32587a) && this.f32588b == oVar.f32588b && kotlin.jvm.internal.h.b(this.c, oVar.c) && this.f32589d == oVar.f32589d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + androidx.compose.foundation.text.o.c(this.f32588b, this.f32587a.hashCode() * 31, 31)) * 31;
        boolean z10 = this.f32589d;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("State(flows=");
        sb2.append(this.f32587a);
        sb2.append(", currentFlowIndex=");
        sb2.append(this.f32588b);
        sb2.append(", flowToStepsTaken=");
        sb2.append(this.c);
        sb2.append(", goingForward=");
        return d1.u(sb2, this.f32589d, ')');
    }
}
