package com.ugreen.db.room.base.dao.datamanager;

import android.os.Bundle;
import androidx.appcompat.widget.d1;
import kotlin.Pair;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1521t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f27972b;
    public final Integer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f27975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f27976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f27977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f27978i;
    public final Long j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f27979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f27980m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f27981n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f27982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f27983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f27984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f27985r;

    public C1521t(String str, Long l3, Integer num, String str2, int i3, Integer num2, long j, long j2, String str3, Long l10, long j3, String str4, String str5, String str6, String str7, long j9) {
        this.f27971a = str;
        this.f27972b = l3;
        this.c = num;
        this.f27973d = str2;
        this.f27974e = i3;
        this.f27975f = num2;
        this.f27976g = j;
        this.f27977h = j2;
        this.f27978i = str3;
        this.j = l10;
        this.k = j3;
        this.f27979l = str4;
        this.f27980m = str5;
        this.f27981n = str6;
        this.f27982o = str7;
        this.f27983p = j9;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x001e  */
    public final void a(p264v9.a aVar) {
        String str;
        String str2 = null;
        this.f27985r = aVar != null ? aVar.f37958g : null;
        if (aVar != null && (str = aVar.f37957f) != null) {
            if (kotlin.text.q.N0(str)) {
                str = null;
            }
            if (str != null) {
                str2 = str;
            } else if (aVar != null) {
                str2 = aVar.f37956e;
            }
        } else if (aVar != null) {
            str2 = aVar.f37956e;
        }
        this.f27984q = str2;
    }

    public final Bundle b() {
        Pair pair = new Pair("recordId", this.f27971a);
        Pair pair2 = new Pair("name", this.f27973d);
        Pair pair3 = new Pair("type", Integer.valueOf(this.f27974e));
        Integer num = this.f27975f;
        Bundle bundleD = com.bumptech.glide.c.d(pair, pair2, pair3, new Pair("nameIndex", Integer.valueOf(num != null ? num.intValue() : 0)), new Pair("clientAudioRecordCreateTime", Long.valueOf(this.f27976g)), new Pair("fileDuration", Long.valueOf(this.f27977h)), new Pair("filePath", this.f27978i), new Pair("fileSize", this.j), new Pair("productSerialNo", this.f27984q), new Pair("deviceUniqueCode", this.f27985r), new Pair("transcribeResultList", this.f27979l), new Pair("summary", this.f27980m), new Pair("inputLanguage", this.f27981n), new Pair("outputLanguage", this.f27982o), new Pair("createTime", Long.valueOf(this.f27983p)), new Pair("aiType", this.c));
        Long l3 = this.f27972b;
        if (l3 != null) {
            bundleD.putDouble("providerFileId", l3.longValue());
        }
        return bundleD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1521t)) {
            return false;
        }
        C1521t c1521t = (C1521t) obj;
        return kotlin.jvm.internal.h.b(this.f27971a, c1521t.f27971a) && kotlin.jvm.internal.h.b(this.f27972b, c1521t.f27972b) && kotlin.jvm.internal.h.b(this.c, c1521t.c) && kotlin.jvm.internal.h.b(this.f27973d, c1521t.f27973d) && this.f27974e == c1521t.f27974e && kotlin.jvm.internal.h.b(this.f27975f, c1521t.f27975f) && this.f27976g == c1521t.f27976g && this.f27977h == c1521t.f27977h && kotlin.jvm.internal.h.b(this.f27978i, c1521t.f27978i) && kotlin.jvm.internal.h.b(this.j, c1521t.j) && this.k == c1521t.k && kotlin.jvm.internal.h.b(this.f27979l, c1521t.f27979l) && kotlin.jvm.internal.h.b(this.f27980m, c1521t.f27980m) && kotlin.jvm.internal.h.b(this.f27981n, c1521t.f27981n) && kotlin.jvm.internal.h.b(this.f27982o, c1521t.f27982o) && this.f27983p == c1521t.f27983p;
    }

    public final int hashCode() {
        String str = this.f27971a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l3 = this.f27972b;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f27973d;
        int iC = androidx.compose.foundation.text.o.c(this.f27974e, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        Integer num2 = this.f27975f;
        int iD = d1.d(d1.d((iC + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.f27976g), 31, this.f27977h);
        String str3 = this.f27978i;
        int iHashCode4 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.j;
        int iD2 = d1.d((iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31, 31, this.k);
        String str4 = this.f27979l;
        int iHashCode5 = (iD2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f27980m;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f27981n;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f27982o;
        return Long.hashCode(this.f27983p) + ((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RNAudioRecord(recordId=");
        sb2.append(this.f27971a);
        sb2.append(", providerFileId=");
        sb2.append(this.f27972b);
        sb2.append(", aiType=");
        sb2.append(this.c);
        sb2.append(", name=");
        sb2.append(this.f27973d);
        sb2.append(", type=");
        sb2.append(this.f27974e);
        sb2.append(", nameIndex=");
        sb2.append(this.f27975f);
        sb2.append(", clientAudioRecordCreateTime=");
        sb2.append(this.f27976g);
        d1.C(sb2, ", fileDuration=", this.f27977h, ", filePath=");
        sb2.append(this.f27978i);
        sb2.append(", fileSize=");
        sb2.append(this.j);
        sb2.append(", deviceId=");
        sb2.append(this.k);
        sb2.append(", textList=");
        sb2.append(this.f27979l);
        D0.c.C(sb2, ", summary=", this.f27980m, ", inputLanguage=", this.f27981n);
        androidx.compose.foundation.text.o.B(sb2, ", outputLanguage=", this.f27982o, ", createTime=");
        return D0.c.n(sb2, ")", this.f27983p);
    }
}
