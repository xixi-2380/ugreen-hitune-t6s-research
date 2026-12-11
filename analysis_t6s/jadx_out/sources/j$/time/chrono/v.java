package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends AbstractC1895d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDate f33229d = LocalDate.of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f33230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient w f33231b;
    public final transient int c;

    @Override // j$.time.chrono.InterfaceC1893b
    public final ChronoLocalDateTime L(LocalTime localTime) {
        return new C1897f(this, localTime);
    }

    public v(LocalDate localDate) {
        if (localDate.W(f33229d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 is not supported");
        }
        w wVarO = w.o(localDate);
        this.f33231b = wVarO;
        this.c = (localDate.getYear() - wVarO.f33235b.getYear()) + 1;
        this.f33230a = localDate;
    }

    public v(w wVar, int i3, LocalDate localDate) {
        if (localDate.W(f33229d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 is not supported");
        }
        this.f33231b = wVar;
        this.c = i3;
        this.f33230a = localDate;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final Chronology g() {
        return t.f33227d;
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final int hashCode() {
        t.f33227d.getClass();
        return this.f33230a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final k N() {
        return this.f33231b;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final int U() {
        int iU;
        w wVarP = this.f33231b.p();
        if (wVarP != null && wVarP.f33235b.getYear() == this.f33230a.getYear()) {
            iU = wVarP.f33235b.P() - 1;
        } else {
            iU = this.f33230a.U();
        }
        return this.c == 1 ? iU - (this.f33231b.f33235b.P() - 1) : iU;
    }

    @Override // j$.time.chrono.InterfaceC1893b, j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).isDateBased();
        }
        return qVar != null && qVar.r(this);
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
        int i3 = u.f33228a[aVar.ordinal()];
        if (i3 == 1) {
            return j$.time.temporal.u.f(1L, this.f33230a.lengthOfMonth());
        }
        if (i3 == 2) {
            return j$.time.temporal.u.f(1L, U());
        }
        if (i3 != 3) {
            return t.f33227d.x(aVar);
        }
        int year = this.f33231b.f33235b.getYear();
        w wVarP = this.f33231b.p();
        return wVarP != null ? j$.time.temporal.u.f(1L, (wVarP.f33235b.getYear() - year) + 1) : j$.time.temporal.u.f(1L, 999999999 - year);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.P(this);
        }
        switch (u.f33228a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 2:
                return this.c == 1 ? (this.f33230a.P() - this.f33231b.f33235b.P()) + 1 : this.f33230a.P();
            case 3:
                return this.c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.t(j$.time.d.a("Unsupported field: ", qVar));
            case 8:
                return this.f33231b.f33234a;
            default:
                return this.f33230a.j(qVar);
        }
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final v a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (j(aVar) == j) {
                return this;
            }
            int[] iArr = u.f33228a;
            int i3 = iArr[aVar.ordinal()];
            if (i3 == 3 || i3 == 8 || i3 == 9) {
                t tVar = t.f33227d;
                int iA = tVar.x(aVar).a(j, aVar);
                int i10 = iArr[aVar.ordinal()];
                if (i10 == 3) {
                    return Z(this.f33230a.j0(tVar.C(this.f33231b, iA)));
                }
                if (i10 == 8) {
                    return Z(this.f33230a.j0(tVar.C(w.q(iA), this.c)));
                }
                if (i10 == 9) {
                    return Z(this.f33230a.j0(iA));
                }
            }
            return Z(this.f33230a.a(j, qVar));
        }
        return (v) super.a(j, qVar);
    }

    public final v Y(j$.time.f fVar) {
        return (v) super.l(fVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (v) super.l(localDate);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b l(j$.time.temporal.n nVar) {
        return (v) super.l(nVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final InterfaceC1893b R(j$.time.temporal.p pVar) {
        return (v) super.R(pVar);
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b I(long j) {
        return Z(this.f33230a.f0(j));
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b F(long j) {
        return Z(this.f33230a.plusMonths(j));
    }

    @Override // j$.time.chrono.AbstractC1895d
    public final InterfaceC1893b z(long j) {
        return Z(this.f33230a.d0(j));
    }

    public final v P(long j, j$.time.temporal.b bVar) {
        return (v) super.b(j, (j$.time.temporal.s) bVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final InterfaceC1893b b(long j, j$.time.temporal.s sVar) {
        return (v) super.b(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.temporal.m
    public final j$.time.temporal.m b(long j, j$.time.temporal.s sVar) {
        return (v) super.b(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final InterfaceC1893b c(long j, j$.time.temporal.s sVar) {
        return (v) super.c(j, sVar);
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return (v) super.c(j, sVar);
    }

    public final v Z(LocalDate localDate) {
        return localDate.equals(this.f33230a) ? this : new v(localDate);
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final long K() {
        return this.f33230a.K();
    }

    @Override // j$.time.chrono.AbstractC1895d, j$.time.chrono.InterfaceC1893b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return this.f33230a.equals(((v) obj).f33230a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C((byte) 4, this);
    }
}
