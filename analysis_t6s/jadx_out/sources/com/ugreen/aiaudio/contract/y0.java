package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27112b;
    public final String c;

    public y0(int i3, String text, String str) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f27111a = i3;
        this.f27112b = text;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f27111a == y0Var.f27111a && kotlin.jvm.internal.h.b(this.f27112b, y0Var.f27112b) && this.c.equals(y0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d1.e(androidx.compose.foundation.text.o.d(Integer.hashCode(this.f27111a) * 31, 31, this.f27112b), 31, false);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.n("Translated(index=", this.f27111a, ", text=", this.f27112b, ", isFinal=false, sessionId="));
    }
}
