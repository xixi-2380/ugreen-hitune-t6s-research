package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1898g implements j$.time.temporal.p, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f33202e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Chronology f33203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33204b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33205d;

    static {
        j$.time.b.a(new Object[]{j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS});
    }

    public C1898g(Chronology chronology, int i3, int i10, int i11) {
        this.f33203a = chronology;
        this.f33204b = i3;
        this.c = i10;
        this.f33205d = i11;
    }

    public final String toString() {
        if (this.f33204b == 0 && this.c == 0 && this.f33205d == 0) {
            return this.f33203a.toString() + " P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33203a.toString());
        sb2.append(" P");
        int i3 = this.f33204b;
        if (i3 != 0) {
            sb2.append(i3);
            sb2.append('Y');
        }
        int i10 = this.c;
        if (i10 != 0) {
            sb2.append(i10);
            sb2.append('M');
        }
        int i11 = this.f33205d;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('D');
        }
        return sb2.toString();
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m r(j$.time.temporal.m mVar) {
        Chronology chronology = (Chronology) mVar.d(j$.time.temporal.r.f33387b);
        if (chronology == null || this.f33203a.equals(chronology)) {
            if (this.c != 0) {
                j$.time.temporal.u uVarX = this.f33203a.x(j$.time.temporal.a.MONTH_OF_YEAR);
                long j = (uVarX.f33392a == uVarX.f33393b && uVarX.c == uVarX.f33394d && uVarX.d()) ? (uVarX.f33394d - uVarX.f33392a) + 1 : -1L;
                if (j > 0) {
                    mVar = mVar.b((((long) this.f33204b) * j) + ((long) this.c), j$.time.temporal.b.MONTHS);
                } else {
                    int i3 = this.f33204b;
                    if (i3 != 0) {
                        mVar = mVar.b(i3, j$.time.temporal.b.YEARS);
                    }
                    mVar = mVar.b(this.c, j$.time.temporal.b.MONTHS);
                }
            } else {
                int i10 = this.f33204b;
                if (i10 != 0) {
                    mVar = mVar.b(i10, j$.time.temporal.b.YEARS);
                }
            }
            int i11 = this.f33205d;
            return i11 != 0 ? mVar.b(i11, j$.time.temporal.b.DAYS) : mVar;
        }
        throw new j$.time.c("Chronology mismatch, expected: " + this.f33203a.p() + ", actual: " + chronology.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1898g) {
            C1898g c1898g = (C1898g) obj;
            if (this.f33204b == c1898g.f33204b && this.c == c1898g.c && this.f33205d == c1898g.f33205d && this.f33203a.equals(c1898g.f33203a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f33205d, 16) + (Integer.rotateLeft(this.c, 8) + this.f33204b)) ^ this.f33203a.hashCode();
    }

    public Object writeReplace() {
        return new C((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
