package androidx.compose.ui.graphics.painter;

import F.f;
import G.e;
import T.i;
import T.k;
import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C0723f;
import androidx.compose.ui.graphics.F;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f11250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f11251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f11252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11253i;
    public final long j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractC0738v f11254l;

    public a(F f10) {
        int i3;
        int i10;
        long j = i.f4791b;
        C0723f c0723f = (C0723f) f10;
        long jA = F0.a.a(c0723f.f11238a.getWidth(), c0723f.f11238a.getHeight());
        this.f11250f = f10;
        this.f11251g = j;
        this.f11252h = jA;
        this.f11253i = 1;
        if (((int) (j >> 32)) >= 0 && ((int) (j & 4294967295L)) >= 0 && (i3 = (int) (jA >> 32)) >= 0 && (i10 = (int) (jA & 4294967295L)) >= 0) {
            C0723f c0723f2 = (C0723f) f10;
            if (i3 <= c0723f2.f11238a.getWidth() && i10 <= c0723f2.f11238a.getHeight()) {
                this.j = jA;
                this.k = 1.0f;
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final void a(float f10) {
        this.k = f10;
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final void b(AbstractC0738v abstractC0738v) {
        this.f11254l = abstractC0738v;
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final long c() {
        return F0.a.g0(this.j);
    }

    @Override // androidx.compose.ui.graphics.painter.b
    public final void d(e eVar) {
        e.E(eVar, this.f11250f, this.f11251g, this.f11252h, F0.a.a(p078fc.b.X(f.d(eVar.c())), p078fc.b.X(f.b(eVar.c()))), this.k, this.f11254l, this.f11253i, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f11250f, aVar.f11250f) && i.b(this.f11251g, aVar.f11251g) && k.a(this.f11252h, aVar.f11252h) && this.f11253i == aVar.f11253i;
    }

    public final int hashCode() {
        int iHashCode = this.f11250f.hashCode() * 31;
        int i3 = i.c;
        return Integer.hashCode(this.f11253i) + d1.d(d1.d(iHashCode, 31, this.f11251g), 31, this.f11252h);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.f11250f);
        sb2.append(", srcOffset=");
        sb2.append((Object) i.c(this.f11251g));
        sb2.append(", srcSize=");
        sb2.append((Object) k.b(this.f11252h));
        sb2.append(", filterQuality=");
        int i3 = this.f11253i;
        if (i3 == 0) {
            str = "None";
        } else if (i3 == 1) {
            str = "Low";
        } else if (i3 == 2) {
            str = "Medium";
        } else {
            str = i3 == 3 ? "High" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
