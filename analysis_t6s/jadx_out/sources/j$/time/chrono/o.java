package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends AbstractC1895d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient m f33220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int f33221b;
    public final transient int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f33222d;

    @Override // j$.time.chrono.InterfaceC1893b
    public final ChronoLocalDateTime L(LocalTime localTime) {
        return new C1897f(this, localTime);
    }

    public o(m mVar, int i3, int i10, int i11) {
        mVar.c0(i3, i10, i11);
        this.f33220a = mVar;
        this.f33221b = i3;
        this.c = i10;
        this.f33222d = i11;
    }

    public o(m mVar, long j) {
        int i3 = (int) j;
        mVar.Z();
        if (i3 < mVar.f33214f || i3 >= mVar.f33215g) {
            throw new j$.time.c("Hijrah date out of range");
        }
        int iBinarySearch = Arrays.binarySearch(mVar.f33213e, i3);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int[] iArr = {mVar.b0(iBinarySearch), ((mVar.f33216h + iBinarySearch) % 12) + 1, (i3 - mVar.f33213e[iBinarySearch]) + 1};
        this.f33220a = mVar;
        this.f33221b = iArr[0];
        this.c = iArr[1];
        this.f33222d = iArr[2];
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final Chronology g() {
        return this.f33220a;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final k N() {
        return p.AH;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final int U() {
        return this.f33220a.f0(this.f33221b, 12);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.z(this);
        }
        if (!i(qVar)) {
            throw new j$.time.temporal.t(j$.time.d.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i3 = n.f33219a[aVar.ordinal()];
        if (i3 == 1) {
            return j$.time.temporal.u.f(1L, this.f33220a.d0(this.f33221b, this.c));
        }
        if (i3 != 2) {
            return i3 != 3 ? this.f33220a.x(aVar) : j$.time.temporal.u.f(1L, 5L);
        }
        return j$.time.temporal.u.f(1L, U());
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.P(this);
        }
        switch (n.f33219a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.f33222d;
            case 2:
                return P();
            case 3:
                return ((this.f33222d - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(K() + 3, 7)) + 1;
            case 5:
                return ((this.f33222d - 1) % 7) + 1;
            case 6:
                return ((P() - 1) % 7) + 1;
            case 7:
                return K();
            case 8:
                return ((P() - 1) / 7) + 1;
            case 9:
                return this.c;
            case 10:
                return ((((long) this.f33221b) * 12) + ((long) this.c)) - 1;
            case 11:
                return this.f33221b;
            case 12:
                return this.f33221b;
            case 13:
                return this.f33221b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.t(j$.time.d.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final o a(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (o) super.a(j, qVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        this.f33220a.x(aVar).b(j, aVar);
        int i3 = (int) j;
        switch (n.f33219a[aVar.ordinal()]) {
            case 1:
                return Z(this.f33221b, this.c, i3);
            case 2:
                return z(Math.min(i3, U()) - P());
            case 3:
                return z((j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return z(j - ((long) (((int) Math.floorMod(K() + 3, 7)) + 1)));
            case 5:
                return z(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return z(j - j(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new o(this.f33220a, j);
            case 8:
                return z((j - j(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return Z(this.f33221b, i3, this.f33222d);
            case 10:
                return F(j - (((((long) this.f33221b) * 12) + ((long) this.c)) - 1));
            case 11:
                if (this.f33221b < 1) {
                    i3 = 1 - i3;
                }
                return Z(i3, this.c, this.f33222d);
            case 12:
                return Z(i3, this.c, this.f33222d);
            case 13:
                return Z(1 - this.f33221b, this.c, this.f33222d);
            default:
                throw new j$.time.temporal.t(j$.time.d.a("Unsupported field: ", qVar));
        }
    }

    public final o Z(int i3, int i10, int i11) {
        int iD0 = this.f33220a.d0(i3, i10);
        if (i11 > iD0) {
            i11 = iD0;
        }
        return new o(this.f33220a, i3, i10, i11);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (o) super.l(localDate);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b l(j$.time.temporal.n nVar) {
        return (o) super.l(nVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b R(j$.time.temporal.p pVar) {
        return (o) super.R(pVar);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final long K() {
        return this.f33220a.c0(this.f33221b, this.c, this.f33222d);
    }

    public final int P() {
        return this.f33220a.f0(this.f33221b, this.c - 1) + this.f33222d;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final boolean w() {
        return this.f33220a.X(this.f33221b);
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b I(long j) {
        return j == 0 ? this : Z(Math.addExact(this.f33221b, (int) j), this.c, this.f33222d);
    }

    @Override // j$.time.chrono.AbstractC1895d
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final o F(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.f33221b) * 12) + ((long) (this.c - 1)) + j;
        m mVar = this.f33220a;
        long jFloorDiv = Math.floorDiv(j2, 12L);
        if (jFloorDiv >= mVar.b0(0) && jFloorDiv <= mVar.b0(mVar.f33213e.length - 1) - 1) {
            return Z((int) jFloorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.f33222d);
        }
        throw new j$.time.c("Invalid Hijrah year: " + jFloorDiv);
    }

    @Override // j$.time.chrono.AbstractC1895d
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final o z(long j) {
        return new o(this.f33220a, K() + j);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final InterfaceC1893b b(long j, j$.time.temporal.s sVar) {
        return (o) super.b(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    public final j$.time.temporal.m b(long j, j$.time.temporal.s sVar) {
        return (o) super.b(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final InterfaceC1893b c(long j, j$.time.temporal.s sVar) {
        return (o) super.c(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return (o) super.c(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f33221b == oVar.f33221b && this.c == oVar.c && this.f33222d == oVar.f33222d && this.f33220a.equals(oVar.f33220a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final int hashCode() {
        int i3 = this.f33221b;
        int i10 = this.c;
        int i11 = this.f33222d;
        this.f33220a.getClass();
        return (((i3 << 11) + (i10 << 6)) + i11) ^ ((i3 & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C((byte) 6, this);
    }
}
