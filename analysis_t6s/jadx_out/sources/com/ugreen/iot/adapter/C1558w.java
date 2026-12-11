package com.ugreen.iot.adapter;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1558w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28326b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f28327d;

    public C1558w(String title, boolean z10, boolean z11, p051dc.a onClick) {
        kotlin.jvm.internal.h.g(title, "title");
        kotlin.jvm.internal.h.g(onClick, "onClick");
        this.f28325a = title;
        this.f28326b = z10;
        this.c = z11;
        this.f28327d = onClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1558w)) {
            return false;
        }
        C1558w c1558w = (C1558w) obj;
        return kotlin.jvm.internal.h.b(this.f28325a, c1558w.f28325a) && this.f28326b == c1558w.f28326b && this.c == c1558w.c && kotlin.jvm.internal.h.b(this.f28327d, c1558w.f28327d);
    }

    public final int hashCode() {
        return this.f28327d.hashCode() + d1.e(d1.e(this.f28325a.hashCode() * 31, 31, this.f28326b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = androidx.media3.common.d.p("InformationProtectionItem(title=", this.f28325a, ", isTop=", this.f28326b, ", isBottom=");
        sbP.append(this.c);
        sbP.append(", onClick=");
        sbP.append(this.f28327d);
        sbP.append(")");
        return sbP.toString();
    }
}
