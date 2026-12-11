package Id;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f2810d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f2811e = BigInteger.valueOf(2);
    public final BigInteger c;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (Id.k.f2810d.equals(r4.modPow(r5.f2808b, r0)) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public k(java.math.BigInteger r4, Id.i r5) {
        /*
            r3 = this;
            r0 = 0
            r3.<init>(r0)
            r3.f2806b = r5
            if (r5 == 0) goto L33
            java.math.BigInteger r0 = r5.c
            java.math.BigInteger r1 = Id.k.f2811e
            int r2 = r1.compareTo(r4)
            if (r2 > 0) goto L2b
            java.math.BigInteger r1 = r0.subtract(r1)
            int r1 = r1.compareTo(r4)
            if (r1 < 0) goto L2b
            java.math.BigInteger r5 = r5.f2808b
            java.math.BigInteger r5 = r4.modPow(r5, r0)
            java.math.BigInteger r0 = Id.k.f2810d
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L2b
            goto L33
        L2b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "y value does not appear to be in correct group"
            r4.<init>(r5)
            throw r4
        L33:
            r3.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Id.k.<init>(java.math.BigInteger, Id.i):void");
    }
}
