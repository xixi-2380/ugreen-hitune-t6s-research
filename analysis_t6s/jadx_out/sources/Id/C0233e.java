package Id;

import java.math.BigInteger;

/* JADX INFO: renamed from: Id.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0233e extends AbstractC0231c {
    public final BigInteger c;

    public C0233e(BigInteger bigInteger, C0232d c0232d) {
        super(true, c0232d);
        this.c = bigInteger;
    }

    @Override // Id.AbstractC0231c
    public final boolean equals(Object obj) {
        return (obj instanceof C0233e) && ((C0233e) obj).c.equals(this.c) && super.equals(obj);
    }

    @Override // Id.AbstractC0231c
    public final int hashCode() {
        return this.c.hashCode() ^ super.hashCode();
    }
}
