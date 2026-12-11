package S0;

import androidx.compose.foundation.text.o;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4618b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4620e;

    public b(String str, String str2, String str3, List columnNames, List referenceColumnNames) {
        h.g(columnNames, "columnNames");
        h.g(referenceColumnNames, "referenceColumnNames");
        this.f4617a = str;
        this.f4618b = str2;
        this.c = str3;
        this.f4619d = columnNames;
        this.f4620e = referenceColumnNames;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (h.b(this.f4617a, bVar.f4617a) && h.b(this.f4618b, bVar.f4618b) && h.b(this.c, bVar.c) && h.b(this.f4619d, bVar.f4619d)) {
            return h.b(this.f4620e, bVar.f4620e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4620e.hashCode() + o.e(this.f4619d, o.d(o.d(this.f4617a.hashCode() * 31, 31, this.f4618b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ForeignKey{referenceTable='");
        sb2.append(this.f4617a);
        sb2.append("', onDelete='");
        sb2.append(this.f4618b);
        sb2.append(" +', onUpdate='");
        sb2.append(this.c);
        sb2.append("', columnNames=");
        sb2.append(this.f4619d);
        sb2.append(", referenceColumnNames=");
        return D0.c.o(sb2, this.f4620e, '}');
    }
}
