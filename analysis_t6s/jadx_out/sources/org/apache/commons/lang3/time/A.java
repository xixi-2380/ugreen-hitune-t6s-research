package org.apache.commons.lang3.time;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f36461b = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f36462a = new ConcurrentHashMap(7);

    public final Format a(Integer num, Integer num2, TimeZone timeZone, Locale locale) {
        DateFormat dateInstance;
        int i3 = org.apache.commons.lang3.e.f36432a;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        Locale locale2 = locale != null ? locale : Locale.getDefault();
        z zVar = new z(num, num2, locale2);
        ConcurrentHashMap concurrentHashMap = f36461b;
        String pattern = (String) concurrentHashMap.get(zVar);
        if (pattern == null) {
            try {
                if (num == null) {
                    dateInstance = DateFormat.getTimeInstance(num2.intValue(), locale2);
                } else {
                    dateInstance = num2 == null ? DateFormat.getDateInstance(num.intValue(), locale2) : DateFormat.getDateTimeInstance(num.intValue(), num2.intValue(), locale2);
                }
                pattern = ((SimpleDateFormat) dateInstance).toPattern();
                String str = (String) concurrentHashMap.putIfAbsent(zVar, pattern);
                if (str != null) {
                    pattern = str;
                }
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException("No date time pattern for locale: " + locale2);
            }
        }
        return b(pattern, timeZone, locale);
    }

    public final Format b(String str, TimeZone timeZone, Locale locale) {
        org.apache.commons.lang3.b.a(str, "pattern", new Object[0]);
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        int i3 = org.apache.commons.lang3.e.f36432a;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        z zVar = new z(str, timeZone, locale);
        ConcurrentHashMap concurrentHashMap = this.f36462a;
        Format fastDateFormat = (Format) concurrentHashMap.get(zVar);
        if (fastDateFormat == null) {
            fastDateFormat = new FastDateFormat(str, timeZone, locale);
            Format format = (Format) concurrentHashMap.putIfAbsent(zVar, fastDateFormat);
            if (format != null) {
                return format;
            }
        }
        return fastDateFormat;
    }
}
