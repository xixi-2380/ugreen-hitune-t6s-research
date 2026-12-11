package com.google.android.exoplayer2;

/* JADX INFO: renamed from: com.google.android.exoplayer2.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1156z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20982a;

    public C1156z(long j) {
        this.f20982a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1156z) && this.f20982a == ((C1156z) obj).f20982a;
    }

    public final int hashCode() {
        long j = this.f20982a;
        return ((((int) 0) * 31) + ((int) (j ^ (j >>> 32)))) * 29791;
    }
}
