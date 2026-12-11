package j$.time.temporal;

import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import j$.time.format.A;
import j$.time.format.B;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f33395f = u.f(1, 7);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f33396g = u.g(0, 4, 6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f33397h = u.g(0, 52, 54);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f33398i = u.g(1, 52, 53);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeekFields f33400b;
    public final s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f33401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f33402e;

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }

    public final InterfaceC1893b e(Chronology chronology, int i3, int i10, int i11) {
        InterfaceC1893b interfaceC1893bQ = chronology.Q(i3, 1, 1);
        int iH = h(1, b(interfaceC1893bQ));
        return interfaceC1893bQ.b(((Math.min(i10, a(iH, interfaceC1893bQ.U() + this.f33400b.f33364b) - 1) - 1) * 7) + (i11 - 1) + (-iH), (s) b.DAYS);
    }

    public v(String str, WeekFields weekFields, s sVar, s sVar2, u uVar) {
        this.f33399a = str;
        this.f33400b = weekFields;
        this.c = sVar;
        this.f33401d = sVar2;
        this.f33402e = uVar;
    }

    @Override // j$.time.temporal.q
    public final long P(TemporalAccessor temporalAccessor) {
        int iC;
        b bVar = b.WEEKS;
        s sVar = this.f33401d;
        if (sVar == bVar) {
            iC = b(temporalAccessor);
        } else if (sVar != b.MONTHS) {
            if (sVar != b.YEARS) {
                if (sVar == WeekFields.f33362h) {
                    iC = d(temporalAccessor);
                } else if (sVar == b.FOREVER) {
                    iC = c(temporalAccessor);
                } else {
                    throw new IllegalStateException("unreachable, rangeUnit: " + sVar + ", this: " + this);
                }
            } else {
                int iB = b(temporalAccessor);
                int iH = temporalAccessor.h(a.DAY_OF_YEAR);
                iC = a(h(iH, iB), iH);
            }
        } else {
            int iB2 = b(temporalAccessor);
            int iH2 = temporalAccessor.h(a.DAY_OF_MONTH);
            iC = a(h(iH2, iB2), iH2);
        }
        return iC;
    }

    public final int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.h(a.DAY_OF_WEEK) - this.f33400b.getFirstDayOfWeek().getValue(), 7) + 1;
    }

    public final int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int iH2 = temporalAccessor.h(aVar);
        int iH3 = h(iH2, iB);
        int iA = a(iH3, iH2);
        if (iA == 0) {
            return iH - 1;
        }
        return iA >= a(iH3, ((int) temporalAccessor.k(aVar).f33394d) + this.f33400b.f33364b) ? iH + 1 : iH;
    }

    public final int d(TemporalAccessor temporalAccessor) {
        int iA;
        int iB = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int iH = temporalAccessor.h(aVar);
        int iH2 = h(iH, iB);
        int iA2 = a(iH2, iH);
        if (iA2 == 0) {
            return d(Chronology.q(temporalAccessor).G(temporalAccessor).c(iH, (s) b.DAYS));
        }
        return (iA2 <= 50 || iA2 < (iA = a(iH2, ((int) temporalAccessor.k(aVar).f33394d) + this.f33400b.f33364b))) ? iA2 : (iA2 - iA) + 1;
    }

    public final int h(int i3, int i10) {
        int iFloorMod = Math.floorMod(i3 - i10, 7);
        return iFloorMod + 1 > this.f33400b.f33364b ? 7 - iFloorMod : -iFloorMod;
    }

    public static int a(int i3, int i10) {
        return ((i10 - 1) + (i3 + 7)) / 7;
    }

    @Override // j$.time.temporal.q
    public final m W(m mVar, long j) {
        int iA = this.f33402e.a(j, this);
        int iH = mVar.h(this);
        if (iA == iH) {
            return mVar;
        }
        if (this.f33401d != b.FOREVER) {
            return mVar.b(iA - iH, this.c);
        }
        WeekFields weekFields = this.f33400b;
        return e(Chronology.q(mVar), (int) j, mVar.h(weekFields.f33366e), mVar.h(weekFields.c));
    }

    @Override // j$.time.temporal.q
    public final TemporalAccessor F(Map map, A a2, B b10) {
        InterfaceC1893b interfaceC1893bB;
        InterfaceC1893b interfaceC1893bB2;
        InterfaceC1893b interfaceC1893bB3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        b bVar = b.WEEKS;
        u uVar = this.f33402e;
        WeekFields weekFields = this.f33400b;
        s sVar = this.f33401d;
        if (sVar == bVar) {
            long jFloorMod = Math.floorMod((uVar.a(jLongValue, this) - 1) + (weekFields.getFirstDayOfWeek().getValue() - 1), 7) + 1;
            map.remove(this);
            map.put(a.DAY_OF_WEEK, Long.valueOf(jFloorMod));
            return null;
        }
        a aVar = a.DAY_OF_WEEK;
        if (!map.containsKey(aVar)) {
            return null;
        }
        int iFloorMod = Math.floorMod(aVar.f33369b.a(((Long) map.get(aVar)).longValue(), aVar) - weekFields.getFirstDayOfWeek().getValue(), 7) + 1;
        Chronology chronologyQ = Chronology.q(a2);
        a aVar2 = a.YEAR;
        if (!map.containsKey(aVar2)) {
            if ((sVar != WeekFields.f33362h && sVar != b.FOREVER) || !map.containsKey(weekFields.f33367f) || !map.containsKey(weekFields.f33366e)) {
                return null;
            }
            v vVar = weekFields.f33367f;
            int iA = vVar.f33402e.a(((Long) map.get(vVar)).longValue(), weekFields.f33367f);
            if (b10 == B.LENIENT) {
                interfaceC1893bB = e(chronologyQ, iA, 1, iFloorMod).b(Math.subtractExact(((Long) map.get(weekFields.f33366e)).longValue(), 1L), (s) bVar);
            } else {
                v vVar2 = weekFields.f33366e;
                InterfaceC1893b interfaceC1893bE = e(chronologyQ, iA, vVar2.f33402e.a(((Long) map.get(vVar2)).longValue(), weekFields.f33366e), iFloorMod);
                if (b10 == B.STRICT && c(interfaceC1893bE) != iA) {
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different week-based-year");
                }
                interfaceC1893bB = interfaceC1893bE;
            }
            map.remove(this);
            map.remove(weekFields.f33367f);
            map.remove(weekFields.f33366e);
            map.remove(aVar);
            return interfaceC1893bB;
        }
        int iA2 = aVar2.f33369b.a(((Long) map.get(aVar2)).longValue(), aVar2);
        b bVar2 = b.MONTHS;
        if (sVar == bVar2) {
            a aVar3 = a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                long jLongValue2 = ((Long) map.get(aVar3)).longValue();
                long j = intExact;
                if (b10 == B.LENIENT) {
                    InterfaceC1893b interfaceC1893bB4 = chronologyQ.Q(iA2, 1, 1).b(Math.subtractExact(jLongValue2, 1L), (s) bVar2);
                    int iB = b(interfaceC1893bB4);
                    int iH = interfaceC1893bB4.h(a.DAY_OF_MONTH);
                    interfaceC1893bB3 = interfaceC1893bB4.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j, a(h(iH, iB), iH)), 7), iFloorMod - b(interfaceC1893bB4)), (s) b.DAYS);
                } else {
                    InterfaceC1893b interfaceC1893bQ = chronologyQ.Q(iA2, aVar3.f33369b.a(jLongValue2, aVar3), 1);
                    long jA = uVar.a(j, this);
                    int iB2 = b(interfaceC1893bQ);
                    int iH2 = interfaceC1893bQ.h(a.DAY_OF_MONTH);
                    InterfaceC1893b interfaceC1893bB5 = interfaceC1893bQ.b((((int) (jA - ((long) a(h(iH2, iB2), iH2)))) * 7) + (iFloorMod - b(interfaceC1893bQ)), (s) b.DAYS);
                    if (b10 == B.STRICT && interfaceC1893bB5.j(aVar3) != jLongValue2) {
                        throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                    }
                    interfaceC1893bB3 = interfaceC1893bB5;
                }
                map.remove(this);
                map.remove(aVar2);
                map.remove(aVar3);
                map.remove(aVar);
                return interfaceC1893bB3;
            }
        }
        if (sVar != b.YEARS) {
            return null;
        }
        long j2 = intExact;
        InterfaceC1893b interfaceC1893bQ2 = chronologyQ.Q(iA2, 1, 1);
        if (b10 == B.LENIENT) {
            int iB3 = b(interfaceC1893bQ2);
            int iH3 = interfaceC1893bQ2.h(a.DAY_OF_YEAR);
            interfaceC1893bB2 = interfaceC1893bQ2.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j2, a(h(iH3, iB3), iH3)), 7), iFloorMod - b(interfaceC1893bQ2)), (s) b.DAYS);
        } else {
            long jA2 = uVar.a(j2, this);
            int iB4 = b(interfaceC1893bQ2);
            int iH4 = interfaceC1893bQ2.h(a.DAY_OF_YEAR);
            InterfaceC1893b interfaceC1893bB6 = interfaceC1893bQ2.b((((int) (jA2 - ((long) a(h(iH4, iB4), iH4)))) * 7) + (iFloorMod - b(interfaceC1893bQ2)), (s) b.DAYS);
            if (b10 == B.STRICT && interfaceC1893bB6.j(aVar2) != iA2) {
                throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
            }
            interfaceC1893bB2 = interfaceC1893bB6;
        }
        map.remove(this);
        map.remove(aVar2);
        map.remove(aVar);
        return interfaceC1893bB2;
    }

    @Override // j$.time.temporal.q
    public final u I() {
        return this.f33402e;
    }

    @Override // j$.time.temporal.q
    public final boolean r(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.i(a.DAY_OF_WEEK)) {
            return false;
        }
        b bVar = b.WEEKS;
        s sVar = this.f33401d;
        if (sVar == bVar) {
            return true;
        }
        if (sVar == b.MONTHS) {
            return temporalAccessor.i(a.DAY_OF_MONTH);
        }
        if (sVar == b.YEARS) {
            return temporalAccessor.i(a.DAY_OF_YEAR);
        }
        if (sVar == WeekFields.f33362h) {
            return temporalAccessor.i(a.DAY_OF_YEAR);
        }
        if (sVar == b.FOREVER) {
            return temporalAccessor.i(a.YEAR);
        }
        return false;
    }

    @Override // j$.time.temporal.q
    public final u z(TemporalAccessor temporalAccessor) {
        b bVar = b.WEEKS;
        s sVar = this.f33401d;
        if (sVar == bVar) {
            return this.f33402e;
        }
        if (sVar == b.MONTHS) {
            return f(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (sVar == b.YEARS) {
            return f(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (sVar == WeekFields.f33362h) {
            return g(temporalAccessor);
        }
        if (sVar == b.FOREVER) {
            return a.YEAR.f33369b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + sVar + ", this: " + this);
    }

    public final u f(TemporalAccessor temporalAccessor, a aVar) {
        int iH = h(temporalAccessor.h(aVar), b(temporalAccessor));
        u uVarK = temporalAccessor.k(aVar);
        return u.f(a(iH, (int) uVarK.f33392a), a(iH, (int) uVarK.f33394d));
    }

    public final u g(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.i(aVar)) {
            return f33397h;
        }
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(aVar);
        int iH2 = h(iH, iB);
        int iA = a(iH2, iH);
        if (iA != 0) {
            int i3 = (int) temporalAccessor.k(aVar).f33394d;
            int iA2 = a(iH2, this.f33400b.f33364b + i3);
            if (iA >= iA2) {
                return g(Chronology.q(temporalAccessor).G(temporalAccessor).b((i3 - iH) + 8, (s) b.DAYS));
            }
            return u.f(1L, iA2 - 1);
        }
        return g(Chronology.q(temporalAccessor).G(temporalAccessor).c(iH + 7, (s) b.DAYS));
    }

    public final String toString() {
        return this.f33399a + "[" + this.f33400b.toString() + "]";
    }
}
