package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y f20717b = new Y(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20718a;

    public Y(boolean z10) {
        this.f20718a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Y.class == obj.getClass() && this.f20718a == ((Y) obj).f20718a;
    }

    public final int hashCode() {
        return !this.f20718a ? 1 : 0;
    }
}
