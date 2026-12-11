package com.ugreen.rnmodule.ear.ai.isolate;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29479b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f29482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f29484h;

    public j(String id2, String title, String content, int i3, int i10, List keywords, int i11, String templateCode) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(title, "title");
        kotlin.jvm.internal.h.g(content, "content");
        kotlin.jvm.internal.h.g(keywords, "keywords");
        kotlin.jvm.internal.h.g(templateCode, "templateCode");
        this.f29478a = id2;
        this.f29479b = title;
        this.c = content;
        this.f29480d = i3;
        this.f29481e = i10;
        this.f29482f = keywords;
        this.f29483g = i11;
        this.f29484h = templateCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.h.b(this.f29478a, jVar.f29478a) && kotlin.jvm.internal.h.b(this.f29479b, jVar.f29479b) && kotlin.jvm.internal.h.b(this.c, jVar.c) && this.f29480d == jVar.f29480d && this.f29481e == jVar.f29481e && kotlin.jvm.internal.h.b(this.f29482f, jVar.f29482f) && this.f29483g == jVar.f29483g && kotlin.jvm.internal.h.b(this.f29484h, jVar.f29484h);
    }

    public final int hashCode() {
        return this.f29484h.hashCode() + androidx.compose.foundation.text.o.c(this.f29483g, androidx.compose.foundation.text.o.e(this.f29482f, androidx.compose.foundation.text.o.c(this.f29481e, androidx.compose.foundation.text.o.c(this.f29480d, androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f29478a.hashCode() * 31, 31, this.f29479b), 31, this.c), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("LegacySummaryTemplateItem(id=", this.f29478a, ", title=", this.f29479b, ", content=");
        D0.c.v(this.f29480d, this.c, ", type=", ", sort=", sbO);
        sbO.append(this.f29481e);
        sbO.append(", keywords=");
        sbO.append(this.f29482f);
        sbO.append(", categoryId=");
        sbO.append(this.f29483g);
        sbO.append(", templateCode=");
        sbO.append(this.f29484h);
        sbO.append(")");
        return sbO.toString();
    }
}
