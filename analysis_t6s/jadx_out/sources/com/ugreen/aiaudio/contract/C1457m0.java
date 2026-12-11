package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1457m0 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27084b;
    public final String c;

    public C1457m0(String filePath, String str, String str2) {
        kotlin.jvm.internal.h.g(filePath, "filePath");
        this.f27083a = filePath;
        this.f27084b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1457m0)) {
            return false;
        }
        C1457m0 c1457m0 = (C1457m0) obj;
        return kotlin.jvm.internal.h.b(this.f27083a, c1457m0.f27083a) && kotlin.jvm.internal.h.b(this.f27084b, c1457m0.f27084b) && kotlin.jvm.internal.h.b(this.c, c1457m0.c);
    }

    public final int hashCode() {
        int iHashCode = this.f27083a.hashCode() * 31;
        String str = this.f27084b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.o("FileTranscriptionRequest(filePath=", this.f27083a, ", sourceLanguage=", this.f27084b, ", targetLanguage="));
    }
}
