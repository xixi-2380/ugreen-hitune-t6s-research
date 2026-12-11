package androidx.compose.material3;

import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: renamed from: androidx.compose.material3.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0649x1 extends M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TimeZone f10545d = DesugarTimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10546b;
    public final List c;

    public C0649x1(Locale locale) {
        int firstDayOfWeek = (Calendar.getInstance(locale).getFirstDayOfWeek() + 6) % 7;
        this.f10546b = firstDayOfWeek != 0 ? firstDayOfWeek : 7;
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        String[] weekdays = new DateFormatSymbols(locale).getWeekdays();
        String[] shortWeekdays = new DateFormatSymbols(locale).getShortWeekdays();
        List listO0 = kotlin.collections.p.o0(weekdays, 2);
        int size = listO0.size();
        for (int i3 = 0; i3 < size; i3++) {
            listBuilderP.add(new Pair((String) listO0.get(i3), shortWeekdays[i3 + 2]));
        }
        listBuilderP.add(new Pair(weekdays[1], shortWeekdays[1]));
        this.c = listBuilderP.build();
    }

    @Override // androidx.compose.material3.M
    public final String a(long j, String str, Locale locale) {
        return AbstractC0581j.J(j, str, locale, this.f9936a);
    }

    @Override // androidx.compose.material3.M
    public final L b(long j) {
        Calendar calendar = Calendar.getInstance(f10545d);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return new L(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis());
    }

    @Override // androidx.compose.material3.M
    public final C0644w0 c(Locale locale) {
        DateFormat dateInstance = DateFormat.getDateInstance(3, locale);
        kotlin.jvm.internal.h.e(dateInstance, "null cannot be cast to non-null type java.text.SimpleDateFormat");
        return AbstractC0581j.E(((SimpleDateFormat) dateInstance).toPattern());
    }

    @Override // androidx.compose.material3.M
    public final int d() {
        return this.f10546b;
    }

    @Override // androidx.compose.material3.M
    public final O e(int i3, int i10) {
        Calendar calendar = Calendar.getInstance(f10545d);
        calendar.clear();
        calendar.set(1, i3);
        calendar.set(2, i10 - 1);
        calendar.set(5, 1);
        return l(calendar);
    }

    @Override // androidx.compose.material3.M
    public final O f(long j) {
        Calendar calendar = Calendar.getInstance(f10545d);
        calendar.setTimeInMillis(j);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return l(calendar);
    }

    @Override // androidx.compose.material3.M
    public final O g(L l3) {
        return e(l3.f9930a, l3.f9931b);
    }

    @Override // androidx.compose.material3.M
    public final L h() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return new L(calendar.get(1), calendar.get(2) + 1, calendar.get(5), ((long) (calendar.get(16) + calendar.get(15))) + calendar.getTimeInMillis());
    }

    @Override // androidx.compose.material3.M
    public final List i() {
        return this.c;
    }

    @Override // androidx.compose.material3.M
    public final L j(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
        TimeZone timeZone = f10545d;
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.setLenient(false);
        try {
            Date date = simpleDateFormat.parse(str);
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTime(date);
            return new L(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis());
        } catch (ParseException unused) {
            return null;
        }
    }

    @Override // androidx.compose.material3.M
    public final O k(O o3, int i3) {
        if (i3 <= 0) {
            return o3;
        }
        Calendar calendar = Calendar.getInstance(f10545d);
        calendar.setTimeInMillis(o3.f9953e);
        calendar.add(2, i3);
        return l(calendar);
    }

    public final O l(Calendar calendar) {
        int i3 = (calendar.get(7) + 6) % 7;
        int i10 = (i3 != 0 ? i3 : 7) - this.f10546b;
        if (i10 < 0) {
            i10 += 7;
        }
        return new O(calendar.get(1), calendar.get(2) + 1, calendar.getActualMaximum(5), i10, calendar.getTimeInMillis());
    }

    public final String toString() {
        return "LegacyCalendarModel";
    }
}
