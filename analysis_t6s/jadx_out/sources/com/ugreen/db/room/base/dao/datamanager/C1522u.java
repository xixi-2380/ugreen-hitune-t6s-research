package com.ugreen.db.room.base.dao.datamanager;

import java.util.List;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1522u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f27986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27987b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27988d;

    public C1522u(List list, int i3, int i10, int i11) {
        kotlin.jvm.internal.h.g(list, "list");
        this.f27986a = list;
        this.f27987b = i3;
        this.c = i10;
        this.f27988d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522u)) {
            return false;
        }
        C1522u c1522u = (C1522u) obj;
        return kotlin.jvm.internal.h.b(this.f27986a, c1522u.f27986a) && this.f27987b == c1522u.f27987b && this.c == c1522u.c && this.f27988d == c1522u.f27988d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27988d) + androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f27987b, this.f27986a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RNAudioRecordPageResult(list=");
        sb2.append(this.f27986a);
        sb2.append(", total=");
        sb2.append(this.f27987b);
        sb2.append(", page=");
        return androidx.compose.foundation.text.o.q(sb2, this.c, ", totalPage=", this.f27988d, ")");
    }
}
