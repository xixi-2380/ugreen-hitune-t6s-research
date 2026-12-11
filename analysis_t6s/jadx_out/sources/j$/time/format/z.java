package j$.time.format;

import j$.time.chrono.Chronology;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentMap f33335a = new ConcurrentHashMap(16, 0.75f, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f33336b = new x();
    public static final z c = new z();

    public String d(j$.time.temporal.q qVar, long j, TextStyle textStyle, Locale locale) {
        Object objA = a(qVar, locale);
        if (objA instanceof y) {
            return ((y) objA).a(j, textStyle);
        }
        return null;
    }

    public String c(Chronology chronology, j$.time.temporal.q qVar, long j, TextStyle textStyle, Locale locale) {
        if (chronology == j$.time.chrono.q.f33224d || !(qVar instanceof j$.time.temporal.a)) {
            return d(qVar, j, textStyle, locale);
        }
        return null;
    }

    public Iterator f(j$.time.temporal.q qVar, TextStyle textStyle, Locale locale) {
        List list;
        Object objA = a(qVar, locale);
        if (!(objA instanceof y) || (list = (List) ((HashMap) ((y) objA).f33334b).get(textStyle)) == null) {
            return null;
        }
        return list.iterator();
    }

    public Iterator e(Chronology chronology, j$.time.temporal.q qVar, TextStyle textStyle, Locale locale) {
        if (chronology == j$.time.chrono.q.f33224d || !(qVar instanceof j$.time.temporal.a)) {
            return f(qVar, textStyle, locale);
        }
        return null;
    }

    public static String b(String str) {
        return str.substring(0, Character.charCount(str.codePointAt(0)));
    }

    public static Object a(j$.time.temporal.q qVar, Locale locale) {
        Object yVar;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(qVar, locale);
        Object obj = ((ConcurrentHashMap) f33335a).get(simpleImmutableEntry);
        if (obj != null) {
            return obj;
        }
        HashMap map = new HashMap();
        int i3 = 0;
        if (qVar == j$.time.temporal.a.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            while (i3 < eras.length) {
                if (!eras[i3].isEmpty()) {
                    long j = i3;
                    map2.put(Long.valueOf(j), eras[i3]);
                    map3.put(Long.valueOf(j), b(eras[i3]));
                }
                i3++;
            }
            if (!map2.isEmpty()) {
                map.put(TextStyle.FULL, map2);
                map.put(TextStyle.SHORT, map2);
                map.put(TextStyle.NARROW, map3);
            }
            yVar = new y(map);
        } else if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            String[] months = dateFormatSymbols2.getMonths();
            for (int i10 = 0; i10 < months.length; i10++) {
                if (!months[i10].isEmpty()) {
                    long j2 = ((long) i10) + 1;
                    map4.put(Long.valueOf(j2), months[i10]);
                    map5.put(Long.valueOf(j2), b(months[i10]));
                }
            }
            if (!map4.isEmpty()) {
                map.put(TextStyle.FULL, map4);
                map.put(TextStyle.NARROW, map5);
            }
            HashMap map6 = new HashMap();
            String[] shortMonths = dateFormatSymbols2.getShortMonths();
            while (i3 < shortMonths.length) {
                if (!shortMonths[i3].isEmpty()) {
                    map6.put(Long.valueOf(((long) i3) + 1), shortMonths[i3]);
                }
                i3++;
            }
            if (!map6.isEmpty()) {
                map.put(TextStyle.SHORT, map6);
            }
            yVar = new y(map);
        } else if (qVar == j$.time.temporal.a.DAY_OF_WEEK) {
            DateFormatSymbols dateFormatSymbols3 = DateFormatSymbols.getInstance(locale);
            HashMap map7 = new HashMap();
            String[] weekdays = dateFormatSymbols3.getWeekdays();
            map7.put(1L, weekdays[2]);
            map7.put(2L, weekdays[3]);
            map7.put(3L, weekdays[4]);
            map7.put(4L, weekdays[5]);
            map7.put(5L, weekdays[6]);
            map7.put(6L, weekdays[7]);
            map7.put(7L, weekdays[1]);
            map.put(TextStyle.FULL, map7);
            HashMap map8 = new HashMap();
            map8.put(1L, b(weekdays[2]));
            map8.put(2L, b(weekdays[3]));
            map8.put(3L, b(weekdays[4]));
            map8.put(4L, b(weekdays[5]));
            map8.put(5L, b(weekdays[6]));
            map8.put(6L, b(weekdays[7]));
            map8.put(7L, b(weekdays[1]));
            map.put(TextStyle.NARROW, map8);
            HashMap map9 = new HashMap();
            String[] shortWeekdays = dateFormatSymbols3.getShortWeekdays();
            map9.put(1L, shortWeekdays[2]);
            map9.put(2L, shortWeekdays[3]);
            map9.put(3L, shortWeekdays[4]);
            map9.put(4L, shortWeekdays[5]);
            map9.put(5L, shortWeekdays[6]);
            map9.put(6L, shortWeekdays[7]);
            map9.put(7L, shortWeekdays[1]);
            map.put(TextStyle.SHORT, map9);
            yVar = new y(map);
        } else if (qVar == j$.time.temporal.a.AMPM_OF_DAY) {
            DateFormatSymbols dateFormatSymbols4 = DateFormatSymbols.getInstance(locale);
            HashMap map10 = new HashMap();
            HashMap map11 = new HashMap();
            String[] amPmStrings = dateFormatSymbols4.getAmPmStrings();
            while (i3 < amPmStrings.length) {
                if (!amPmStrings[i3].isEmpty()) {
                    long j3 = i3;
                    map10.put(Long.valueOf(j3), amPmStrings[i3]);
                    map11.put(Long.valueOf(j3), b(amPmStrings[i3]));
                }
                i3++;
            }
            if (!map10.isEmpty()) {
                map.put(TextStyle.FULL, map10);
                map.put(TextStyle.SHORT, map10);
                map.put(TextStyle.NARROW, map11);
            }
            yVar = new y(map);
        } else {
            yVar = "";
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f33335a;
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, yVar);
        return concurrentHashMap.get(simpleImmutableEntry);
    }
}
