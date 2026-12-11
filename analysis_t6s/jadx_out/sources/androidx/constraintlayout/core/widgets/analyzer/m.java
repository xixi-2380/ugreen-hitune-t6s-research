package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f12595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f12596b;

    public static long a(f fVar, long j) {
        r rVar = fVar.f12585d;
        ArrayList arrayList = fVar.k;
        if (rVar instanceof j) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) arrayList.get(i3);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f12585d != rVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f12587f) + j));
                }
            }
        }
        f fVar3 = rVar.f12612i;
        f fVar4 = rVar.f12611h;
        if (fVar != fVar3) {
            return jMin;
        }
        long j2 = j - rVar.j();
        return Math.min(Math.min(jMin, a(fVar4, j2)), j2 - ((long) fVar4.f12587f));
    }

    public static long b(f fVar, long j) {
        r rVar = fVar.f12585d;
        ArrayList arrayList = fVar.k;
        if (rVar instanceof j) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) arrayList.get(i3);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f12585d != rVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f12587f) + j));
                }
            }
        }
        f fVar3 = rVar.f12611h;
        f fVar4 = rVar.f12612i;
        if (fVar != fVar3) {
            return jMax;
        }
        long j2 = rVar.j() + j;
        return Math.max(Math.max(jMax, b(fVar4, j2)), j2 - ((long) fVar4.f12587f));
    }
}
