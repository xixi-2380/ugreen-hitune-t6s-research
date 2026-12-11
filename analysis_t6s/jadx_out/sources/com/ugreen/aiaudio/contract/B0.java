package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AiAudioSource f26966b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26968e;

    public B0(int i3, AiAudioSource source, String str, String str2, String str3) {
        kotlin.jvm.internal.h.g(source, "source");
        this.f26965a = i3;
        this.f26966b = source;
        this.c = str;
        this.f26967d = str2;
        this.f26968e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B0)) {
            return false;
        }
        B0 b10 = (B0) obj;
        return this.f26965a == b10.f26965a && this.f26966b == b10.f26966b && kotlin.jvm.internal.h.b(this.c, b10.c) && kotlin.jvm.internal.h.b(this.f26967d, b10.f26967d) && kotlin.jvm.internal.h.b(this.f26968e, b10.f26968e);
    }

    public final int hashCode() {
        int iHashCode = (this.f26966b.hashCode() + (Integer.hashCode(this.f26965a) * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26967d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26968e;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecordingRequest(recordingType=");
        sb2.append(this.f26965a);
        sb2.append(", source=");
        sb2.append(this.f26966b);
        sb2.append(", deviceId=");
        D0.c.C(sb2, this.c, ", sourceLanguage=", this.f26967d, ", targetLanguage=");
        return d1.p(this.f26968e, ")", sb2);
    }
}
