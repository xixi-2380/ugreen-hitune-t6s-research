package com.ugreen.iot.adapter;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1540d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28280b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f28282e;

    public /* synthetic */ C1540d(int i3, p051dc.a aVar, String str, String str2) {
        this(str, str2, false, false, (i3 & 16) != 0 ? null : aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1540d)) {
            return false;
        }
        C1540d c1540d = (C1540d) obj;
        return kotlin.jvm.internal.h.b(this.f28279a, c1540d.f28279a) && kotlin.jvm.internal.h.b(this.f28280b, c1540d.f28280b) && this.c == c1540d.c && this.f28281d == c1540d.f28281d && kotlin.jvm.internal.h.b(this.f28282e, c1540d.f28282e);
    }

    public final int hashCode() {
        int iE = d1.e(d1.e(androidx.compose.foundation.text.o.d(this.f28279a.hashCode() * 31, 31, this.f28280b), 31, this.c), 31, this.f28281d);
        p051dc.a aVar = this.f28282e;
        return iE + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("AboutItem(title=", this.f28279a, ", rightText=", this.f28280b, ", redDotShow=");
        sbO.append(this.c);
        sbO.append(", arrowShow=");
        sbO.append(this.f28281d);
        sbO.append(", onClick=");
        sbO.append(this.f28282e);
        sbO.append(")");
        return sbO.toString();
    }

    public C1540d(String str, String rightText, boolean z10, boolean z11, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(rightText, "rightText");
        this.f28279a = str;
        this.f28280b = rightText;
        this.c = z10;
        this.f28281d = z11;
        this.f28282e = aVar;
    }
}
