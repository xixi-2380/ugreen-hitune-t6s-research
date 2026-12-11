package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends AbstractC1895d {
    private static final long serialVersionUID = 1300372329181994526L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f33187a;

    @Override // j$.time.chrono.InterfaceC1893b
    public final ChronoLocalDateTime L(LocalTime localTime) {
        return new C1897f(this, localTime);
    }

    public A(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.f33187a = localDate;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final Chronology g() {
        return y.f33237d;
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final int hashCode() {
        y.f33237d.getClass();
        return this.f33187a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final k N() {
        return P() >= 1 ? B.ROC : B.BEFORE_ROC;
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
        int i3 = z.f33238a[aVar.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            return this.f33187a.k(qVar);
        }
        if (i3 != 4) {
            return y.f33237d.x(aVar);
        }
        j$.time.temporal.u uVar = j$.time.temporal.a.YEAR.f33369b;
        return j$.time.temporal.u.f(1L, P() <= 0 ? (-uVar.f33392a) + 1912 : uVar.f33394d - 1911);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i3 = z.f33238a[((j$.time.temporal.a) qVar).ordinal()];
            if (i3 == 4) {
                int iP = P();
                if (iP < 1) {
                    iP = 1 - iP;
                }
                return iP;
            }
            if (i3 == 5) {
                return ((((long) P()) * 12) + ((long) this.f33187a.getMonthValue())) - 1;
            }
            if (i3 == 6) {
                return P();
            }
            if (i3 != 7) {
                return this.f33187a.j(qVar);
            }
            return P() < 1 ? 0 : 1;
        }
        return qVar.P(this);
    }

    public final int P() {
        return this.f33187a.getYear() - 1911;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final A a(long j, j$.time.temporal.q qVar) {
        int iA;
        int i3;
        int i10;
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (j(aVar) == j) {
                return this;
            }
            int[] iArr = z.f33238a;
            int i11 = iArr[aVar.ordinal()];
            if (i11 == 4) {
                iA = y.f33237d.x(aVar).a(j, aVar);
                i3 = iArr[aVar.ordinal()];
                if (i3 != 4) {
                    LocalDate localDate = this.f33187a;
                    if (P() >= 1) {
                        i10 = iA + 1911;
                    } else {
                        i10 = 1912 - iA;
                    }
                    return Y(localDate.j0(i10));
                }
                if (i3 != 6) {
                    return Y(this.f33187a.j0(iA + 1911));
                }
                if (i3 == 7) {
                    return Y(this.f33187a.j0(1912 - P()));
                }
            } else {
                if (i11 == 5) {
                    y.f33237d.x(aVar).b(j, aVar);
                    return Y(this.f33187a.plusMonths(j - (((((long) P()) * 12) + ((long) this.f33187a.getMonthValue())) - 1)));
                }
                if (i11 == 6 || i11 == 7) {
                    iA = y.f33237d.x(aVar).a(j, aVar);
                    i3 = iArr[aVar.ordinal()];
                    if (i3 != 4) {
                        LocalDate localDate2 = this.f33187a;
                        if (P() >= 1) {
                            i10 = iA + 1911;
                        } else {
                            i10 = 1912 - iA;
                        }
                        return Y(localDate2.j0(i10));
                    }
                    if (i3 != 6) {
                        return Y(this.f33187a.j0(iA + 1911));
                    }
                    if (i3 == 7) {
                        return Y(this.f33187a.j0(1912 - P()));
                    }
                }
            }
            return Y(this.f33187a.a(j, qVar));
        }
        return (A) super.a(j, qVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (A) super.l(localDate);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b l(j$.time.temporal.n nVar) {
        return (A) super.l(nVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b R(j$.time.temporal.p pVar) {
        return (A) super.R(pVar);
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b I(long j) {
        return Y(this.f33187a.f0(j));
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b F(long j) {
        return Y(this.f33187a.plusMonths(j));
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b z(long j) {
        return Y(this.f33187a.d0(j));
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final InterfaceC1893b b(long j, j$.time.temporal.s sVar) {
        return (A) super.b(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    public final j$.time.temporal.m b(long j, j$.time.temporal.s sVar) {
        return (A) super.b(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final InterfaceC1893b c(long j, j$.time.temporal.s sVar) {
        return (A) super.c(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return (A) super.c(j, sVar);
    }

    public final A Y(LocalDate localDate) {
        return localDate.equals(this.f33187a) ? this : new A(localDate);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final long K() {
        return this.f33187a.K();
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A) {
            return this.f33187a.equals(((A) obj).f33187a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C((byte) 7, this);
    }
}
