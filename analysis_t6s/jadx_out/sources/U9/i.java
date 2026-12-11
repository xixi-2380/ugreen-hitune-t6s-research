package U9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5260b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f5261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5266i;

    public i(boolean z10, String str, String str2, Integer num, String str3, boolean z11, boolean z12, boolean z13, String reason) {
        kotlin.jvm.internal.h.g(reason, "reason");
        this.f5259a = z10;
        this.f5260b = str;
        this.c = str2;
        this.f5261d = num;
        this.f5262e = str3;
        this.f5263f = z11;
        this.f5264g = z12;
        this.f5265h = z13;
        this.f5266i = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f5259a == iVar.f5259a && this.f5260b.equals(iVar.f5260b) && this.c.equals(iVar.c) && this.f5261d.equals(iVar.f5261d) && kotlin.jvm.internal.h.b(this.f5262e, iVar.f5262e) && this.f5263f == iVar.f5263f && this.f5264g == iVar.f5264g && this.f5265h == iVar.f5265h && kotlin.jvm.internal.h.b(this.f5266i, iVar.f5266i);
    }

    public final int hashCode() {
        int iHashCode = (this.f5261d.hashCode() + o.d(o.d(Boolean.hashCode(this.f5259a) * 31, 31, this.f5260b), 31, this.c)) * 31;
        String str = this.f5262e;
        return this.f5266i.hashCode() + d1.e(d1.e(d1.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f5263f), 31, this.f5264g), 31, this.f5265h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MimiRnStateChanged(isActive=");
        sb2.append(this.f5259a);
        sb2.append(", deviceUniqueCode=");
        sb2.append(this.f5260b);
        sb2.append(", sessionId=");
        sb2.append(this.c);
        sb2.append(", techLevel=");
        sb2.append(this.f5261d);
        sb2.append(", presetHash=");
        sb2.append(this.f5262e);
        sb2.append(", hasHearingData=");
        sb2.append(this.f5263f);
        sb2.append(", isHearingTestActive=");
        sb2.append(this.f5264g);
        sb2.append(", parametersAvailable=");
        sb2.append(this.f5265h);
        sb2.append(", reason=");
        return d1.p(this.f5266i, ")", sb2);
    }
}
