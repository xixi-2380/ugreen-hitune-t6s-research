package p301z4;

import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.AbstractC1253n3;
import com.google.common.collect.AbstractC1265q0;
import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f39550b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39554g;

    public i(C1155y c1155y, e eVar, int i3, boolean z10) {
        float f10 = c1155y.f20976s;
        int i10 = c1155y.f20967h;
        int i11 = c1155y.f20975r;
        int i12 = c1155y.f20974q;
        ImmutableList immutableList = eVar.f39572l;
        this.f39550b = eVar;
        boolean z11 = true;
        int i13 = 0;
        int i14 = -1;
        this.f39549a = z10 && (i12 == -1 || i12 <= eVar.f39564a) && ((i11 == -1 || i11 <= eVar.f39565b) && ((f10 == -1.0f || f10 <= ((float) eVar.c)) && (i10 == -1 || i10 <= eVar.f39566d)));
        if (!z10 || ((i12 != -1 && i12 < eVar.f39567e) || ((i11 != -1 && i11 < eVar.f39568f) || ((f10 != -1.0f && f10 < eVar.f39569g) || (i10 != -1 && i10 < eVar.f39570h))))) {
            z11 = false;
        }
        this.c = z11;
        this.f39551d = j.G1(i3, false);
        this.f39552e = i10;
        if (i12 != -1 && i11 != -1) {
            i14 = i12 * i11;
        }
        this.f39553f = i14;
        while (i13 < immutableList.size()) {
            String str = c1155y.f20969l;
            if (str != null && str.equals(immutableList.get(i13))) {
                this.f39554g = i13;
            }
            i13++;
        }
        i13 = Integer.MAX_VALUE;
        this.f39554g = i13;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(i iVar) {
        boolean z10 = this.f39551d;
        boolean z11 = this.f39549a;
        AbstractC1253n3 abstractC1253n3Reverse = (z11 && z10) ? j.f39556f : j.f39556f.reverse();
        boolean z12 = iVar.f39551d;
        int i3 = iVar.f39552e;
        AbstractC1265q0 abstractC1265q0C = AbstractC1265q0.f21945a.d(z10, z12).d(z11, iVar.f39549a).d(this.c, iVar.c).c(Integer.valueOf(this.f39554g), Integer.valueOf(iVar.f39554g), AbstractC1253n3.natural().reverse());
        int i10 = this.f39552e;
        return abstractC1265q0C.c(Integer.valueOf(i10), Integer.valueOf(i3), this.f39550b.f39581u ? j.f39556f.reverse() : j.f39557g).c(Integer.valueOf(this.f39553f), Integer.valueOf(iVar.f39553f), abstractC1253n3Reverse).c(Integer.valueOf(i10), Integer.valueOf(i3), abstractC1253n3Reverse).f();
    }
}
