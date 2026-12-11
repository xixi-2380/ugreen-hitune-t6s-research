package org.apache.commons.lang3.time;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FastDateFormat extends Format {
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static final A cache = new C2160a();
    private static final long serialVersionUID = 2;
    private final FastDateParser parser;
    private final FastDatePrinter printer;

    public FastDateFormat(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    public static FastDateFormat getDateInstance(int i3) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), null, null, null);
    }

    public static FastDateFormat getDateTimeInstance(int i3, int i10) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), Integer.valueOf(i10), null, null);
    }

    public static FastDateFormat getInstance() {
        A a2 = cache;
        a2.getClass();
        return (FastDateFormat) a2.a(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }

    public static FastDateFormat getTimeInstance(int i3) {
        return (FastDateFormat) cache.a(null, Integer.valueOf(i3), null, null);
    }

    @Deprecated
    public StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        return this.printer.applyRules(calendar, stringBuffer);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FastDateFormat) {
            return this.printer.equals(((FastDateFormat) obj).printer);
        }
        return false;
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        stringBuffer.append(this.printer.format(obj));
        return stringBuffer;
    }

    public Locale getLocale() {
        return this.printer.getLocale();
    }

    public int getMaxLengthEstimate() {
        return this.printer.getMaxLengthEstimate();
    }

    public String getPattern() {
        return this.printer.getPattern();
    }

    public TimeZone getTimeZone() {
        return this.printer.getTimeZone();
    }

    public int hashCode() {
        return this.printer.hashCode();
    }

    public Date parse(String str) throws ParseException {
        return this.parser.parse(str);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return this.parser.parseObject(str, parsePosition);
    }

    public String toString() {
        return "FastDateFormat[" + this.printer.getPattern() + "," + this.printer.getLocale() + "," + this.printer.getTimeZone().getID() + "]";
    }

    public FastDateFormat(String str, TimeZone timeZone, Locale locale, Date date) {
        this.printer = new FastDatePrinter(str, timeZone, locale);
        this.parser = new FastDateParser(str, timeZone, locale, date);
    }

    public String format(long j) {
        return this.printer.format(j);
    }

    public Date parse(String str, ParsePosition parsePosition) {
        return this.parser.parse(str, parsePosition);
    }

    public String format(Date date) {
        return this.printer.format(date);
    }

    public boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        return this.parser.parse(str, parsePosition, calendar);
    }

    public String format(Calendar calendar) {
        return this.printer.format(calendar);
    }

    public static FastDateFormat getDateInstance(int i3, Locale locale) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), null, null, locale);
    }

    public static FastDateFormat getDateTimeInstance(int i3, int i10, Locale locale) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), Integer.valueOf(i10), null, locale);
    }

    public static FastDateFormat getTimeInstance(int i3, Locale locale) {
        return (FastDateFormat) cache.a(null, Integer.valueOf(i3), null, locale);
    }

    @Deprecated
    public StringBuffer format(long j, StringBuffer stringBuffer) {
        return this.printer.format(j, stringBuffer);
    }

    public static FastDateFormat getInstance(String str) {
        return (FastDateFormat) cache.b(str, null, null);
    }

    @Deprecated
    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        return this.printer.format(date, stringBuffer);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone) {
        return (FastDateFormat) cache.b(str, timeZone, null);
    }

    @Deprecated
    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        return this.printer.format(calendar, stringBuffer);
    }

    public static FastDateFormat getInstance(String str, Locale locale) {
        return (FastDateFormat) cache.b(str, null, locale);
    }

    public <B extends Appendable> B format(long j, B b10) {
        return (B) this.printer.format(j, b10);
    }

    public static FastDateFormat getDateInstance(int i3, TimeZone timeZone) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), null, timeZone, null);
    }

    public static FastDateFormat getDateTimeInstance(int i3, int i10, TimeZone timeZone) {
        return getDateTimeInstance(i3, i10, timeZone, null);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.b(str, timeZone, locale);
    }

    public static FastDateFormat getTimeInstance(int i3, TimeZone timeZone) {
        return (FastDateFormat) cache.a(null, Integer.valueOf(i3), timeZone, null);
    }

    public <B extends Appendable> B format(Date date, B b10) {
        return (B) this.printer.format(date, b10);
    }

    public static FastDateFormat getDateTimeInstance(int i3, int i10, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), Integer.valueOf(i10), timeZone, locale);
    }

    public <B extends Appendable> B format(Calendar calendar, B b10) {
        return (B) this.printer.format(calendar, b10);
    }

    public static FastDateFormat getDateInstance(int i3, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.a(Integer.valueOf(i3), null, timeZone, locale);
    }

    public static FastDateFormat getTimeInstance(int i3, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) cache.a(null, Integer.valueOf(i3), timeZone, locale);
    }
}
