package p022b9;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13910b;

    public c(String str, int i3) {
        this.f13909a = str;
        this.f13910b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return h.b(this.f13909a, cVar.f13909a) && this.f13910b == cVar.f13910b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13910b) + (this.f13909a.hashCode() * 31);
    }

    public final String toString() {
        return "DeviceSort(deviceId=" + this.f13909a + ", sortId=" + this.f13910b + ")";
    }
}
