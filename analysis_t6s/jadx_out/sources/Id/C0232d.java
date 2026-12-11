package Id;

import java.math.BigInteger;

/* JADX INFO: renamed from: Id.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0232d implements org.bouncycastle.crypto.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f2796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f2797b;
    public final BigInteger c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BigInteger f2798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0235g f2801g;

    public C0232d(BigInteger bigInteger, BigInteger bigInteger2, int i3) {
        this(bigInteger, bigInteger2, null, (i3 != 0 && i3 < 160) ? i3 : 160, i3, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0232d)) {
            return false;
        }
        C0232d c0232d = (C0232d) obj;
        BigInteger bigInteger = c0232d.c;
        BigInteger bigInteger2 = this.c;
        if (bigInteger2 != null) {
            if (!bigInteger2.equals(bigInteger)) {
                return false;
            }
        } else if (bigInteger != null) {
            return false;
        }
        return c0232d.f2797b.equals(this.f2797b) && c0232d.f2796a.equals(this.f2796a);
    }

    public final int hashCode() {
        int iHashCode = this.f2797b.hashCode() ^ this.f2796a.hashCode();
        BigInteger bigInteger = this.c;
        return iHashCode ^ (bigInteger != null ? bigInteger.hashCode() : 0);
    }

    public C0232d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i3, int i10, BigInteger bigInteger4, C0235g c0235g) {
        if (i10 != 0) {
            if (i10 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i10 < i3) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i3 > bigInteger.bitLength() && !org.bouncycastle.util.f.b("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f2796a = bigInteger2;
        this.f2797b = bigInteger;
        this.c = bigInteger3;
        this.f2799e = i3;
        this.f2800f = i10;
        this.f2798d = bigInteger4;
        this.f2801g = c0235g;
    }
}
