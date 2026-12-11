package j$.time.format;

import com.baidu.location.LocationClientOption;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements e {
    @Override // j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        Long lA = wVar.a(j$.time.temporal.a.INSTANT_SECONDS);
        TemporalAccessor temporalAccessor = wVar.f33331a;
        j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
        Long lValueOf = temporalAccessor.i(aVar) ? Long.valueOf(temporalAccessor.j(aVar)) : null;
        int i3 = 0;
        if (lA == null) {
            return false;
        }
        long jLongValue = lA.longValue();
        int iA = aVar.f33369b.a(lValueOf != null ? lValueOf.longValue() : 0L, aVar);
        if (jLongValue >= -62167219200L) {
            long j = jLongValue - 253402300800L;
            long jFloorDiv = Math.floorDiv(j, 315569520000L) + 1;
            LocalDateTime localDateTimeI = LocalDateTime.I(Math.floorMod(j, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (jFloorDiv > 0) {
                sb2.append('+');
                sb2.append(jFloorDiv);
            }
            sb2.append(localDateTimeI);
            if (localDateTimeI.getSecond() == 0) {
                sb2.append(":00");
            }
        } else {
            long j2 = jLongValue + 62167219200L;
            long j3 = j2 / 315569520000L;
            long j9 = j2 % 315569520000L;
            LocalDateTime localDateTimeI2 = LocalDateTime.I(j9 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb2.length();
            sb2.append(localDateTimeI2);
            if (localDateTimeI2.getSecond() == 0) {
                sb2.append(":00");
            }
            if (j3 < 0) {
                if (localDateTimeI2.getYear() == -10000) {
                    sb2.replace(length, length + 2, Long.toString(j3 - 1));
                } else if (j9 == 0) {
                    sb2.insert(length, j3);
                } else {
                    sb2.insert(length + 1, Math.abs(j3));
                }
            }
        }
        if (iA > 0) {
            sb2.append('.');
            int i10 = 100000000;
            while (true) {
                if (iA <= 0 && i3 % 3 == 0 && i3 >= -2) {
                    break;
                }
                int i11 = iA / i10;
                sb2.append((char) (i11 + 48));
                iA -= i11 * i10;
                i10 /= 10;
                i3++;
            }
        }
        sb2.append('Z');
        return true;
    }

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.a(DateTimeFormatter.f33256g);
        dateTimeFormatterBuilder.d('T');
        j$.time.temporal.a aVar = j$.time.temporal.a.HOUR_OF_DAY;
        dateTimeFormatterBuilder.m(aVar, 2);
        dateTimeFormatterBuilder.d(':');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MINUTE_OF_HOUR;
        dateTimeFormatterBuilder.m(aVar2, 2);
        dateTimeFormatterBuilder.d(':');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.SECOND_OF_MINUTE;
        dateTimeFormatterBuilder.m(aVar3, 2);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_SECOND;
        int i10 = 1;
        dateTimeFormatterBuilder.b(aVar4, 0, 9, true);
        dateTimeFormatterBuilder.d('Z');
        C1903d c1903d = dateTimeFormatterBuilder.r(Locale.getDefault(), B.SMART, null).f33260a;
        if (c1903d.f33284b) {
            c1903d = new C1903d(c1903d.f33283a, false);
        }
        u uVar2 = new u(uVar.f33324a);
        uVar2.f33325b = uVar.f33325b;
        uVar2.c = uVar.c;
        int iZ = c1903d.z(uVar2, charSequence, i3);
        if (iZ < 0) {
            return iZ;
        }
        long jLongValue = uVar2.d(j$.time.temporal.a.YEAR).longValue();
        int iIntValue = uVar2.d(j$.time.temporal.a.MONTH_OF_YEAR).intValue();
        int iIntValue2 = uVar2.d(j$.time.temporal.a.DAY_OF_MONTH).intValue();
        int iIntValue3 = uVar2.d(aVar).intValue();
        int iIntValue4 = uVar2.d(aVar2).intValue();
        Long lD = uVar2.d(aVar3);
        Long lD2 = uVar2.d(aVar4);
        int iIntValue5 = lD != null ? lD.intValue() : 0;
        int iIntValue6 = lD2 != null ? lD2.intValue() : 0;
        if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
            iIntValue3 = 0;
        } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
            uVar.c().f33243d = true;
            i10 = 0;
            iIntValue5 = 59;
        } else {
            i10 = 0;
        }
        int i11 = ((int) jLongValue) % LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL;
        try {
            LocalDateTime localDateTime = LocalDateTime.c;
            LocalDate localDateOf = LocalDate.of(i11, iIntValue, iIntValue2);
            LocalTime localTimeOf = LocalTime.of(iIntValue3, iIntValue4, iIntValue5, 0);
            return uVar.f(aVar4, iIntValue6, i3, uVar.f(j$.time.temporal.a.INSTANT_SECONDS, new LocalDateTime(localDateOf, localTimeOf).a0(localDateOf.d0(i10), localTimeOf).toEpochSecond(ZoneOffset.UTC) + Math.multiplyExact(jLongValue / OkHttpUtils.DEFAULT_MILLISECONDS, 315569520000L), i3, iZ));
        } catch (RuntimeException unused) {
            return ~i3;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
