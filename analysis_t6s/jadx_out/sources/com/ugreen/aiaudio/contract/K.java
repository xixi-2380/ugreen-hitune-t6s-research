package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27000b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f27004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f27005h;

    public K(String id2, String templateCode, String templateName, int i3, String str, int i10, List keywords, Integer num) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(templateCode, "templateCode");
        kotlin.jvm.internal.h.g(templateName, "templateName");
        kotlin.jvm.internal.h.g(keywords, "keywords");
        this.f26999a = id2;
        this.f27000b = templateCode;
        this.c = templateName;
        this.f27001d = i3;
        this.f27002e = str;
        this.f27003f = i10;
        this.f27004g = keywords;
        this.f27005h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return kotlin.jvm.internal.h.b(this.f26999a, k.f26999a) && kotlin.jvm.internal.h.b(this.f27000b, k.f27000b) && kotlin.jvm.internal.h.b(this.c, k.c) && this.f27001d == k.f27001d && this.f27002e.equals(k.f27002e) && this.f27003f == k.f27003f && kotlin.jvm.internal.h.b(this.f27004g, k.f27004g) && this.f27005h.equals(k.f27005h);
    }

    public final int hashCode() {
        return this.f27005h.hashCode() + androidx.compose.foundation.text.o.e(this.f27004g, androidx.compose.foundation.text.o.c(this.f27003f, androidx.compose.foundation.text.o.d(d1.e(d1.e(androidx.compose.foundation.text.o.c(this.f27001d, androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f26999a.hashCode() * 31, 31, this.f27000b), 29791, this.c), 31), 31, false), 961, false), 31, this.f27002e), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("AiSummaryTemplateItem(id=", this.f26999a, ", templateCode=", this.f27000b, ", templateName=");
        D0.c.v(this.f27001d, this.c, ", templateDescription=, icon=, sort=", ", customize=false, needColorAdapt=false, objectKey=, content=", sbO);
        D0.c.v(this.f27003f, this.f27002e, ", type=", ", keywords=", sbO);
        sbO.append(this.f27004g);
        sbO.append(", categoryId=");
        sbO.append(this.f27005h);
        sbO.append(")");
        return sbO.toString();
    }
}
