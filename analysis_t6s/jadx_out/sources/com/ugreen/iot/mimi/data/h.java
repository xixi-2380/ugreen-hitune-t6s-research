package com.ugreen.iot.mimi.data;

import androidx.appcompat.widget.d1;
import kotlinx.coroutines.C2128q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28427b;
    public final C2128q c;

    public h(f fVar, long j, C2128q c2128q) {
        this.f28426a = fVar;
        this.f28427b = j;
        this.c = c2128q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f28426a.equals(hVar.f28426a) && this.f28427b == hVar.f28427b && this.c.equals(hVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d1.d(this.f28426a.hashCode() * 31, 31, this.f28427b);
    }

    public final String toString() {
        return "InFlight(key=" + this.f28426a + ", generation=" + this.f28427b + ", deferred=" + this.c + ")";
    }
}
