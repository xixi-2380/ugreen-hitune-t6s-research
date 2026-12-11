package com.ugreen.db.room.base.dao.datamanager;

import android.util.Log;
import java.util.Iterator;
import kotlin.Result;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1524w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27994b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f27995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f27996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f27997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f28000i;
    public final String j;
    public final Long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f28001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f28002m;

    public C1524w(long j, String str, int i3, Integer num, Long l3, Long l10, String str2, String str3, String str4, String str5, Long l11, String str6, String str7) throws Exception {
        Object next;
        Object objM708constructorimpl;
        this.f27993a = j;
        this.f27994b = str;
        this.c = i3;
        this.f27995d = num;
        this.f27996e = l3;
        this.f27997f = l10;
        this.f27998g = str2;
        this.f27999h = str3;
        this.f28000i = str4;
        this.j = str5;
        this.k = l11;
        this.f28001l = str6;
        this.f28002m = str7;
        p281x9.u uVar = p281x9.u.f38454b;
        p281x9.r rVar = p281x9.r.f38451b;
        p281x9.v vVar = p281x9.v.f38455b;
        Iterator it = kotlin.collections.t.b0(uVar, rVar, vVar, p281x9.s.f38452b, p281x9.t.f38453b).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((p281x9.w) next).f38456a != i3);
        p281x9.w wVar = (p281x9.w) next;
        if (wVar != null && !wVar.equals(uVar) && !wVar.equals(rVar) && !wVar.equals(vVar)) {
            throw new Exception("unknow recording type");
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(new JSONArray(str3));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            Log.e("RecordingDetail", "textList parse to JSONArray error: " + this.f27999h);
        }
        if (((JSONArray) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl)) == null) {
            new JSONArray();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524w)) {
            return false;
        }
        C1524w c1524w = (C1524w) obj;
        return this.f27993a == c1524w.f27993a && kotlin.jvm.internal.h.b(this.f27994b, c1524w.f27994b) && this.c == c1524w.c && kotlin.jvm.internal.h.b(this.f27995d, c1524w.f27995d) && kotlin.jvm.internal.h.b(this.f27996e, c1524w.f27996e) && kotlin.jvm.internal.h.b(this.f27997f, c1524w.f27997f) && kotlin.jvm.internal.h.b(this.f27998g, c1524w.f27998g) && kotlin.jvm.internal.h.b(this.f27999h, c1524w.f27999h) && kotlin.jvm.internal.h.b(this.f28000i, c1524w.f28000i) && kotlin.jvm.internal.h.b(this.j, c1524w.j) && kotlin.jvm.internal.h.b(this.k, c1524w.k) && kotlin.jvm.internal.h.b(this.f28001l, c1524w.f28001l) && kotlin.jvm.internal.h.b(this.f28002m, c1524w.f28002m);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f27993a) * 31;
        String str = this.f27994b;
        int iC = androidx.compose.foundation.text.o.c(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        Integer num = this.f27995d;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Long l3 = this.f27996e;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l10 = this.f27997f;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.f27998g;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27999h;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28000i;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l11 = this.k;
        int iHashCode9 = (iHashCode8 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str6 = this.f28001l;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f28002m;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecordingDetail(id=");
        sb2.append(this.f27993a);
        sb2.append(", name=");
        sb2.append(this.f27994b);
        sb2.append(", appType=");
        sb2.append(this.c);
        sb2.append(", nameIndex=");
        sb2.append(this.f27995d);
        sb2.append(", startTime=");
        sb2.append(this.f27996e);
        sb2.append(", duration=");
        sb2.append(this.f27997f);
        D0.c.C(sb2, ", text=", this.f27998g, ", originTextList=", this.f27999h);
        D0.c.C(sb2, ", summary=", this.f28000i, ", filePath=", this.j);
        sb2.append(", fileSize=");
        sb2.append(this.k);
        sb2.append(", inputLanguage=");
        sb2.append(this.f28001l);
        return androidx.compose.foundation.text.o.u(sb2, ", outputLanguage=", this.f28002m, ")");
    }
}
