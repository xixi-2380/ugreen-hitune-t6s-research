package com.ugreen.mimi.api;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29307b;
    public final String c;

    public b(String environment, String appUserId, String str) {
        kotlin.jvm.internal.h.g(environment, "environment");
        kotlin.jvm.internal.h.g(appUserId, "appUserId");
        this.f29306a = environment;
        this.f29307b = appUserId;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.h.b(this.f29306a, bVar.f29306a) && kotlin.jvm.internal.h.b(this.f29307b, bVar.f29307b) && kotlin.jvm.internal.h.b(this.c, bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f29306a.hashCode() * 31, 31, this.f29307b);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.o("MimiAccountContext(environment=", this.f29306a, ", appUserId=", this.f29307b, ", fingerprint="));
    }
}
