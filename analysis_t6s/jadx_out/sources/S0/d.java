package S0;

import androidx.compose.foundation.text.o;
import androidx.room.Index$Order;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4625b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4626d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public d(String str, boolean z10, List columns, List orders) {
        h.g(columns, "columns");
        h.g(orders, "orders");
        this.f4624a = str;
        this.f4625b = z10;
        this.c = columns;
        this.f4626d = orders;
        if (orders.isEmpty()) {
            int size = columns.size();
            orders = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                orders.add(Index$Order.ASC.name());
            }
        }
        this.f4626d = orders;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = dVar.f4624a;
            if (this.f4625b == dVar.f4625b && h.b(this.c, dVar.c) && h.b(this.f4626d, dVar.f4626d)) {
                String str2 = this.f4624a;
                return x.v0(str2, "index_", false) ? x.v0(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f4624a;
        return this.f4626d.hashCode() + o.e(this.c, (((x.v0(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f4625b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        return "Index{name='" + this.f4624a + "', unique=" + this.f4625b + ", columns=" + this.c + ", orders=" + this.f4626d + "'}";
    }
}
