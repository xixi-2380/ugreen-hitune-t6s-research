package com.ugreen.rnmodule.ear.ai;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29503b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29504d;

    public n(String text, String sessionId, String str, boolean z10) {
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(sessionId, "sessionId");
        this.f29502a = text;
        this.f29503b = z10;
        this.c = sessionId;
        this.f29504d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.h.b(this.f29502a, nVar.f29502a) && this.f29503b == nVar.f29503b && kotlin.jvm.internal.h.b(this.c, nVar.c) && kotlin.jvm.internal.h.b(this.f29504d, nVar.f29504d);
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(d1.e(androidx.compose.foundation.text.o.d(Integer.hashCode(0) * 31, 31, this.f29502a), 31, this.f29503b), 31, this.c);
        String str = this.f29504d;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return androidx.media3.common.d.k(androidx.media3.common.d.p("SummaryUpdate(index=0, text=", this.f29502a, ", isFinish=", this.f29503b, ", sessionId="), this.c, ", title=", this.f29504d, ")");
    }
}
