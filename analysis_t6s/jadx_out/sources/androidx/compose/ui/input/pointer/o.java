package androidx.compose.ui.input.pointer;

import java.util.ArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11412b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f11416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11418i;
    public final long j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f11419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f11420m;

    public o(long j, long j2, long j3, boolean z10, float f10, long j9, long j10, boolean z11, boolean z12, int i3, long j11) {
        this.f11411a = j;
        this.f11412b = j2;
        this.c = j3;
        this.f11413d = z10;
        this.f11414e = f10;
        this.f11415f = j9;
        this.f11416g = j10;
        this.f11417h = z11;
        this.f11418i = i3;
        this.j = j11;
        this.f11419l = F.c.f1550b;
        c cVar = new c();
        cVar.f11386a = z12;
        cVar.f11387b = z12;
        this.f11420m = cVar;
    }

    public final void a() {
        c cVar = this.f11420m;
        cVar.f11387b = true;
        cVar.f11386a = true;
    }

    public final boolean b() {
        c cVar = this.f11420m;
        return cVar.f11387b || cVar.f11386a;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) n.b(this.f11411a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f11412b);
        sb2.append(", position=");
        sb2.append((Object) F.c.i(this.c));
        sb2.append(", pressed=");
        sb2.append(this.f11413d);
        sb2.append(", pressure=");
        sb2.append(this.f11414e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f11415f);
        sb2.append(", previousPosition=");
        sb2.append((Object) F.c.i(this.f11416g));
        sb2.append(", previousPressed=");
        sb2.append(this.f11417h);
        sb2.append(", isConsumed=");
        sb2.append(b());
        sb2.append(", type=");
        int i3 = this.f11418i;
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
        sb2.append(", historical=");
        Object obj = this.k;
        if (obj == null) {
            obj = EmptyList.INSTANCE;
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) F.c.i(this.j));
        sb2.append(')');
        return sb2.toString();
    }

    public o(long j, long j2, long j3, boolean z10, float f10, long j9, long j10, boolean z11, int i3, ArrayList arrayList, long j11, long j12) {
        this(j, j2, j3, z10, f10, j9, j10, z11, false, i3, j11);
        this.k = arrayList;
        this.f11419l = j12;
    }
}
