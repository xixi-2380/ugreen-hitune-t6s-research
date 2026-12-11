package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
public enum b implements s {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33371a;

    static {
        Duration.I(1L);
        Duration.I(1000L);
        Duration.I(1000000L);
        Duration.z(1L, 0);
        Duration.z(60L, 0);
        Duration.z(3600L, 0);
        Duration.z(43200L, 0);
        Duration.z(86400L, 0);
        Duration.z(604800L, 0);
        Duration.z(2629746L, 0);
        Duration.z(31556952L, 0);
        Duration.z(315569520L, 0);
        Duration.z(3155695200L, 0);
        Duration.z(31556952000L, 0);
        Duration.z(31556952000000000L, 0);
        Duration.ofSeconds(Long.MAX_VALUE, 999999999L);
    }

    b(String str) {
        this.f33371a = str;
    }

    @Override // j$.time.temporal.s
    public final m r(m mVar, long j) {
        return mVar.b(j, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f33371a;
    }
}
