package com.ugreen.mimi.api;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29304b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29305d;

    public a(String str, String str2, String str3, long j) {
        this.f29303a = str;
        this.f29304b = str2;
        this.c = str3;
        this.f29305d = j;
    }

    public static a a(a aVar, String str) {
        return new a(aVar.f29303a, aVar.f29304b, str, aVar.f29305d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f29303a, aVar.f29303a) && kotlin.jvm.internal.h.b(this.f29304b, aVar.f29304b) && kotlin.jvm.internal.h.b(this.c, aVar.c) && this.f29305d == aVar.f29305d;
    }

    public final int hashCode() {
        int iHashCode = this.f29303a.hashCode() * 31;
        String str = this.f29304b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return Long.hashCode(this.f29305d) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("ConfirmedMimiIdentity(accountFingerprint=", this.f29303a, ", deviceSignature=", this.f29304b, ", anonymousId=");
        sbO.append(this.c);
        sbO.append(", processingGeneration=");
        sbO.append(this.f29305d);
        sbO.append(")");
        return sbO.toString();
    }
}
