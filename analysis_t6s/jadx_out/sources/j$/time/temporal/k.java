package j$.time.temporal;

import j$.time.chrono.Chronology;
import j$.time.format.A;
import j$.time.format.B;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum k implements q {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient String f33381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient u f33382b;
    public final transient long c;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    static {
        b bVar = b.NANOS;
    }

    k(String str, long j) {
        this.f33381a = str;
        this.f33382b = u.f((-365243219162L) + j, 365241780471L + j);
        this.c = j;
    }

    @Override // j$.time.temporal.q
    public final u I() {
        return this.f33382b;
    }

    @Override // j$.time.temporal.q
    public final m W(m mVar, long j) {
        if (!this.f33382b.e(j)) {
            throw new j$.time.c("Invalid value: " + this.f33381a + " " + j);
        }
        return mVar.a(Math.subtractExact(j, this.c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final boolean r(TemporalAccessor temporalAccessor) {
        return temporalAccessor.i(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final u z(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.i(a.EPOCH_DAY)) {
            return this.f33382b;
        }
        throw new j$.time.c("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.q
    public final long P(TemporalAccessor temporalAccessor) {
        return temporalAccessor.j(a.EPOCH_DAY) + this.c;
    }

    @Override // j$.time.temporal.q
    public final TemporalAccessor F(Map map, A a2, B b10) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        Chronology chronologyQ = Chronology.q(a2);
        B b11 = B.LENIENT;
        long j = this.c;
        if (b10 == b11) {
            return chronologyQ.o(Math.subtractExact(jLongValue, j));
        }
        this.f33382b.b(jLongValue, this);
        return chronologyQ.o(jLongValue - j);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f33381a;
    }
}
