package com.ugreen.rnmodule.ear.ai.isolate;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29477b;
    public final ArrayList c;

    public i(int i3, String name, ArrayList arrayList) {
        kotlin.jvm.internal.h.g(name, "name");
        this.f29476a = name;
        this.f29477b = i3;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.h.b(this.f29476a, iVar.f29476a) && this.f29477b == iVar.f29477b && this.c.equals(iVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.foundation.text.o.c(this.f29477b, this.f29476a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbQ = D0.c.q("LegacySummaryTemplateCategory(name=", this.f29477b, this.f29476a, ", type=", ", templates=");
        sbQ.append(this.c);
        sbQ.append(")");
        return sbQ.toString();
    }
}
