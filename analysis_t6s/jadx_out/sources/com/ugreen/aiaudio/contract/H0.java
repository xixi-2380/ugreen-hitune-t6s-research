package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26987b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26988d;

    public H0(int i3, String text, String str, boolean z10) {
        str = (i3 & 16) != 0 ? null : str;
        kotlin.jvm.internal.h.g(text, "text");
        this.f26986a = text;
        this.f26987b = z10;
        this.c = "";
        this.f26988d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h10 = (H0) obj;
        return kotlin.jvm.internal.h.b(this.f26986a, h10.f26986a) && this.f26987b == h10.f26987b && kotlin.jvm.internal.h.b(this.c, h10.c) && kotlin.jvm.internal.h.b(this.f26988d, h10.f26988d);
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(d1.e(androidx.compose.foundation.text.o.d(Integer.hashCode(0) * 31, 31, this.f26986a), 31, this.f26987b), 31, this.c);
        String str = this.f26988d;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return androidx.media3.common.d.k(androidx.media3.common.d.p("Update(index=0, text=", this.f26986a, ", isFinal=", this.f26987b, ", sessionId="), this.c, ", title=", this.f26988d, ")");
    }
}
