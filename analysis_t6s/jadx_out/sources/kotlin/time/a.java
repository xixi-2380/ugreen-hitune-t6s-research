package kotlin.time;

import kotlin.jvm.internal.h;
import kotlin.text.q;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f35030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f35031b;
    public static final /* synthetic */ int c = 0;

    static {
        int i3 = b.f35032a;
        f35030a = e.b(4611686018427387903L);
        f35031b = e.b(-4611686018427387903L);
    }

    public static final long a(long j, long j2) {
        long j3 = 1000000;
        long j9 = j2 / j3;
        long j10 = j + j9;
        if (-4611686018426L > j10 || j10 >= 4611686018427L) {
            return e.b(p000a.a.r(j10, -4611686018427387903L, 4611686018427387903L));
        }
        long j11 = ((j10 * j3) + (j2 - (j9 * j3))) << 1;
        int i3 = b.f35032a;
        return j11;
    }

    public static final void b(StringBuilder sb2, int i3, int i10, int i11, String str) {
        sb2.append(i3);
        if (i10 != 0) {
            sb2.append('.');
            String strR0 = q.R0(i11, String.valueOf(i10));
            int i12 = -1;
            int length = strR0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i13 = length - 1;
                    if (strR0.charAt(length) != '0') {
                        i12 = length;
                        break;
                    } else if (i13 < 0) {
                        break;
                    } else {
                        length = i13;
                    }
                }
            }
            int i14 = i12 + 1;
            if (i14 < 3) {
                sb2.append((CharSequence) strR0, 0, i14);
            } else {
                sb2.append((CharSequence) strR0, 0, ((i12 + 3) / 3) * 3);
            }
        }
        sb2.append(str);
    }

    public static final long c(long j) {
        return ((((int) j) & 1) != 1 || e(j)) ? g(j, DurationUnit.MILLISECONDS) : j >> 1;
    }

    public static final int d(long j) {
        if (e(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % ((long) 1000)) * ((long) 1000000) : (j >> 1) % ((long) 1000000000));
    }

    public static final boolean e(long j) {
        return j == f35030a || j == f35031b;
    }

    public static final long f(long j, long j2) {
        if (e(j)) {
            if (!e(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (e(j2)) {
            return j2;
        }
        int i3 = ((int) j) & 1;
        if (i3 != (((int) j2) & 1)) {
            return i3 == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        if (i3 == 0) {
            if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
                return e.b(j3 / ((long) 1000000));
            }
            long j9 = j3 << 1;
            int i10 = b.f35032a;
            return j9;
        }
        if (-4611686018426L > j3 || j3 >= 4611686018427L) {
            return e.b(p000a.a.r(j3, -4611686018427387903L, 4611686018427387903L));
        }
        long j10 = (j3 * ((long) 1000000)) << 1;
        int i11 = b.f35032a;
        return j10;
    }

    public static final long g(long j, DurationUnit unit) {
        h.g(unit, "unit");
        if (j == f35030a) {
            return Long.MAX_VALUE;
        }
        if (j == f35031b) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        DurationUnit sourceUnit = (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        h.g(sourceUnit, "sourceUnit");
        return unit.getTimeUnit().convert(j2, sourceUnit.getTimeUnit());
    }

    public static String h(long j) {
        long j2 = j;
        if (j2 == 0) {
            return "0s";
        }
        if (j2 == f35030a) {
            return "Infinity";
        }
        if (j2 == f35031b) {
            return "-Infinity";
        }
        int i3 = 0;
        boolean z10 = j2 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append(Soundex.SILENT_MARKER);
        }
        if (j2 < 0) {
            j2 = ((long) (((int) j2) & 1)) + ((-(j2 >> 1)) << 1);
            int i10 = b.f35032a;
        }
        long jG = g(j2, DurationUnit.DAYS);
        int iG = e(j2) ? 0 : (int) (g(j2, DurationUnit.HOURS) % ((long) 24));
        int iG2 = e(j2) ? 0 : (int) (g(j2, DurationUnit.MINUTES) % ((long) 60));
        int iG3 = e(j2) ? 0 : (int) (g(j2, DurationUnit.SECONDS) % ((long) 60));
        int iD = d(j2);
        boolean z11 = jG != 0;
        boolean z12 = iG != 0;
        boolean z13 = iG2 != 0;
        boolean z14 = (iG3 == 0 && iD == 0) ? false : true;
        if (z11) {
            sb2.append(jG);
            sb2.append('d');
            i3 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i11 = i3 + 1;
            if (i3 > 0) {
                sb2.append(' ');
            }
            sb2.append(iG);
            sb2.append('h');
            i3 = i11;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i12 = i3 + 1;
            if (i3 > 0) {
                sb2.append(' ');
            }
            sb2.append(iG2);
            sb2.append('m');
            i3 = i12;
        }
        if (z14) {
            int i13 = i3 + 1;
            if (i3 > 0) {
                sb2.append(' ');
            }
            if (iG3 != 0 || z11 || z12 || z13) {
                b(sb2, iG3, iD, 9, "s");
            } else if (iD >= 1000000) {
                b(sb2, iD / 1000000, iD % 1000000, 6, "ms");
            } else if (iD >= 1000) {
                b(sb2, iD / 1000, iD % 1000, 3, "us");
            } else {
                sb2.append(iD);
                sb2.append("ns");
            }
            i3 = i13;
        }
        if (z10 && i3 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }
}
