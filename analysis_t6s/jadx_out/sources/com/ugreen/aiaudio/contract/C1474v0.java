package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1474v0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27102b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27103d;

    public C1474v0(int i3, String text, String str, boolean z10) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f27101a = i3;
        this.f27102b = text;
        this.c = z10;
        this.f27103d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1474v0)) {
            return false;
        }
        C1474v0 c1474v0 = (C1474v0) obj;
        return this.f27101a == c1474v0.f27101a && kotlin.jvm.internal.h.b(this.f27102b, c1474v0.f27102b) && this.c == c1474v0.c && kotlin.jvm.internal.h.b(this.f27103d, c1474v0.f27103d);
    }

    public final int hashCode() {
        return this.f27103d.hashCode() + d1.e(androidx.compose.foundation.text.o.d(Integer.hashCode(this.f27101a) * 31, 31, this.f27102b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbN = androidx.media3.common.d.n("Recognized(index=", this.f27101a, ", text=", this.f27102b, ", isFinal=");
        sbN.append(this.c);
        sbN.append(", sessionId=");
        sbN.append(this.f27103d);
        sbN.append(")");
        return sbN.toString();
    }
}
