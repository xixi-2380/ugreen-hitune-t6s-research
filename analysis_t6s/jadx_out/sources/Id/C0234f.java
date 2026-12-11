package Id;

import java.math.BigInteger;

/* JADX INFO: renamed from: Id.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0234f extends AbstractC0231c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f2802d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f2803e = BigInteger.valueOf(2);
    public final BigInteger c;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x009c, code lost:
    
        if (1 == (com.facebook.imagepipeline.nativecode.b.N(r1, r15) ? 1 - (r4 & 2) : 0)) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        if (Id.C0234f.f2802d.equals(r14.modPow(r15, r1)) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cc, code lost:
    
        throw new java.lang.IllegalArgumentException("Y value does not appear to be in correct group");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0234f(java.math.BigInteger r14, Id.C0232d r15) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Id.C0234f.<init>(java.math.BigInteger, Id.d):void");
    }

    @Override // Id.AbstractC0231c
    public final boolean equals(Object obj) {
        return (obj instanceof C0234f) && ((C0234f) obj).c.equals(this.c) && super.equals(obj);
    }

    @Override // Id.AbstractC0231c
    public final int hashCode() {
        return this.c.hashCode() ^ super.hashCode();
    }
}
