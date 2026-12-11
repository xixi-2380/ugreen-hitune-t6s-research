package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1434b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27045b;
    public final String c;

    public C1434b(String aiType, String str, String str2) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        this.f27044a = aiType;
        this.f27045b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1434b)) {
            return false;
        }
        C1434b c1434b = (C1434b) obj;
        return kotlin.jvm.internal.h.b(this.f27044a, c1434b.f27044a) && kotlin.jvm.internal.h.b(this.f27045b, c1434b.f27045b) && kotlin.jvm.internal.h.b(this.c, c1434b.c);
    }

    public final int hashCode() {
        int iHashCode = this.f27044a.hashCode() * 31;
        String str = this.f27045b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.o("AiConfigSnapshot(aiType=", N.b(this.f27044a), ", sourceLanguage=", this.f27045b, ", targetLanguage="));
    }
}
