package j$.time.zone;

import com.realsil.sdk.bbpro.params.Mmi;
import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.Month;
import j$.time.ZoneOffset;
import j$.time.chrono.q;
import j$.time.temporal.o;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f33420i = new long[0];
    public static final e[] j = new e[0];
    public static final LocalDateTime[] k = new LocalDateTime[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b[] f33421l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f33422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneOffset[] f33423b;
    public final long[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalDateTime[] f33424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ZoneOffset[] f33425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f33426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeZone f33427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient ConcurrentMap f33428h = new ConcurrentHashMap();

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.f33408b;
        if (bVar.r()) {
            if (localDateTime.F(localDateTime2)) {
                return bVar.c;
            }
            if (!localDateTime.F(bVar.f33408b.W(bVar.f33409d.f33182b - bVar.c.f33182b))) {
                return bVar.f33409d;
            }
        } else {
            if (!localDateTime.F(localDateTime2)) {
                return bVar.f33409d;
            }
            if (localDateTime.F(bVar.f33408b.W(bVar.f33409d.f33182b - bVar.c.f33182b))) {
                return bVar.c;
            }
        }
        return bVar;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        this.f33422a = jArr;
        this.f33423b = zoneOffsetArr;
        this.c = jArr2;
        this.f33425e = zoneOffsetArr2;
        this.f33426f = eVarArr;
        if (jArr2.length == 0) {
            this.f33424d = k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 < jArr2.length) {
                int i10 = i3 + 1;
                b bVar = new b(jArr2[i3], zoneOffsetArr2[i3], zoneOffsetArr2[i10]);
                if (bVar.r()) {
                    arrayList.add(bVar.f33408b);
                    arrayList.add(bVar.f33408b.W(bVar.f33409d.f33182b - bVar.c.f33182b));
                } else {
                    arrayList.add(bVar.f33408b.W(bVar.f33409d.f33182b - bVar.c.f33182b));
                    arrayList.add(bVar.f33408b);
                }
                i3 = i10;
            }
            this.f33424d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.f33427g = null;
    }

    public f(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.f33423b = zoneOffsetArr;
        long[] jArr = f33420i;
        this.f33422a = jArr;
        this.c = jArr;
        this.f33424d = k;
        this.f33425e = zoneOffsetArr;
        this.f33426f = j;
        this.f33427g = null;
    }

    public f(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {i(timeZone.getRawOffset())};
        this.f33423b = zoneOffsetArr;
        long[] jArr = f33420i;
        this.f33422a = jArr;
        this.c = jArr;
        this.f33424d = k;
        this.f33425e = zoneOffsetArr;
        this.f33426f = j;
        this.f33427g = timeZone;
    }

    public static ZoneOffset i(int i3) {
        return ZoneOffset.b0(i3 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.f33427g != null ? Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS : (byte) 1, this);
    }

    public static int c(long j2, ZoneOffset zoneOffset) {
        return LocalDate.a0(Math.floorDiv(j2 + ((long) zoneOffset.f33182b), 86400)).getYear();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    public final boolean h() {
        int iBinarySearch;
        b bVar;
        TimeZone timeZone = this.f33427g;
        if (timeZone != null) {
            if (timeZone.useDaylightTime() || this.f33427g.getDSTSavings() != 0) {
                return false;
            }
            Instant instant = Instant.c;
            j$.time.a.f33185b.getClass();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
            b bVar2 = null;
            if (this.f33427g != null) {
                long j2 = instantOfEpochMilli.f33153a;
                if (instantOfEpochMilli.f33154b > 0 && j2 < Long.MAX_VALUE) {
                    j2++;
                }
                int iC = c(j2, d(instantOfEpochMilli));
                b[] bVarArrB = b(iC);
                int length = bVarArrB.length - 1;
                while (true) {
                    if (length >= 0) {
                        bVar = bVarArrB[length];
                        if (j2 > bVar.f33407a) {
                            break;
                        }
                        length--;
                    } else if (iC > 1800) {
                        b[] bVarArrB2 = b(iC - 1);
                        int length2 = bVarArrB2.length - 1;
                        while (true) {
                            if (length2 < 0) {
                                j$.time.a.f33185b.getClass();
                                int offset = this.f33427g.getOffset((j2 - 1) * 1000);
                                long jK = LocalDate.of(1800, 1, 1).K() * 86400;
                                for (long jMin = Math.min(j2 - 31104000, (System.currentTimeMillis() / 1000) + 31968000); jK <= jMin; jMin -= 7776000) {
                                    int offset2 = this.f33427g.getOffset(jMin * 1000);
                                    if (offset != offset2) {
                                        int iC2 = c(jMin, i(offset2));
                                        b[] bVarArrB3 = b(iC2 + 1);
                                        for (int length3 = bVarArrB3.length - 1; length3 >= 0; length3--) {
                                            bVar2 = bVarArrB3[length3];
                                            if (j2 > bVar2.f33407a) {
                                                break;
                                            }
                                        }
                                        b[] bVarArrB4 = b(iC2);
                                        bVar2 = bVarArrB4[bVarArrB4.length - 1];
                                        break;
                                    }
                                }
                                break;
                            }
                            bVar = bVarArrB2[length2];
                            if (j2 > bVar.f33407a) {
                                break;
                            }
                            length2--;
                        }
                    }
                }
                bVar2 = bVar;
            } else {
                long[] jArr = this.c;
                if (jArr.length != 0) {
                    long j3 = instantOfEpochMilli.f33153a;
                    if (instantOfEpochMilli.f33154b > 0 && j3 < Long.MAX_VALUE) {
                        j3++;
                    }
                    long j9 = jArr[jArr.length - 1];
                    if (this.f33426f.length <= 0 || j3 <= j9) {
                        iBinarySearch = Arrays.binarySearch(this.c, j3);
                        if (iBinarySearch < 0) {
                            iBinarySearch = (-iBinarySearch) - 1;
                        }
                        if (iBinarySearch > 0) {
                            int i3 = iBinarySearch - 1;
                            long j10 = this.c[i3];
                            ZoneOffset[] zoneOffsetArr = this.f33425e;
                            bVar2 = new b(j10, zoneOffsetArr[i3], zoneOffsetArr[iBinarySearch]);
                        }
                    } else {
                        ZoneOffset[] zoneOffsetArr2 = this.f33425e;
                        ZoneOffset zoneOffset = zoneOffsetArr2[zoneOffsetArr2.length - 1];
                        int iC3 = c(j3, zoneOffset);
                        b[] bVarArrB5 = b(iC3);
                        for (int length4 = bVarArrB5.length - 1; length4 >= 0; length4--) {
                            b bVar3 = bVarArrB5[length4];
                            if (j3 > bVar3.f33407a) {
                                bVar2 = bVar3;
                            }
                        }
                        int i10 = iC3 - 1;
                        if (i10 > c(j9, zoneOffset)) {
                            b[] bVarArrB6 = b(i10);
                            bVar2 = bVarArrB6[bVarArrB6.length - 1];
                        } else {
                            iBinarySearch = Arrays.binarySearch(this.c, j3);
                            if (iBinarySearch < 0) {
                                iBinarySearch = (-iBinarySearch) - 1;
                            }
                            if (iBinarySearch > 0) {
                                int i11 = iBinarySearch - 1;
                                long j11 = this.c[i11];
                                ZoneOffset[] zoneOffsetArr3 = this.f33425e;
                                bVar2 = new b(j11, zoneOffsetArr3[i11], zoneOffsetArr3[iBinarySearch]);
                            }
                        }
                    }
                }
            }
            if (bVar2 != null) {
                return false;
            }
        } else if (this.c.length != 0) {
            return false;
        }
        return true;
    }

    public final ZoneOffset d(Instant instant) {
        TimeZone timeZone = this.f33427g;
        if (timeZone != null) {
            return i(timeZone.getOffset(instant.toEpochMilli()));
        }
        long[] jArr = this.c;
        if (jArr.length == 0) {
            return this.f33423b[0];
        }
        long j2 = instant.f33153a;
        if (this.f33426f.length > 0 && j2 > jArr[jArr.length - 1]) {
            ZoneOffset[] zoneOffsetArr = this.f33425e;
            b[] bVarArrB = b(c(j2, zoneOffsetArr[zoneOffsetArr.length - 1]));
            b bVar = null;
            for (int i3 = 0; i3 < bVarArrB.length; i3++) {
                bVar = bVarArrB[i3];
                if (j2 < bVar.f33407a) {
                    return bVar.c;
                }
            }
            return bVar.f33409d;
        }
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.f33425e[iBinarySearch + 1];
    }

    public final List f(LocalDateTime localDateTime) {
        Object objE = e(localDateTime);
        if (!(objE instanceof b)) {
            return Collections.singletonList((ZoneOffset) objE);
        }
        b bVar = (b) objE;
        return bVar.r() ? Collections.EMPTY_LIST : j$.time.b.a(new Object[]{bVar.c, bVar.f33409d});
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        if (r8.r(r0) > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        if (r8.toLocalTime().d0() <= r0.toLocalTime().d0()) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(j$.time.LocalDateTime r8) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.zone.f.e(j$.time.LocalDateTime):java.lang.Object");
    }

    public final b[] b(int i3) {
        LocalDate localDateZ;
        b[] bVarArr = f33421l;
        Integer numValueOf = Integer.valueOf(i3);
        b[] bVarArr2 = (b[]) ((ConcurrentHashMap) this.f33428h).get(numValueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j2 = 1;
        int i10 = 0;
        int i11 = 1;
        if (this.f33427g != null) {
            if (i3 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.c;
            LocalDate localDateOf = LocalDate.of(i3 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.Y(0);
            long epochSecond = new LocalDateTime(localDateOf, LocalTime.f33163f[0]).toEpochSecond(this.f33423b[0]);
            long j3 = 1000;
            int offset = this.f33427g.getOffset(epochSecond * 1000);
            long j9 = 31968000 + epochSecond;
            while (epochSecond < j9) {
                long j10 = epochSecond + 7776000;
                long j11 = j3;
                if (offset != this.f33427g.getOffset(j10 * j11)) {
                    while (j10 - epochSecond > j2) {
                        long jFloorDiv = Math.floorDiv(j10 + epochSecond, 2L);
                        if (this.f33427g.getOffset(jFloorDiv * j11) == offset) {
                            epochSecond = jFloorDiv;
                        } else {
                            j10 = jFloorDiv;
                        }
                        j2 = 1;
                    }
                    if (this.f33427g.getOffset(epochSecond * j11) == offset) {
                        epochSecond = j10;
                    }
                    ZoneOffset zoneOffsetI = i(offset);
                    int offset2 = this.f33427g.getOffset(epochSecond * j11);
                    ZoneOffset zoneOffsetI2 = i(offset2);
                    if (c(epochSecond, zoneOffsetI2) == i3) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(epochSecond, zoneOffsetI, zoneOffsetI2);
                    }
                    offset = offset2;
                } else {
                    epochSecond = j10;
                }
                j3 = j11;
                j2 = 1;
            }
            if (1916 <= i3 && i3 < 2100) {
                ((ConcurrentHashMap) this.f33428h).putIfAbsent(numValueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f33426f;
        b[] bVarArr3 = new b[eVarArr.length];
        int i12 = 0;
        while (i12 < eVarArr.length) {
            e eVar = eVarArr[i12];
            byte b10 = eVar.f33413b;
            if (b10 < 0) {
                Month month = eVar.f33412a;
                long j12 = i3;
                int iZ = month.z(q.f33224d.X(j12)) + 1 + eVar.f33413b;
                LocalDate localDate = LocalDate.f33155d;
                j$.time.temporal.a.YEAR.Y(j12);
                j$.time.temporal.a.DAY_OF_MONTH.Y(iZ);
                localDateZ = LocalDate.z(i3, month.getValue(), iZ);
                DayOfWeek dayOfWeek = eVar.c;
                if (dayOfWeek != null) {
                    localDateZ = localDateZ.e(new o(dayOfWeek.getValue(), i11));
                }
            } else {
                Month month2 = eVar.f33412a;
                LocalDate localDate2 = LocalDate.f33155d;
                j$.time.temporal.a.YEAR.Y(i3);
                j$.time.temporal.a.DAY_OF_MONTH.Y(b10);
                localDateZ = LocalDate.z(i3, month2.getValue(), b10);
                DayOfWeek dayOfWeek2 = eVar.c;
                if (dayOfWeek2 != null) {
                    localDateZ = localDateZ.e(new o(dayOfWeek2.getValue(), i10));
                }
            }
            if (eVar.f33415e) {
                localDateZ = localDateZ.d0(1L);
            }
            LocalDateTime localDateTimeOf = LocalDateTime.of(localDateZ, eVar.f33414d);
            d dVar = eVar.f33416f;
            ZoneOffset zoneOffset = eVar.f33417g;
            ZoneOffset zoneOffset2 = eVar.f33418h;
            int i13 = c.f33410a[dVar.ordinal()];
            if (i13 == 1) {
                localDateTimeOf = localDateTimeOf.W(zoneOffset2.f33182b - ZoneOffset.UTC.f33182b);
            } else if (i13 == 2) {
                localDateTimeOf = localDateTimeOf.W(zoneOffset2.f33182b - zoneOffset.f33182b);
            }
            bVarArr3[i12] = new b(localDateTimeOf, eVar.f33418h, eVar.f33419i);
            i12++;
            i10 = 0;
        }
        if (i3 < 2100) {
            ((ConcurrentHashMap) this.f33428h).putIfAbsent(numValueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final boolean g(Instant instant) {
        ZoneOffset zoneOffsetI;
        TimeZone timeZone = this.f33427g;
        if (timeZone != null) {
            zoneOffsetI = i(timeZone.getRawOffset());
        } else if (this.c.length != 0) {
            int iBinarySearch = Arrays.binarySearch(this.f33422a, instant.f33153a);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            zoneOffsetI = this.f33423b[iBinarySearch + 1];
        } else {
            zoneOffsetI = this.f33423b[0];
        }
        return !zoneOffsetI.equals(d(instant));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f33427g, fVar.f33427g) && Arrays.equals(this.f33422a, fVar.f33422a) && Arrays.equals(this.f33423b, fVar.f33423b) && Arrays.equals(this.c, fVar.c) && Arrays.equals(this.f33425e, fVar.f33425e) && Arrays.equals(this.f33426f, fVar.f33426f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Objects.hashCode(this.f33427g) ^ Arrays.hashCode(this.f33422a)) ^ Arrays.hashCode(this.f33423b)) ^ Arrays.hashCode(this.c)) ^ Arrays.hashCode(this.f33425e)) ^ Arrays.hashCode(this.f33426f);
    }

    public final String toString() {
        TimeZone timeZone = this.f33427g;
        if (timeZone != null) {
            return "ZoneRules[timeZone=" + timeZone.getID() + "]";
        }
        ZoneOffset[] zoneOffsetArr = this.f33423b;
        return "ZoneRules[currentStandardOffset=" + zoneOffsetArr[zoneOffsetArr.length - 1] + "]";
    }
}
