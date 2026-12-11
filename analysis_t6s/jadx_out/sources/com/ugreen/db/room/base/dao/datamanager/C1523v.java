package com.ugreen.db.room.base.dao.datamanager;

import android.os.Bundle;
import com.quick.qt.analytics.pro.az;
import kotlin.Pair;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1523v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27990b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f27992e;

    public C1523v(String id2, String recordId, String language, String str, long j) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(recordId, "recordId");
        kotlin.jvm.internal.h.g(language, "language");
        this.f27989a = id2;
        this.f27990b = recordId;
        this.c = language;
        this.f27991d = str;
        this.f27992e = j;
    }

    public final Bundle a() {
        return com.bumptech.glide.c.d(new Pair("id", this.f27989a), new Pair("recordId", this.f27990b), new Pair(az.f24034N, this.c), new Pair("textList", this.f27991d), new Pair("createTime", Long.valueOf(this.f27992e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1523v)) {
            return false;
        }
        C1523v c1523v = (C1523v) obj;
        return kotlin.jvm.internal.h.b(this.f27989a, c1523v.f27989a) && kotlin.jvm.internal.h.b(this.f27990b, c1523v.f27990b) && kotlin.jvm.internal.h.b(this.c, c1523v.c) && kotlin.jvm.internal.h.b(this.f27991d, c1523v.f27991d) && this.f27992e == c1523v.f27992e;
    }

    public final int hashCode() {
        int iD = androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f27989a.hashCode() * 31, 31, this.f27990b), 31, this.c);
        String str = this.f27991d;
        return Long.hashCode(this.f27992e) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("RNTranslationDetail(id=", this.f27989a, ", recordId=", this.f27990b, ", language=");
        D0.c.C(sbO, this.c, ", textList=", this.f27991d, ", createTime=");
        return D0.c.n(sbO, ")", this.f27992e);
    }
}
