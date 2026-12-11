package com.ugreen.iot.mimi.data;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28421b;

    public e(String environment, String appUserId) {
        kotlin.jvm.internal.h.g(environment, "environment");
        kotlin.jvm.internal.h.g(appUserId, "appUserId");
        this.f28420a = environment;
        this.f28421b = appUserId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f28420a, eVar.f28420a) && kotlin.jvm.internal.h.b(this.f28421b, eVar.f28421b);
    }

    public final int hashCode() {
        return this.f28421b.hashCode() + (this.f28420a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.media3.common.d.i("AccountKey(environment=", this.f28420a, ", appUserId=", this.f28421b, ")");
    }
}
