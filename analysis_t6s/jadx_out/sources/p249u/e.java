package p249u;

import F.c;
import F.d;
import F.f;
import Q3.l;
import T.b;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.L;
import androidx.compose.ui.graphics.W;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f37766b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f37767d;

    public e(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f37765a = aVar;
        this.f37766b = aVar2;
        this.c = aVar3;
        this.f37767d = aVar4;
    }

    public static e b(e eVar, b bVar, b bVar2, b bVar3, b bVar4, int i3) {
        a aVar = bVar;
        if ((i3 & 1) != 0) {
            aVar = eVar.f37765a;
        }
        a aVar2 = bVar2;
        if ((i3 & 2) != 0) {
            aVar2 = eVar.f37766b;
        }
        a aVar3 = bVar3;
        if ((i3 & 4) != 0) {
            aVar3 = eVar.c;
        }
        a aVar4 = bVar4;
        if ((i3 & 8) != 0) {
            aVar4 = eVar.f37767d;
        }
        eVar.getClass();
        return new e(aVar, aVar2, aVar3, aVar4);
    }

    @Override // androidx.compose.ui.graphics.W
    public final C a(long j, LayoutDirection layoutDirection, b bVar) {
        float fA = this.f37765a.a(bVar, j);
        float fA2 = this.f37766b.a(bVar, j);
        float fA3 = this.c.a(bVar, j);
        float fA4 = this.f37767d.a(bVar, j);
        float fC = f.c(j);
        float f10 = fA + fA4;
        if (f10 > fC) {
            float f11 = fC / f10;
            fA *= f11;
            fA4 *= f11;
        }
        float f12 = fA2 + fA3;
        if (f12 > fC) {
            float f13 = fC / f12;
            fA2 *= f13;
            fA3 *= f13;
        }
        if (fA < CropImageView.DEFAULT_ASPECT_RATIO || fA2 < CropImageView.DEFAULT_ASPECT_RATIO || fA3 < CropImageView.DEFAULT_ASPECT_RATIO || fA4 < CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return new K(p000a.b.c(c.f1550b, j));
        }
        d dVarC = p000a.b.c(c.f1550b, j);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f14 = layoutDirection == layoutDirection2 ? fA : fA2;
        long jA = l.a(f14, f14);
        if (layoutDirection == layoutDirection2) {
            fA = fA2;
        }
        long jA2 = l.a(fA, fA);
        float f15 = layoutDirection == layoutDirection2 ? fA3 : fA4;
        long jA3 = l.a(f15, f15);
        if (layoutDirection != layoutDirection2) {
            fA4 = fA3;
        }
        return new L(new F.e(dVarC.f1555a, dVarC.f1556b, dVarC.c, dVarC.f1557d, jA, jA2, jA3, l.a(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return h.b(this.f37765a, eVar.f37765a) && h.b(this.f37766b, eVar.f37766b) && h.b(this.c, eVar.c) && h.b(this.f37767d, eVar.f37767d);
    }

    public final int hashCode() {
        return this.f37767d.hashCode() + ((this.c.hashCode() + ((this.f37766b.hashCode() + (this.f37765a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f37765a + ", topEnd = " + this.f37766b + ", bottomEnd = " + this.c + ", bottomStart = " + this.f37767d + ')';
    }
}
