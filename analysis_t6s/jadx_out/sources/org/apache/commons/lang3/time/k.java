package org.apache.commons.lang3.time;

import j$.util.DesugarTimeZone;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f36475b;
    public final HashMap c = new HashMap();

    public k(Locale locale) {
        int i3 = org.apache.commons.lang3.e.f36432a;
        this.f36475b = locale != null ? locale : Locale.getDefault();
        StringBuilder sbW = androidx.compose.foundation.text.o.w("((?iu)[+-]\\d{4}|GMT[+-]\\d{1,2}:\\d{2}");
        TreeSet<String> treeSet = new TreeSet(FastDateParser.LONGER_FIRST_LOWERCASE);
        for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
            String str = strArr[0];
            if (!str.equalsIgnoreCase("GMT")) {
                TimeZone timeZone = DesugarTimeZone.getTimeZone(str);
                j jVar = new j(timeZone, false);
                j jVar2 = jVar;
                for (int i10 = 1; i10 < strArr.length; i10++) {
                    if (i10 == 3) {
                        jVar2 = new j(timeZone, true);
                    } else if (i10 == 5) {
                        jVar2 = jVar;
                    }
                    String str2 = strArr[i10];
                    if (str2 != null) {
                        String lowerCase = str2.toLowerCase(locale);
                        if (treeSet.add(lowerCase)) {
                            this.c.put(lowerCase, jVar2);
                        }
                    }
                }
            }
        }
        for (String str3 : treeSet) {
            sbW.append('|');
            FastDateParser.simpleQuote(sbW, str3);
        }
        sbW.append(")");
        this.f36470a = Pattern.compile(sbW.toString());
    }

    @Override // org.apache.commons.lang3.time.g
    public final void c(Calendar calendar, String str) {
        TimeZone timeZoneA = y.a(str);
        if (timeZoneA != null) {
            calendar.setTimeZone(timeZoneA);
            return;
        }
        String lowerCase = str.toLowerCase(this.f36475b);
        HashMap map = this.c;
        j jVar = (j) map.get(lowerCase);
        if (jVar == null) {
            jVar = (j) map.get(lowerCase + '.');
        }
        calendar.set(16, jVar.f36474b);
        calendar.set(15, jVar.f36473a.getRawOffset());
    }

    @Override // org.apache.commons.lang3.time.g
    public final String toString() {
        return "TimeZoneStrategy [locale=" + this.f36475b + ", tzNames=" + this.c + ", pattern=" + this.f36470a + "]";
    }
}
