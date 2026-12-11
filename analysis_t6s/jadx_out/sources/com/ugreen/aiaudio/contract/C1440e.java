package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1440e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f27052b;
    public final C1442f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27053d;

    public C1440e(String aiType, P user, C1442f device, String str) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        kotlin.jvm.internal.h.g(user, "user");
        kotlin.jvm.internal.h.g(device, "device");
        this.f27051a = aiType;
        this.f27052b = user;
        this.c = device;
        this.f27053d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1440e)) {
            return false;
        }
        C1440e c1440e = (C1440e) obj;
        return kotlin.jvm.internal.h.b(this.f27051a, c1440e.f27051a) && kotlin.jvm.internal.h.b(this.f27052b, c1440e.f27052b) && kotlin.jvm.internal.h.b(this.c, c1440e.c) && kotlin.jvm.internal.h.b(this.f27053d, c1440e.f27053d);
    }

    public final int hashCode() {
        return this.f27053d.hashCode() + ((this.c.hashCode() + ((this.f27052b.hashCode() + (this.f27051a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AiDeviceAuthRequest(aiType=" + N.b(this.f27051a) + ", user=" + this.f27052b + ", device=" + this.c + ", operationId=" + this.f27053d + ")";
    }

    public /* synthetic */ C1440e(String str, P p3, C1442f c1442f) {
        this(str, p3, c1442f, "");
    }
}
