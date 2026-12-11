package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1477x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27106b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f27108e;

    public C1477x(String platformLanguageCode, String languageCode, String languageName, String str, Integer num) {
        kotlin.jvm.internal.h.g(platformLanguageCode, "platformLanguageCode");
        kotlin.jvm.internal.h.g(languageCode, "languageCode");
        kotlin.jvm.internal.h.g(languageName, "languageName");
        this.f27105a = platformLanguageCode;
        this.f27106b = languageCode;
        this.c = languageName;
        this.f27107d = str;
        this.f27108e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1477x)) {
            return false;
        }
        C1477x c1477x = (C1477x) obj;
        return kotlin.jvm.internal.h.b(this.f27105a, c1477x.f27105a) && kotlin.jvm.internal.h.b(this.f27106b, c1477x.f27106b) && kotlin.jvm.internal.h.b(this.c, c1477x.c) && kotlin.jvm.internal.h.b(this.f27107d, c1477x.f27107d) && kotlin.jvm.internal.h.b(this.f27108e, c1477x.f27108e);
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f27105a.hashCode() * 31, 31, this.f27106b), 31, this.c);
        String str = this.f27107d;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f27108e;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("AiLanguageCatalogItem(platformLanguageCode=", this.f27105a, ", languageCode=", this.f27106b, ", languageName=");
        D0.c.C(sbO, this.c, ", nativeLanguageName=", this.f27107d, ", sort=");
        sbO.append(this.f27108e);
        sbO.append(")");
        return sbO.toString();
    }
}
