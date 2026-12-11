package androidx.compose.material3;

import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.Chronology;
import j$.time.format.DateTimeFormatter;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.DateTimeParseException;
import j$.time.format.FormatStyle;
import j$.time.format.TextStyle;
import j$.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N extends M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ZoneId f9945d = ZoneId.of("UTC");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9946b;
    public final ArrayList c;

    public N(Locale locale) {
        this.f9946b = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        DayOfWeek[] dayOfWeekArrValues = DayOfWeek.values();
        ArrayList arrayList = new ArrayList(dayOfWeekArrValues.length);
        for (DayOfWeek dayOfWeek : dayOfWeekArrValues) {
            arrayList.add(new Pair(dayOfWeek.getDisplayName(TextStyle.FULL, locale), dayOfWeek.getDisplayName(TextStyle.NARROW, locale)));
        }
        this.c = arrayList;
    }

    @Override // androidx.compose.material3.M
    public final String a(long j, String str, Locale locale) {
        return AbstractC0581j.I(j, str, locale, this.f9936a);
    }

    @Override // androidx.compose.material3.M
    public final L b(long j) {
        LocalDate localDateM = Instant.ofEpochMilli(j).atZone(f9945d).m();
        return new L(localDateM.getYear(), localDateM.getMonthValue(), localDateM.getDayOfMonth(), ((long) 1000) * localDateM.atStartOfDay().toEpochSecond(ZoneOffset.UTC));
    }

    @Override // androidx.compose.material3.M
    public final C0644w0 c(Locale locale) {
        return AbstractC0581j.E(DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale), locale));
    }

    @Override // androidx.compose.material3.M
    public final int d() {
        return this.f9946b;
    }

    @Override // androidx.compose.material3.M
    public final O e(int i3, int i10) {
        return l(LocalDate.of(i3, i10, 1));
    }

    @Override // androidx.compose.material3.M
    public final O f(long j) {
        return l(Instant.ofEpochMilli(j).atZone(f9945d).withDayOfMonth(1).m());
    }

    @Override // androidx.compose.material3.M
    public final O g(L l3) {
        return l(LocalDate.of(l3.f9930a, l3.f9931b, 1));
    }

    @Override // androidx.compose.material3.M
    public final L h() {
        LocalDate localDateNow = LocalDate.now();
        return new L(localDateNow.getYear(), localDateNow.getMonthValue(), localDateNow.getDayOfMonth(), localDateNow.L(LocalTime.MIDNIGHT).E(f9945d).toInstant().toEpochMilli());
    }

    @Override // androidx.compose.material3.M
    public final List i() {
        return this.c;
    }

    @Override // androidx.compose.material3.M
    public final L j(String str, String str2) {
        try {
            LocalDate localDate = LocalDate.parse(str, DateTimeFormatter.ofPattern(str2));
            return new L(localDate.getYear(), localDate.getMonth().getValue(), localDate.getDayOfMonth(), localDate.L(LocalTime.MIDNIGHT).E(f9945d).toInstant().toEpochMilli());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    @Override // androidx.compose.material3.M
    public final O k(O o3, int i3) {
        return i3 <= 0 ? o3 : l(Instant.ofEpochMilli(o3.f9953e).atZone(f9945d).m().plusMonths(i3));
    }

    public final O l(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.f9946b;
        if (value < 0) {
            value += 7;
        }
        return new O(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), value, localDate.L(LocalTime.MIDNIGHT).E(f9945d).toInstant().toEpochMilli());
    }

    public final String toString() {
        return "CalendarModel";
    }
}
