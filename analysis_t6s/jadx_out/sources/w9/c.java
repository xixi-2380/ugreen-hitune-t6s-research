package w9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;
import p281x9.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38222b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f38224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f38226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f38227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f38228i;

    public c(long j, String softwarePackageSerialNo, String name, long j2, l state, int i3, boolean z10, double d10, double d11) {
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(state, "state");
        this.f38221a = j;
        this.f38222b = softwarePackageSerialNo;
        this.c = name;
        this.f38223d = j2;
        this.f38224e = state;
        this.f38225f = i3;
        this.f38226g = z10;
        this.f38227h = d10;
        this.f38228i = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f38221a == cVar.f38221a && h.b(this.f38222b, cVar.f38222b) && h.b(this.c, cVar.c) && this.f38223d == cVar.f38223d && h.b(this.f38224e, cVar.f38224e) && this.f38225f == cVar.f38225f && this.f38226g == cVar.f38226g && Double.compare(this.f38227h, cVar.f38227h) == 0 && Double.compare(this.f38228i, cVar.f38228i) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f38228i) + ((Double.hashCode(this.f38227h) + d1.e(o.c(this.f38225f, (this.f38224e.hashCode() + d1.d(o.d(o.d(Long.hashCode(this.f38221a) * 31, 31, this.f38222b), 31, this.c), 31, this.f38223d)) * 31, 31), 31, this.f38226g)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LanguageSoftwarePackEntity(id=");
        sb2.append(this.f38221a);
        sb2.append(", softwarePackageSerialNo=");
        sb2.append(this.f38222b);
        o.B(sb2, ", name=", this.c, ", totalSize=");
        sb2.append(this.f38223d);
        sb2.append(", state=");
        sb2.append(this.f38224e);
        sb2.append(", progress=");
        sb2.append(this.f38225f);
        sb2.append(", isUpdate=");
        sb2.append(this.f38226g);
        sb2.append(", createTime=");
        sb2.append(this.f38227h);
        sb2.append(", updateTime=");
        sb2.append(this.f38228i);
        sb2.append(")");
        return sb2.toString();
    }
}
