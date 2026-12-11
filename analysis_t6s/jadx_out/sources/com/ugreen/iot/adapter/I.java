package com.ugreen.iot.adapter;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28246b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p051dc.a f28251h;

    public I(String title, String rightText, String str, int i3, boolean z10, boolean z11, boolean z12, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(title, "title");
        kotlin.jvm.internal.h.g(rightText, "rightText");
        this.f28245a = title;
        this.f28246b = rightText;
        this.c = str;
        this.f28247d = i3;
        this.f28248e = z10;
        this.f28249f = z11;
        this.f28250g = z12;
        this.f28251h = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i3 = (I) obj;
        return kotlin.jvm.internal.h.b(this.f28245a, i3.f28245a) && kotlin.jvm.internal.h.b(this.f28246b, i3.f28246b) && kotlin.jvm.internal.h.b(this.c, i3.c) && this.f28247d == i3.f28247d && this.f28248e == i3.f28248e && this.f28249f == i3.f28249f && this.f28250g == i3.f28250g && kotlin.jvm.internal.h.b(this.f28251h, i3.f28251h);
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(this.f28245a.hashCode() * 31, 31, this.f28246b);
        String str = this.c;
        int iE = d1.e(d1.e(d1.e(androidx.compose.foundation.text.o.c(this.f28247d, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f28248e), 31, this.f28249f), 31, this.f28250g);
        p051dc.a aVar = this.f28251h;
        return iE + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("PersonalCenterItem(title=", this.f28245a, ", rightText=", this.f28246b, ", avatarUrl=");
        D0.c.v(this.f28247d, this.c, ", avatarPlaceholder=", ", arrowShow=", sbO);
        sbO.append(this.f28248e);
        sbO.append(", isTop=");
        sbO.append(this.f28249f);
        sbO.append(", isBottom=");
        sbO.append(this.f28250g);
        sbO.append(", onClick=");
        sbO.append(this.f28251h);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ I(String str, String str2, String str3, int i3, p051dc.a aVar, int i10) {
        this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? 0 : i3, (i10 & 16) != 0, false, false, (i10 & 128) != 0 ? null : aVar);
    }
}
