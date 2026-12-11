package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26970b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AiRecordingFocusPolicy f26971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.f f26972e;

    public C(String str, String aiType, int i3, AiRecordingFocusPolicy policy, com.ugreen.aiaudio.core.f fVar) {
        kotlin.jvm.internal.h.g(aiType, "aiType");
        kotlin.jvm.internal.h.g(policy, "policy");
        this.f26969a = str;
        this.f26970b = aiType;
        this.c = i3;
        this.f26971d = policy;
        this.f26972e = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c = (C) obj;
        return this.f26969a.equals(c.f26969a) && kotlin.jvm.internal.h.b(this.f26970b, c.f26970b) && this.c == c.c && this.f26971d == c.f26971d && this.f26972e.equals(c.f26972e);
    }

    public final int hashCode() {
        return this.f26972e.hashCode() + ((this.f26971d.hashCode() + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.d(this.f26969a.hashCode() * 31, 31, this.f26970b), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("AiRecordingFocusRequest(operationId=", B.a(this.f26969a), ", aiType=", N.b(this.f26970b), ", recordingType=");
        sbO.append(this.c);
        sbO.append(", policy=");
        sbO.append(this.f26971d);
        sbO.append(", onFocusChange=");
        sbO.append(this.f26972e);
        sbO.append(")");
        return sbO.toString();
    }
}
