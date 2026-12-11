package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29500a;

    public l(boolean z10) {
        this.f29500a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f29500a == ((l) obj).f29500a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29500a);
    }

    public final String toString() {
        return "RecordingStartResult(success=" + this.f29500a + ")";
    }
}
