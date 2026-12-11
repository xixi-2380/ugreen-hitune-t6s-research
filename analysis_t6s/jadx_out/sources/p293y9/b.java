package p293y9;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39371b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39377i;
    public final int j;
    public final List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f39378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f39379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f39380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f39381o;

    public b(long j, String serialNo, String name, String remark, int i3, int i10, int i11, String audioFile, int i12, int i13, List languagesJson, List imagesJson, String str, long j2, long j3) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(remark, "remark");
        h.g(audioFile, "audioFile");
        h.g(languagesJson, "languagesJson");
        h.g(imagesJson, "imagesJson");
        this.f39370a = j;
        this.f39371b = serialNo;
        this.c = name;
        this.f39372d = remark;
        this.f39373e = i3;
        this.f39374f = i10;
        this.f39375g = i11;
        this.f39376h = audioFile;
        this.f39377i = i12;
        this.j = i13;
        this.k = languagesJson;
        this.f39378l = imagesJson;
        this.f39379m = str;
        this.f39380n = j2;
        this.f39381o = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f39370a == bVar.f39370a && h.b(this.f39371b, bVar.f39371b) && h.b(this.c, bVar.c) && h.b(this.f39372d, bVar.f39372d) && this.f39373e == bVar.f39373e && this.f39374f == bVar.f39374f && this.f39375g == bVar.f39375g && h.b(this.f39376h, bVar.f39376h) && this.f39377i == bVar.f39377i && this.j == bVar.j && h.b(this.k, bVar.k) && h.b(this.f39378l, bVar.f39378l) && h.b(this.f39379m, bVar.f39379m) && this.f39380n == bVar.f39380n && this.f39381o == bVar.f39381o;
    }

    public final int hashCode() {
        int iE = o.e(this.f39378l, o.e(this.k, o.c(this.j, o.c(this.f39377i, o.d(o.c(this.f39375g, o.c(this.f39374f, o.c(this.f39373e, o.d(o.d(o.d(Long.hashCode(this.f39370a) * 31, 31, this.f39371b), 31, this.c), 31, this.f39372d), 31), 31), 31), 31, this.f39376h), 31), 31), 31), 31);
        String str = this.f39379m;
        return Long.hashCode(this.f39381o) + d1.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.f39380n);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhiteNoiseEntity(id=");
        sb2.append(this.f39370a);
        sb2.append(", serialNo=");
        sb2.append(this.f39371b);
        c.C(sb2, ", name=", this.c, ", remark=", this.f39372d);
        sb2.append(", status=");
        sb2.append(this.f39373e);
        sb2.append(", sort=");
        sb2.append(this.f39374f);
        sb2.append(", type=");
        sb2.append(this.f39375g);
        sb2.append(", audioFile=");
        sb2.append(this.f39376h);
        sb2.append(", isRecommend=");
        sb2.append(this.f39377i);
        sb2.append(", recommendSort=");
        sb2.append(this.j);
        sb2.append(", languagesJson=");
        sb2.append(this.k);
        sb2.append(", imagesJson=");
        sb2.append(this.f39378l);
        o.B(sb2, ", audioPath=", this.f39379m, ", createTime=");
        sb2.append(this.f39380n);
        sb2.append(", updateTime=");
        sb2.append(this.f39381o);
        sb2.append(")");
        return sb2.toString();
    }
}
