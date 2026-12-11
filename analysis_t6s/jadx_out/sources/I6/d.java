package I6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2686b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2690g;

    public d(int i3, long j, int i10, int i11, int i12, int i13) {
        this.f2685a = j;
        this.f2686b = i3;
        this.f2687d = i10;
        this.f2688e = i11;
        this.f2689f = i12;
        this.f2690g = i13;
        this.c = String.format("%d.%d.%d.%d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
    }

    public static d b(int i3, long j) {
        if (4294967295L == j || -1 == j) {
            return new d(j, i3, 0);
        }
        if (i3 == 1) {
            return new d(i3, j, (int) (j & 255), (int) ((j >> 8) & 255), (int) ((j >> 16) & 255), (int) (255 & (j >> 24)));
        }
        if (i3 == 515) {
            return new d(i3, j, (int) ((j >> 24) & 255), (int) ((j >> 16) & 255), (int) ((j >> 8) & 255), (int) (255 & j));
        }
        if (i3 == 516) {
            return new d(i3, j, (int) ((j >> 24) & 255), (int) ((j >> 16) & 255), (int) ((j >> 8) & 255), (int) (255 & j));
        }
        if (i3 == 2) {
            return new d(i3, j, (int) ((j >> 24) & 255), (int) ((j >> 16) & 255), (int) ((j >> 8) & 255), (int) (255 & j));
        }
        if (i3 == 3) {
            return new d(i3, j, (int) (j & 15), (int) ((j >> 4) & 255), (int) ((j >> 12) & 32767), (int) ((j >> 27) & 31));
        }
        if (i3 == 5) {
            return new d(i3, j, (int) (j & 15), (int) ((j >> 4) & 255), (int) ((j >> 12) & 511), (int) ((j >> 21) & 2047));
        }
        if (i3 == 4) {
            return new d(j, i3, (int) j);
        }
        if (i3 == 7) {
            return new d(j, i3, (int) j);
        }
        return i3 == 514 ? new d(i3, j, (int) ((j >> 8) & 255), (int) (j & 255), (int) ((j >> 24) & 255), (int) (255 & (j >> 16))) : new d(j, i3, (int) j);
    }

    public final int a(d dVar) {
        int i3 = dVar.f2687d;
        int i10 = this.f2687d;
        if (i10 > i3) {
            return 1;
        }
        if (i10 < i3) {
            return -1;
        }
        int i11 = dVar.f2688e;
        int i12 = this.f2688e;
        if (i12 > i11) {
            return 1;
        }
        if (i12 < i11) {
            return -1;
        }
        int i13 = dVar.f2689f;
        int i14 = this.f2689f;
        if (i14 > i13) {
            return 1;
        }
        if (i14 < i13) {
            return -1;
        }
        return Integer.compare(this.f2690g, dVar.f2690g);
    }

    public final String toString() {
        return "ImageVersion{" + String.format("%08X -> %d(%s))", Long.valueOf(this.f2685a), Integer.valueOf(this.f2686b), this.c) + "}";
    }

    public d(long j, int i3, int i10) {
        this.f2685a = j;
        this.f2686b = i3;
        this.f2687d = 0;
        this.f2688e = 0;
        this.f2689f = 0;
        this.f2690g = i10;
        this.c = String.valueOf(i10);
    }
}
