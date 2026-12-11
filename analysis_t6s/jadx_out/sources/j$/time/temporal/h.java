package j$.time.temporal;

import com.alibaba.fastjson.asm.Opcodes;
import com.realsil.sdk.dfu.DfuException;
import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.chrono.Chronology;
import j$.time.format.A;
import j$.time.format.B;
import java.util.Map;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements q {
    public static final h DAY_OF_QUARTER;
    public static final h QUARTER_OF_YEAR;
    public static final h WEEK_BASED_YEAR;
    public static final h WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f33373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ h[] f33374b;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f33374b.clone();
    }

    static {
        h hVar = new h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final u I() {
                return u.g(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.q
            public final boolean r(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.DAY_OF_YEAR) || !temporalAccessor.i(a.MONTH_OF_YEAR) || !temporalAccessor.i(a.YEAR)) {
                    return false;
                }
                h hVar2 = j.f33377a;
                return Chronology.q(temporalAccessor).equals(j$.time.chrono.q.f33224d);
            }

            @Override // j$.time.temporal.q
            public final u z(TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new t("Unsupported field: DayOfQuarter");
                }
                long j = temporalAccessor.j(h.QUARTER_OF_YEAR);
                if (j == 1) {
                    return j$.time.chrono.q.f33224d.X(temporalAccessor.j(a.YEAR)) ? u.f(1L, 91L) : u.f(1L, 90L);
                }
                if (j == 2) {
                    return u.f(1L, 91L);
                }
                if (j == 3 || j == 4) {
                    return u.f(1L, 92L);
                }
                return I();
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new t("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.h(a.DAY_OF_YEAR) - h.f33373a[((temporalAccessor.h(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.q.f33224d.X(temporalAccessor.j(a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.q
            public final m W(m mVar, long j) {
                long jP = P(mVar);
                I().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return mVar.a((j - jP) + mVar.j(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor F(Map map, A a2, B b10) {
                long jSubtractExact;
                LocalDate localDatePlusMonths;
                a aVar = a.YEAR;
                Long l3 = (Long) map.get(aVar);
                q qVar = h.QUARTER_OF_YEAR;
                Long l10 = (Long) map.get(qVar);
                if (l3 == null || l10 == null) {
                    return null;
                }
                int iA = aVar.f33369b.a(l3.longValue(), aVar);
                long jLongValue = ((Long) map.get(h.DAY_OF_QUARTER)).longValue();
                h hVar2 = j.f33377a;
                if (!Chronology.q(a2).equals(j$.time.chrono.q.f33224d)) {
                    throw new j$.time.c("Resolve requires IsoChronology");
                }
                if (b10 == B.LENIENT) {
                    localDatePlusMonths = LocalDate.of(iA, 1, 1).plusMonths(Math.multiplyExact(Math.subtractExact(l10.longValue(), 1L), 3));
                    jSubtractExact = Math.subtractExact(jLongValue, 1L);
                } else {
                    LocalDate localDateOf = LocalDate.of(iA, ((qVar.I().a(l10.longValue(), qVar) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        if (b10 == B.STRICT) {
                            z(localDateOf).b(jLongValue, this);
                        } else {
                            I().b(jLongValue, this);
                        }
                    }
                    jSubtractExact = jLongValue - 1;
                    localDatePlusMonths = localDateOf;
                }
                map.remove(this);
                map.remove(aVar);
                map.remove(qVar);
                return localDatePlusMonths.d0(jSubtractExact);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = hVar;
        h hVar2 = new h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final u I() {
                return u.f(1L, 4L);
            }

            @Override // j$.time.temporal.q
            public final boolean r(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.MONTH_OF_YEAR)) {
                    return false;
                }
                h hVar3 = j.f33377a;
                return Chronology.q(temporalAccessor).equals(j$.time.chrono.q.f33224d);
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new t("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.j(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.q
            public final u z(TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new t("Unsupported field: QuarterOfYear");
                }
                return I();
            }

            @Override // j$.time.temporal.q
            public final m W(m mVar, long j) {
                long jP = P(mVar);
                I().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return mVar.a(((j - jP) * 3) + mVar.j(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = hVar2;
        h hVar3 = new h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final u I() {
                return u.g(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.q
            public final boolean r(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar4 = j.f33377a;
                return Chronology.q(temporalAccessor).equals(j$.time.chrono.q.f33224d);
            }

            @Override // j$.time.temporal.q
            public final u z(TemporalAccessor temporalAccessor) {
                if (r(temporalAccessor)) {
                    return h.b0(LocalDate.F(temporalAccessor));
                }
                throw new t("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new t("Unsupported field: WeekOfWeekBasedYear");
                }
                return h.Y(LocalDate.F(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final m W(m mVar, long j) {
                I().b(j, this);
                return mVar.b(Math.subtractExact(j, P(mVar)), b.WEEKS);
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor F(Map map, A a2, B b10) {
                LocalDate localDateA;
                long j;
                long j2;
                q qVar = h.WEEK_BASED_YEAR;
                Long l3 = (Long) map.get(qVar);
                a aVar = a.DAY_OF_WEEK;
                Long l10 = (Long) map.get(aVar);
                if (l3 == null || l10 == null) {
                    return null;
                }
                int iA = qVar.I().a(l3.longValue(), qVar);
                long jLongValue = ((Long) map.get(h.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                h hVar4 = j.f33377a;
                if (!Chronology.q(a2).equals(j$.time.chrono.q.f33224d)) {
                    throw new j$.time.c("Resolve requires IsoChronology");
                }
                LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                if (b10 == B.LENIENT) {
                    long jLongValue2 = l10.longValue();
                    if (jLongValue2 > 7) {
                        long j3 = jLongValue2 - 1;
                        j = 1;
                        localDateOf = localDateOf.e0(j3 / 7);
                        j2 = j3 % 7;
                    } else {
                        j = 1;
                        if (jLongValue2 < 1) {
                            localDateOf = localDateOf.e0(Math.subtractExact(jLongValue2, 7L) / 7);
                            j2 = (jLongValue2 + 6) % 7;
                        }
                        localDateA = localDateOf.e0(Math.subtractExact(jLongValue, j)).a(jLongValue2, aVar);
                    }
                    jLongValue2 = j2 + j;
                    localDateA = localDateOf.e0(Math.subtractExact(jLongValue, j)).a(jLongValue2, aVar);
                } else {
                    int iA2 = aVar.f33369b.a(l10.longValue(), aVar);
                    if (jLongValue < 1 || jLongValue > 52) {
                        if (b10 == B.STRICT) {
                            h.b0(localDateOf).b(jLongValue, this);
                        } else {
                            I().b(jLongValue, this);
                        }
                    }
                    localDateA = localDateOf.e0(jLongValue - 1).a(iA2, aVar);
                }
                map.remove(this);
                map.remove(qVar);
                map.remove(aVar);
                return localDateA;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        h hVar4 = new h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.q
            public final u I() {
                return a.YEAR.f33369b;
            }

            @Override // j$.time.temporal.q
            public final boolean r(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.EPOCH_DAY)) {
                    return false;
                }
                h hVar5 = j.f33377a;
                return Chronology.q(temporalAccessor).equals(j$.time.chrono.q.f33224d);
            }

            @Override // j$.time.temporal.q
            public final long P(TemporalAccessor temporalAccessor) {
                if (r(temporalAccessor)) {
                    return h.Z(LocalDate.F(temporalAccessor));
                }
                throw new t("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final u z(TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new t("Unsupported field: WeekBasedYear");
                }
                return I();
            }

            @Override // j$.time.temporal.q
            public final m W(m mVar, long j) {
                if (!r(mVar)) {
                    throw new t("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.f33369b.a(j, h.WEEK_BASED_YEAR);
                LocalDate localDateF = LocalDate.F(mVar);
                a aVar = a.DAY_OF_WEEK;
                int iH = localDateF.h(aVar);
                int iY = h.Y(localDateF);
                if (iY == 53 && h.a0(iA) == 52) {
                    iY = 52;
                }
                LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                return mVar.l(localDateOf.d0(((iY - 1) * 7) + (iH - localDateOf.h(aVar))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = hVar4;
        f33374b = new h[]{hVar, hVar2, hVar3, hVar4};
        f33373a = new int[]{0, 90, Opcodes.PUTFIELD, 273, 0, 91, Opcodes.INVOKEVIRTUAL, DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR};
    }

    public static u b0(LocalDate localDate) {
        return u.f(1L, a0(Z(localDate)));
    }

    public static int a0(int i3) {
        LocalDate localDateOf = LocalDate.of(i3, 1, 1);
        if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.w()) ? 53 : 52;
        }
        return 53;
    }

    public static int Y(LocalDate localDate) {
        int iOrdinal = localDate.getDayOfWeek().ordinal();
        int iP = localDate.P() - 1;
        int i3 = (3 - iOrdinal) + iP;
        int i10 = i3 - ((i3 / 7) * 7);
        int i11 = i10 - 3;
        if (i11 < -3) {
            i11 = i10 + 4;
        }
        if (iP >= i11) {
            int i12 = ((iP - i11) / 7) + 1;
            if (i12 != 53 || i11 == -3 || (i11 == -2 && localDate.w())) {
                return i12;
            }
            return 1;
        }
        if (localDate.P() != 180) {
            localDate = LocalDate.b0(localDate.f33157a, Opcodes.GETFIELD);
        }
        return (int) b0(localDate.f0(-1L)).f33394d;
    }

    public static int Z(LocalDate localDate) {
        int year = localDate.getYear();
        int iP = localDate.P();
        if (iP <= 3) {
            return iP - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (iP >= 363) {
            return ((iP - 363) - (localDate.w() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }
}
