package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26990b;

    public I(String aiType, String str) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        this.f26989a = aiType;
        this.f26990b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i3 = (I) obj;
        return kotlin.jvm.internal.h.b(this.f26989a, i3.f26989a) && kotlin.jvm.internal.h.b(this.f26990b, i3.f26990b);
    }

    public final int hashCode() {
        int iHashCode = this.f26989a.hashCode() * 31;
        String str = this.f26990b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.media3.common.d.i("AiSummaryTemplateCatalogRequest(aiType=", N.b(this.f26989a), ", productSerialNo=", this.f26990b, ")");
    }
}
