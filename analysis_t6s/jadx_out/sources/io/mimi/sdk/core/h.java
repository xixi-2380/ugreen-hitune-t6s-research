package io.mimi.sdk.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31342a;

    public h(long j) {
        this.f31342a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        long j = ((h) obj).f31342a;
        int i3 = kotlin.time.a.c;
        return this.f31342a == j;
    }

    public final int hashCode() {
        int i3 = kotlin.time.a.c;
        return Long.hashCode(this.f31342a);
    }

    public final String toString() {
        return "Debounce(interval=" + ((Object) kotlin.time.a.h(this.f31342a)) + ')';
    }
}
