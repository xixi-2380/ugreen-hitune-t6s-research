package com.ugreen.iot.dbmigr;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28385a;

    public b(f fVar) {
        this.f28385a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f28385a, ((b) obj).f28385a);
    }

    public final int hashCode() {
        return this.f28385a.hashCode();
    }

    public final String toString() {
        return "Completed(stats=" + this.f28385a + ")";
    }
}
