package Id;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements org.bouncycastle.crypto.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f2822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f2823b;
    public final BigInteger c;

    public x(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f2822a = bigInteger;
        this.f2823b = bigInteger2;
        this.c = bigInteger3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return xVar.f2822a.equals(this.f2822a) && xVar.f2823b.equals(this.f2823b) && xVar.c.equals(this.c);
    }

    public final int hashCode() {
        return (this.f2822a.hashCode() ^ this.f2823b.hashCode()) ^ this.c.hashCode();
    }
}
