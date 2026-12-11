package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f8052a;

    static {
        long[] jArr = A.f8026a;
        int iD = A.d(0);
        int iMax = iD > 0 ? Math.max(7, A.c(iD)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            kotlin.collections.p.r0(jArr);
        }
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        A.a(iMax);
        int[] iArr = new int[iMax];
        f8052a = new int[0];
    }
}
