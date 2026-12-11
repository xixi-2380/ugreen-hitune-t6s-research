package C7;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.k;
import kotlin.jvm.internal.h;
import kotlin.reflect.p;
import kotlin.reflect.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f675b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f678f;

    public a(String name, String str, k kVar, v vVar, p pVar, int i3) {
        h.h(name, "name");
        this.f674a = name;
        this.f675b = str;
        this.c = kVar;
        this.f676d = vVar;
        this.f677e = pVar;
        this.f678f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f674a, aVar.f674a) && h.b(this.f675b, aVar.f675b) && h.b(this.c, aVar.c) && h.b(this.f676d, aVar.f676d) && h.b(this.f677e, aVar.f677e) && this.f678f == aVar.f678f;
    }

    public final int hashCode() {
        String str = this.f674a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f675b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        k kVar = this.c;
        int iHashCode3 = (iHashCode2 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        v vVar = this.f676d;
        int iHashCode4 = (iHashCode3 + (vVar != null ? vVar.hashCode() : 0)) * 31;
        p pVar = this.f677e;
        return ((iHashCode4 + (pVar != null ? pVar.hashCode() : 0)) * 31) + this.f678f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Binding(name=");
        sb2.append(this.f674a);
        sb2.append(", jsonName=");
        sb2.append(this.f675b);
        sb2.append(", adapter=");
        sb2.append(this.c);
        sb2.append(", property=");
        sb2.append(this.f676d);
        sb2.append(", parameter=");
        sb2.append(this.f677e);
        sb2.append(", propertyIndex=");
        return o.p(sb2, this.f678f, ")");
    }
}
