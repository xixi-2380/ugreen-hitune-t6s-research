package p193p4;

import p182o4.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends h implements Comparable {
    public long j;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (b(4) != gVar.b(4)) {
            return b(4) ? 1 : -1;
        }
        long j = this.f3877f - gVar.f3877f;
        if (j == 0) {
            j = this.j - gVar.j;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
