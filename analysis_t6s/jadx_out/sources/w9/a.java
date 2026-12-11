package w9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38205b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f38206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f38207e;

    public a(long j, long j2, long j3, double d10, double d11) {
        this.f38204a = j;
        this.f38205b = j2;
        this.c = j3;
        this.f38206d = d10;
        this.f38207e = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f38204a == aVar.f38204a && this.f38205b == aVar.f38205b && this.c == aVar.c && Double.compare(this.f38206d, aVar.f38206d) == 0 && Double.compare(this.f38207e, aVar.f38207e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f38207e) + ((Double.hashCode(this.f38206d) + d1.d(d1.d(Long.hashCode(this.f38204a) * 31, 31, this.f38205b), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sbV = o.v(this.f38204a, "LanguageResourceRefEntity(id=", ", languagePackId=");
        sbV.append(this.f38205b);
        d1.C(sbV, ", languageSoftwareId=", this.c, ", createTime=");
        sbV.append(this.f38206d);
        sbV.append(", updateTime=");
        sbV.append(this.f38207e);
        sbV.append(")");
        return sbV.toString();
    }
}
