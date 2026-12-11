package Id;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements org.bouncycastle.crypto.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f2807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f2808b;
    public BigInteger c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f2809d;

    public i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, l lVar) {
        this.f2807a = bigInteger3;
        this.c = bigInteger;
        this.f2808b = bigInteger2;
        this.f2809d = lVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.c.equals(this.c) && iVar.f2808b.equals(this.f2808b) && iVar.f2807a.equals(this.f2807a);
    }

    public final int hashCode() {
        return (this.c.hashCode() ^ this.f2808b.hashCode()) ^ this.f2807a.hashCode();
    }
}
