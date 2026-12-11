package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27030b;
    public final long c;

    public V(String str, long j, long j2, int i3) {
        this.f27029a = str;
        this.f27030b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v3 = (V) obj;
        return kotlin.jvm.internal.h.b(this.f27029a, v3.f27029a) && this.f27030b == v3.f27030b && this.c == v3.c;
    }

    public final int hashCode() {
        return d1.d(d1.d(this.f27029a.hashCode() * 31, 31, this.f27030b), 31, this.c);
    }

    public final String toString() {
        return "AudioFileInfo(path=" + this.f27029a + ", sizeBytes=" + this.f27030b + ", durationMs=" + this.c + ", providerFileId=null)";
    }
}
