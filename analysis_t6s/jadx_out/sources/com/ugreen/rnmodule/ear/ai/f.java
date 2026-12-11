package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f29448a;

    public f(double d10) {
        this.f29448a = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Double.compare(this.f29448a, ((f) obj).f29448a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f29448a);
    }

    public final String toString() {
        return "AiVolumeDataChange(volume=" + this.f29448a + ")";
    }
}
