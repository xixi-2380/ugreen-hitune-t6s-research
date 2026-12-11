package com.ugreen.rnmodule.ear.ai;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29508b;
    public final String c;

    public q(int i3, String text, String str) {
        kotlin.jvm.internal.h.g(text, "text");
        this.f29507a = i3;
        this.f29508b = text;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f29507a == qVar.f29507a && kotlin.jvm.internal.h.b(this.f29508b, qVar.f29508b) && this.c.equals(qVar.c);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(Integer.hashCode(this.f29507a) * 31, 31, this.f29508b), 31, this.c);
    }

    public final String toString() {
        return d1.p(this.c, ", isFinish=false)", androidx.media3.common.d.n("Translation(index=", this.f29507a, ", text=", this.f29508b, ", sessionId="));
    }
}
