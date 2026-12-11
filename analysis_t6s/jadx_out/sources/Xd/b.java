package Xd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5769a = new e(BigInteger.valueOf(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f5770b = new e(BigInteger.valueOf(3));

    public static d a(int[] iArr) {
        if (iArr[0] != 0) {
            throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i3 = 1; i3 < iArr.length; i3++) {
            if (iArr[i3] <= iArr[i3 - 1]) {
                throw new IllegalArgumentException("Polynomial exponents must be monotonically increasing");
            }
        }
        return new d(f5769a, new c(iArr));
    }
}
