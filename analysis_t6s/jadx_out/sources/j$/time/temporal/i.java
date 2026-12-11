package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
public enum i implements s {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33376a;

    static {
        Duration.z(31556952L, 0);
        Duration.z(7889238L, 0);
    }

    i(String str) {
        this.f33376a = str;
    }

    @Override // j$.time.temporal.s
    public final m r(m mVar, long j) {
        int i3 = c.f33372a[ordinal()];
        if (i3 == 1) {
            h hVar = j.c;
            return mVar.a(Math.addExact(mVar.h(hVar), j), hVar);
        }
        if (i3 == 2) {
            return mVar.b(j / 4, b.YEARS).b((j % 4) * 3, b.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f33376a;
    }
}
