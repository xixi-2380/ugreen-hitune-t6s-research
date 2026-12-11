package Pd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f4124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f4125b;
    public final BigInteger c;

    public l(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f4124a = bigInteger;
        this.f4125b = bigInteger2;
        this.c = bigInteger3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.c.equals(lVar.c) && this.f4124a.equals(lVar.f4124a) && this.f4125b.equals(lVar.f4125b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.c.hashCode() ^ this.f4124a.hashCode()) ^ this.f4125b.hashCode();
    }
}
