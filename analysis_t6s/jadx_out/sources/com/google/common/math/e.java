package com.google.common.math;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f22031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f22032b;

    public e(double d10, double d11) {
        this.f22031a = d10;
        this.f22032b = d11;
    }

    public final String toString() {
        return String.format("y = %g * x + %g", Double.valueOf(this.f22031a), Double.valueOf(this.f22032b));
    }
}
