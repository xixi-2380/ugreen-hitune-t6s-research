package Xd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f5774a;

    public e(BigInteger bigInteger) {
        this.f5774a = bigInteger;
    }

    @Override // Xd.a
    public final int a() {
        return 1;
    }

    @Override // Xd.a
    public final BigInteger b() {
        return this.f5774a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f5774a.equals(((e) obj).f5774a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5774a.hashCode();
    }
}
