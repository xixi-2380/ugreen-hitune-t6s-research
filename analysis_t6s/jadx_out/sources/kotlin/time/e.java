package kotlin.time;

import com.baidu.location.LocationClientOption;
import com.tencent.bugly.BuglyStrategy;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35034a = {1, 10, 100, 1000, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL, BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH, 1000000, 10000000, 100000000, 1000000000};

    public static final long a(long j, DurationUnit sourceUnit, DurationUnit targetUnit) {
        h.g(sourceUnit, "sourceUnit");
        h.g(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j, sourceUnit.getTimeUnit());
    }

    public static final long b(long j) {
        long j2 = (j << 1) + 1;
        int i3 = a.c;
        int i10 = b.f35032a;
        return j2;
    }

    public static final void c(StringBuilder sb2, StringBuilder sb3, int i3) {
        if (i3 < 10) {
            sb2.append('0');
        }
        sb3.append(i3);
    }

    public static final long d(int i3, DurationUnit unit) {
        h.g(unit, "unit");
        if (unit.compareTo(DurationUnit.SECONDS) > 0) {
            return e(i3, unit);
        }
        long jA = a(i3, unit, DurationUnit.NANOSECONDS) << 1;
        int i10 = a.c;
        int i11 = b.f35032a;
        return jA;
    }

    public static final long e(long j, DurationUnit unit) {
        h.g(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jA = a(4611686018426999999L, durationUnit, unit);
        if ((-jA) > j || j > jA) {
            DurationUnit targetUnit = DurationUnit.MILLISECONDS;
            h.g(targetUnit, "targetUnit");
            return b(p000a.a.r(targetUnit.getTimeUnit().convert(j, unit.getTimeUnit()), -4611686018427387903L, 4611686018427387903L));
        }
        long jA2 = a(j, unit, durationUnit) << 1;
        int i3 = a.c;
        int i10 = b.f35032a;
        return jA2;
    }
}
