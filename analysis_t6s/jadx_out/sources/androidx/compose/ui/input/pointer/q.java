package androidx.compose.ui.input.pointer;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11424b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f11430i;
    public final long j;
    public final long k;

    public q(long j, long j2, long j3, long j9, boolean z10, float f10, int i3, boolean z11, ArrayList arrayList, long j10, long j11) {
        this.f11423a = j;
        this.f11424b = j2;
        this.c = j3;
        this.f11425d = j9;
        this.f11426e = z10;
        this.f11427f = f10;
        this.f11428g = i3;
        this.f11429h = z11;
        this.f11430i = arrayList;
        this.j = j10;
        this.k = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return n.a(this.f11423a, qVar.f11423a) && this.f11424b == qVar.f11424b && F.c.b(this.c, qVar.c) && F.c.b(this.f11425d, qVar.f11425d) && this.f11426e == qVar.f11426e && Float.compare(this.f11427f, qVar.f11427f) == 0 && this.f11428g == qVar.f11428g && this.f11429h == qVar.f11429h && this.f11430i.equals(qVar.f11430i) && F.c.b(this.j, qVar.j) && F.c.b(this.k, qVar.k);
    }

    public final int hashCode() {
        int iD = d1.d(Long.hashCode(this.f11423a) * 31, 31, this.f11424b);
        int i3 = F.c.f1552e;
        return Long.hashCode(this.k) + d1.d((this.f11430i.hashCode() + d1.e(androidx.compose.foundation.text.o.c(this.f11428g, d1.b(d1.e(d1.d(d1.d(iD, 31, this.c), 31, this.f11425d), 31, this.f11426e), this.f11427f, 31), 31), 31, this.f11429h)) * 31, 31, this.j);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PointerInputEventData(id=");
        sb2.append((Object) n.b(this.f11423a));
        sb2.append(", uptime=");
        sb2.append(this.f11424b);
        sb2.append(", positionOnScreen=");
        sb2.append((Object) F.c.i(this.c));
        sb2.append(", position=");
        sb2.append((Object) F.c.i(this.f11425d));
        sb2.append(", down=");
        sb2.append(this.f11426e);
        sb2.append(", pressure=");
        sb2.append(this.f11427f);
        sb2.append(", type=");
        int i3 = this.f11428g;
        if (i3 == 1) {
            str = "Touch";
        } else if (i3 == 2) {
            str = "Mouse";
        } else if (i3 != 3) {
            str = i3 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb2.append((Object) str);
        sb2.append(", issuesEnterExit=");
        sb2.append(this.f11429h);
        sb2.append(", historical=");
        sb2.append(this.f11430i);
        sb2.append(", scrollDelta=");
        sb2.append((Object) F.c.i(this.j));
        sb2.append(", originalEventPosition=");
        sb2.append((Object) F.c.i(this.k));
        sb2.append(')');
        return sb2.toString();
    }
}
