package com.ugreen.rnmodule.ear.ai;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f29442b;

    public a(String deviceUid, LinkedHashMap linkedHashMap) {
        kotlin.jvm.internal.h.g(deviceUid, "deviceUid");
        this.f29441a = deviceUid;
        this.f29442b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f29441a, aVar.f29441a) && this.f29442b.equals(aVar.f29442b);
    }

    public final int hashCode() {
        return this.f29442b.hashCode() + (this.f29441a.hashCode() * 961);
    }

    public final String toString() {
        return "InitConfig(deviceUid=" + this.f29441a + ", userId=null, extras=" + this.f29442b + ")";
    }
}
