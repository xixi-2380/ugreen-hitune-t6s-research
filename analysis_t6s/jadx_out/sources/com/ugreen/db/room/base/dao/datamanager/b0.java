package com.ugreen.db.room.base.dao.datamanager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27918b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f27920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f27922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f27923h;

    public b0(long j, String str, String language, String str2, String str3, String str4, Long l3, long j2) {
        kotlin.jvm.internal.h.g(language, "language");
        this.f27917a = j;
        this.f27918b = str;
        this.c = language;
        this.f27919d = str2;
        this.f27920e = str3;
        this.f27921f = str4;
        this.f27922g = l3;
        this.f27923h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f27917a == b0Var.f27917a && kotlin.jvm.internal.h.b(this.f27918b, b0Var.f27918b) && kotlin.jvm.internal.h.b(this.c, b0Var.c) && kotlin.jvm.internal.h.b(this.f27919d, b0Var.f27919d) && kotlin.jvm.internal.h.b(this.f27920e, b0Var.f27920e) && kotlin.jvm.internal.h.b(this.f27921f, b0Var.f27921f) && kotlin.jvm.internal.h.b(this.f27922g, b0Var.f27922g) && this.f27923h == b0Var.f27923h;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f27917a) * 31;
        String str = this.f27918b;
        int iD = androidx.compose.foundation.text.o.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.f27919d;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27920e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f27921f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.f27922g;
        return Long.hashCode(this.f27923h) + ((iHashCode4 + (l3 != null ? l3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TranslationDetail(id=");
        sb2.append(this.f27917a);
        sb2.append(", name=");
        sb2.append(this.f27918b);
        D0.c.C(sb2, ", language=", this.c, ", text=", this.f27919d);
        D0.c.C(sb2, ", textList=", this.f27920e, ", filePath=", this.f27921f);
        sb2.append(", fileSize=");
        sb2.append(this.f27922g);
        sb2.append(", transcriptionId=");
        return D0.c.n(sb2, ")", this.f27923h);
    }
}
