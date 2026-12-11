package io.mimi.sdk.testflow.shared.interruption;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32185b;

    public j(int i3, int i10) {
        this.f32184a = i3;
        this.f32185b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f32184a == jVar.f32184a && this.f32185b == jVar.f32185b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32185b) + (Integer.hashCode(this.f32184a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PhoneVolumeChanged(desiredVolume=");
        sb2.append(this.f32184a);
        sb2.append(", currentVolume=");
        return D0.c.m(sb2, this.f32185b, ')');
    }
}
