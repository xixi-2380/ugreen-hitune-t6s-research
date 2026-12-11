package W3;

import R3.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f5549d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5550a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5551b;
    public int c;

    public static long a(int i3, byte[] bArr, boolean z10) {
        long j = ((long) bArr[0]) & 255;
        if (z10) {
            j &= ~f5549d[i3 - 1];
        }
        for (int i10 = 1; i10 < i3; i10++) {
            j = (j << 8) | (((long) bArr[i10]) & 255);
        }
        return j;
    }

    public final long b(k kVar, boolean z10, boolean z11, int i3) {
        int i10;
        int i11 = this.f5551b;
        byte[] bArr = this.f5550a;
        if (i11 == 0) {
            if (!kVar.g(bArr, 0, 1, z10)) {
                return -1L;
            }
            int i12 = bArr[0] & 255;
            int i13 = 0;
            while (true) {
                if (i13 >= 8) {
                    i10 = -1;
                    break;
                }
                if ((f5549d[i13] & ((long) i12)) != 0) {
                    i10 = i13 + 1;
                    break;
                }
                i13++;
            }
            this.c = i10;
            if (i10 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f5551b = 1;
        }
        int i14 = this.c;
        if (i14 > i3) {
            this.f5551b = 0;
            return -2L;
        }
        if (i14 != 1) {
            kVar.readFully(bArr, 1, i14 - 1);
        }
        this.f5551b = 0;
        return a(this.c, bArr, z11);
    }
}
