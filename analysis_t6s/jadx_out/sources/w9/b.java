package w9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.util.List;
import kotlin.jvm.internal.h;
import p281x9.l;
import p281x9.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38209b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f38210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f38213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f38214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f38215i;
    public final long j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f38216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f38217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f38218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final double f38219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final double f38220p;

    public b(long j, String softwareSerialNo, String resourceUrl, y yVar, String resourceLanguage, String str, long j2, String str2, String str3, long j3, long j9, long j10, l state, List list, double d10, double d11) {
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(resourceUrl, "resourceUrl");
        h.g(resourceLanguage, "resourceLanguage");
        h.g(state, "state");
        this.f38208a = j;
        this.f38209b = softwareSerialNo;
        this.c = resourceUrl;
        this.f38210d = yVar;
        this.f38211e = resourceLanguage;
        this.f38212f = str;
        this.f38213g = j2;
        this.f38214h = str2;
        this.f38215i = str3;
        this.j = j3;
        this.k = j9;
        this.f38216l = j10;
        this.f38217m = state;
        this.f38218n = list;
        this.f38219o = d10;
        this.f38220p = d11;
    }

    public static b a(b bVar, long j) {
        long j2 = bVar.f38208a;
        String softwareSerialNo = bVar.f38209b;
        String resourceUrl = bVar.c;
        y yVar = bVar.f38210d;
        String resourceLanguage = bVar.f38211e;
        String str = bVar.f38212f;
        long j3 = bVar.f38213g;
        String str2 = bVar.f38214h;
        String str3 = bVar.f38215i;
        long j9 = bVar.j;
        long j10 = bVar.f38216l;
        l state = bVar.f38217m;
        List list = bVar.f38218n;
        double d10 = bVar.f38219o;
        double d11 = bVar.f38220p;
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(resourceUrl, "resourceUrl");
        h.g(resourceLanguage, "resourceLanguage");
        h.g(state, "state");
        return new b(j2, softwareSerialNo, resourceUrl, yVar, resourceLanguage, str, j3, str2, str3, j9, j, j10, state, list, d10, d11);
    }

    public final long b() {
        return this.f38213g;
    }

    public final y c() {
        return this.f38210d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f38208a == bVar.f38208a && h.b(this.f38209b, bVar.f38209b) && h.b(this.c, bVar.c) && h.b(this.f38210d, bVar.f38210d) && h.b(this.f38211e, bVar.f38211e) && h.b(this.f38212f, bVar.f38212f) && this.f38213g == bVar.f38213g && h.b(this.f38214h, bVar.f38214h) && h.b(this.f38215i, bVar.f38215i) && this.j == bVar.j && this.k == bVar.k && this.f38216l == bVar.f38216l && h.b(this.f38217m, bVar.f38217m) && h.b(this.f38218n, bVar.f38218n) && Double.compare(this.f38219o, bVar.f38219o) == 0 && Double.compare(this.f38220p, bVar.f38220p) == 0;
    }

    public final int hashCode() {
        int iD = o.d((this.f38210d.hashCode() + o.d(o.d(Long.hashCode(this.f38208a) * 31, 31, this.f38209b), 31, this.c)) * 31, 31, this.f38211e);
        String str = this.f38212f;
        int iD2 = d1.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f38213g);
        String str2 = this.f38214h;
        int iHashCode = (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38215i;
        int iHashCode2 = (this.f38217m.hashCode() + d1.d(d1.d(d1.d((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.j), 31, this.k), 31, this.f38216l)) * 31;
        List list = this.f38218n;
        int iHashCode3 = list != null ? list.hashCode() : 0;
        return Double.hashCode(this.f38220p) + ((Double.hashCode(this.f38219o) + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LanguageSoftwareEntity(id=");
        sb2.append(this.f38208a);
        sb2.append(", softwareSerialNo=");
        sb2.append(this.f38209b);
        sb2.append(", resourceUrl=");
        sb2.append(this.c);
        sb2.append(", resourceType=");
        sb2.append(this.f38210d);
        D0.c.C(sb2, ", resourceLanguage=", this.f38211e, ", resourcePath=", this.f38212f);
        d1.C(sb2, ", resourceSize=", this.f38213g, ", eTag=");
        D0.c.C(sb2, this.f38214h, ", resourceMd5=", this.f38215i, ", versionCode=");
        sb2.append(this.j);
        d1.C(sb2, ", referenceCount=", this.k, ", downloadedSize=");
        sb2.append(this.f38216l);
        sb2.append(", state=");
        sb2.append(this.f38217m);
        sb2.append(", resourceFiles=");
        sb2.append(this.f38218n);
        sb2.append(", createTime=");
        sb2.append(this.f38219o);
        sb2.append(", updateTime=");
        sb2.append(this.f38220p);
        sb2.append(")");
        return sb2.toString();
    }
}
