package Y3;

import C4.AbstractC0166a;
import C4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f6173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6174b;
    public final long[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f6175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f6177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f6178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6179h;

    public t(q qVar, long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j) {
        AbstractC0166a.e(iArr.length == jArr2.length);
        AbstractC0166a.e(jArr.length == jArr2.length);
        AbstractC0166a.e(iArr2.length == jArr2.length);
        this.f6173a = qVar;
        this.c = jArr;
        this.f6175d = iArr;
        this.f6176e = i3;
        this.f6177f = jArr2;
        this.f6178g = iArr2;
        this.f6179h = j;
        this.f6174b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j) {
        long[] jArr = this.f6177f;
        for (int iB = G.b(jArr, j, true); iB < jArr.length; iB++) {
            if ((this.f6178g[iB] & 1) != 0) {
                return iB;
            }
        }
        return -1;
    }
}
