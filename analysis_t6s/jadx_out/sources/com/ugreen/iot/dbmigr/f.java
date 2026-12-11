package com.ugreen.iot.dbmigr;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28389b;
    public final int c;

    public f(int i3, int i10, int i11) {
        this.f28388a = i3;
        this.f28389b = i10;
        this.c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f28388a == fVar.f28388a && this.f28389b == fVar.f28389b && this.c == fVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + o.c(this.f28389b, Integer.hashCode(this.f28388a) * 31, 31);
    }

    public final String toString() {
        return o.p(androidx.media3.common.d.l(this.f28388a, this.f28389b, "Stats(candidates=", ", updated=", ", unresolved="), this.c, ")");
    }
}
