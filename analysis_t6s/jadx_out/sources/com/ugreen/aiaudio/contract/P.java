package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27018b;

    public P(String userId, String str) {
        kotlin.jvm.internal.h.g(userId, "userId");
        this.f27017a = userId;
        this.f27018b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return kotlin.jvm.internal.h.b(this.f27017a, p3.f27017a) && kotlin.jvm.internal.h.b(this.f27018b, p3.f27018b);
    }

    public final int hashCode() {
        int iHashCode = this.f27017a.hashCode() * 31;
        String str = this.f27018b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.media3.common.d.i("AiUserContext(userId=", this.f27017a, ", region=", this.f27018b, ")");
    }
}
