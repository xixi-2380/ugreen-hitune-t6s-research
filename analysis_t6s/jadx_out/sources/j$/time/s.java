package j$.time;

import com.baidu.location.LocationClientOption;
import j$.time.chrono.Chronology;
import j$.time.format.B;
import j$.time.format.C;
import j$.time.format.DateTimeFormatterBuilder;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33358b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s sVar = (s) obj;
        int i3 = this.f33357a - sVar.f33357a;
        return i3 == 0 ? this.f33358b - sVar.f33358b : i3;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.n(j$.time.temporal.a.YEAR, 4, 10, C.EXCEEDS_PAD);
        dateTimeFormatterBuilder.d(Soundex.SILENT_MARKER);
        dateTimeFormatterBuilder.m(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        dateTimeFormatterBuilder.r(Locale.getDefault(), B.SMART, null);
    }

    public s(int i3, int i10) {
        this.f33357a = i3;
        this.f33358b = i10;
    }

    public final s P(int i3, int i10) {
        return (this.f33357a == i3 && this.f33358b == i10) ? this : new s(i3, i10);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.MONTH_OF_YEAR || qVar == j$.time.temporal.a.PROLEPTIC_MONTH || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.f(1L, this.f33357a <= 0 ? 1000000000L : 999999999L);
        }
        return super.k(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        return k(qVar).a(j(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        int i3;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.P(this);
        }
        int i10 = r.f33355a[((j$.time.temporal.a) qVar).ordinal()];
        if (i10 == 1) {
            i3 = this.f33358b;
        } else {
            if (i10 == 2) {
                return r();
            }
            if (i10 == 3) {
                int i11 = this.f33357a;
                if (i11 < 1) {
                    i11 = 1 - i11;
                }
                return i11;
            }
            if (i10 != 4) {
                if (i10 == 5) {
                    return this.f33357a < 1 ? 0 : 1;
                }
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
            }
            i3 = this.f33357a;
        }
        return i3;
    }

    public final long r() {
        return ((((long) this.f33357a) * 12) + ((long) this.f33358b)) - 1;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(LocalDate localDate) {
        return (s) localDate.f(this);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final s a(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (s) qVar.W(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.Y(j);
        int i3 = r.f33355a[aVar.ordinal()];
        if (i3 == 1) {
            int i10 = (int) j;
            j$.time.temporal.a.MONTH_OF_YEAR.Y(i10);
            return P(this.f33357a, i10);
        }
        if (i3 == 2) {
            return F(j - r());
        }
        if (i3 == 3) {
            if (this.f33357a < 1) {
                j = 1 - j;
            }
            int i11 = (int) j;
            j$.time.temporal.a.YEAR.Y(i11);
            return P(i11, this.f33358b);
        }
        if (i3 == 4) {
            int i12 = (int) j;
            j$.time.temporal.a.YEAR.Y(i12);
            return P(i12, this.f33358b);
        }
        if (i3 != 5) {
            throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
        }
        if (j(j$.time.temporal.a.ERA) == j) {
            return this;
        }
        int i13 = 1 - this.f33357a;
        j$.time.temporal.a.YEAR.Y(i13);
        return P(i13, this.f33358b);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final s b(long j, j$.time.temporal.s sVar) {
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (s) sVar.r(this, j);
        }
        switch (r.f33356b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return F(j);
            case 2:
                return I(j);
            case 3:
                return I(Math.multiplyExact(j, 10));
            case 4:
                return I(Math.multiplyExact(j, 100));
            case 5:
                return I(Math.multiplyExact(j, 1000));
            case 6:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j), aVar);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + sVar);
        }
    }

    public final s I(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return P(aVar.f33369b.a(((long) this.f33357a) + j, aVar), this.f33358b);
    }

    public final s F(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.f33357a) * 12) + ((long) (this.f33358b - 1)) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        long j3 = 12;
        return P(aVar.f33369b.a(Math.floorDiv(j2, j3), aVar), ((int) Math.floorMod(j2, j3)) + 1);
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
            return j$.time.temporal.b.MONTHS;
        }
        return super.d(fVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        if (!Chronology.q(mVar).equals(j$.time.chrono.q.f33224d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        return mVar.a(r(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f33357a == sVar.f33357a && this.f33358b == sVar.f33358b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f33357a ^ (this.f33358b << 27);
    }

    public final String toString() {
        int iAbs = Math.abs(this.f33357a);
        StringBuilder sb2 = new StringBuilder(9);
        if (iAbs < 1000) {
            int i3 = this.f33357a;
            if (i3 < 0) {
                sb2.append(i3 - 10000);
                sb2.deleteCharAt(1);
            } else {
                sb2.append(i3 + LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                sb2.deleteCharAt(0);
            }
        } else {
            sb2.append(this.f33357a);
        }
        sb2.append(this.f33358b < 10 ? "-0" : "-");
        sb2.append(this.f33358b);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
