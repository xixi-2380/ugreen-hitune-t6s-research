package p301z4;

import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.AbstractC1253n3;
import com.google.common.collect.AbstractC1265q0;
import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39542b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f39547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f39548i;

    /* JADX WARN: Multi-variable type inference failed */
    public h(C1155y c1155y, e eVar, int i3, String str) {
        int iE1;
        boolean z10 = false;
        this.f39542b = j.G1(i3, false);
        int i10 = c1155y.f20963d;
        int i11 = c1155y.f20964e;
        int i12 = eVar.w;
        ImmutableList immutableList = eVar.f39578r;
        int i13 = i10 & (~i12);
        this.c = (i13 & 1) != 0;
        this.f39543d = (i13 & 2) != 0;
        ImmutableList immutableListOf = immutableList.isEmpty() ? ImmutableList.of("") : immutableList;
        int i14 = 0;
        while (true) {
            if (i14 >= immutableListOf.size()) {
                i14 = Integer.MAX_VALUE;
                iE1 = 0;
                break;
            } else {
                iE1 = j.E1(c1155y, (String) immutableListOf.get(i14), eVar.f39580t);
                if (iE1 > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.f39544e = i14;
        this.f39545f = iE1;
        int iBitCount = Integer.bitCount(eVar.f39579s & i11);
        this.f39546g = iBitCount;
        this.f39548i = (i11 & 1088) != 0;
        int iE2 = j.E1(c1155y, str, j.I1(str) == null);
        this.f39547h = iE2;
        if (iE1 > 0 || ((immutableList.isEmpty() && iBitCount > 0) || this.c || (this.f39543d && iE2 > 0))) {
            z10 = true;
        }
        this.f39541a = z10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(h hVar) {
        AbstractC1265q0 abstractC1265q0C = AbstractC1265q0.f21945a.d(this.f39542b, hVar.f39542b).c(Integer.valueOf(this.f39544e), Integer.valueOf(hVar.f39544e), AbstractC1253n3.natural().reverse());
        int i3 = hVar.f39545f;
        int i10 = this.f39545f;
        AbstractC1265q0 abstractC1265q0A = abstractC1265q0C.a(i10, i3);
        int i11 = hVar.f39546g;
        int i12 = this.f39546g;
        AbstractC1265q0 abstractC1265q0A2 = abstractC1265q0A.a(i12, i11).d(this.c, hVar.c).c(Boolean.valueOf(this.f39543d), Boolean.valueOf(hVar.f39543d), i10 == 0 ? AbstractC1253n3.natural() : AbstractC1253n3.natural().reverse()).a(this.f39547h, hVar.f39547h);
        if (i12 == 0) {
            abstractC1265q0A2 = abstractC1265q0A2.e(this.f39548i, hVar.f39548i);
        }
        return abstractC1265q0A2.f();
    }
}
