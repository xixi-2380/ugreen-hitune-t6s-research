package j$.time;

import j$.time.chrono.Chronology;
import j$.time.format.B;
import j$.time.format.C;
import j$.time.format.DateTimeFormatterBuilder;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f33353b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33354a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f33354a - ((q) obj).f33354a;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.n(j$.time.temporal.a.YEAR, 4, 10, C.EXCEEDS_PAD);
        dateTimeFormatterBuilder.r(Locale.getDefault(), B.SMART, null);
    }

    public static q r(int i3) {
        j$.time.temporal.a.YEAR.Y(i3);
        return new q(i3);
    }

    public q(int i3) {
        this.f33354a = i3;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.f(1L, this.f33354a <= 0 ? 1000000000L : 999999999L);
        }
        return super.k(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        return k(qVar).a(j(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.P(this);
        }
        int i3 = p.f33351a[((j$.time.temporal.a) qVar).ordinal()];
        if (i3 == 1) {
            int i10 = this.f33354a;
            if (i10 < 1) {
                i10 = 1 - i10;
            }
            return i10;
        }
        if (i3 == 2) {
            return this.f33354a;
        }
        if (i3 == 3) {
            return this.f33354a < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (q) localDate.f(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final q a(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (q) qVar.W(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.Y(j);
        int i3 = p.f33351a[aVar.ordinal()];
        if (i3 == 1) {
            if (this.f33354a < 1) {
                j = 1 - j;
            }
            return r((int) j);
        }
        if (i3 == 2) {
            return r((int) j);
        }
        if (i3 == 3) {
            return j(j$.time.temporal.a.ERA) == j ? this : r(1 - this.f33354a);
        }
        throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final q b(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (q) sVar.r(this, j);
        }
        int i3 = p.f33352b[((j$.time.temporal.b) sVar).ordinal()];
        if (i3 == 1) {
            return F(j);
        }
        if (i3 == 2) {
            return F(Math.multiplyExact(j, 10));
        }
        if (i3 == 3) {
            return F(Math.multiplyExact(j, 100));
        }
        if (i3 == 4) {
            return F(Math.multiplyExact(j, 1000));
        }
        if (i3 == 5) {
            j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
            return a(Math.addExact(j(aVar), j), aVar);
        }
        throw new j$.time.temporal.t("Unsupported unit: " + sVar);
    }

    public final q F(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return r(aVar.f33369b.a(((long) this.f33354a) + j, aVar));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, sVar).b(1L, sVar) : b(-j, sVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33387b) {
            return j$.time.chrono.q.f33224d;
        }
        if (fVar == j$.time.temporal.r.c) {
            return j$.time.temporal.b.YEARS;
        }
        return super.d(fVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        if (!Chronology.q(mVar).equals(j$.time.chrono.q.f33224d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        return mVar.a(this.f33354a, j$.time.temporal.a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f33354a == ((q) obj).f33354a;
    }

    public final int hashCode() {
        return this.f33354a;
    }

    public final String toString() {
        return Integer.toString(this.f33354a);
    }

    private Object writeReplace() {
        return new o((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
