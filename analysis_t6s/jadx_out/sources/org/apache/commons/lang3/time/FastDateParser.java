package org.apache.commons.lang3.time;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.lib.gif.GifError;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FastDateParser implements Serializable {
    private static final long serialVersionUID = 3;
    private final int century;
    private final Locale locale;
    private final String pattern;
    private transient List<i> patterns;
    private final int startYear;
    private final TimeZone timeZone;
    static final Locale JAPANESE_IMPERIAL = new Locale("ja", "JP", "JP");
    private static final Comparator<String> LONGER_FIRST_LOWERCASE = Comparator.reverseOrder();
    private static final ConcurrentMap<Locale, h>[] caches = new ConcurrentMap[17];
    private static final h ABBREVIATED_YEAR_STRATEGY = new C2161b(1, 0);
    private static final h NUMBER_MONTH_STRATEGY = new C2161b(2, 1);
    private static final h LITERAL_YEAR_STRATEGY = new f(1);
    private static final h WEEK_OF_YEAR_STRATEGY = new f(3);
    private static final h WEEK_OF_MONTH_STRATEGY = new f(4);
    private static final h DAY_OF_YEAR_STRATEGY = new f(6);
    private static final h DAY_OF_MONTH_STRATEGY = new f(5);
    private static final h DAY_OF_WEEK_STRATEGY = new C2161b(7, 2);
    private static final h DAY_OF_WEEK_IN_MONTH_STRATEGY = new f(8);
    private static final h HOUR_OF_DAY_STRATEGY = new f(11);
    private static final h HOUR24_OF_DAY_STRATEGY = new C2161b(11, 3);
    private static final h HOUR12_STRATEGY = new C2161b(10, 4);
    private static final h HOUR_STRATEGY = new f(10);
    private static final h MINUTE_STRATEGY = new f(12);
    private static final h SECOND_STRATEGY = new f(13);
    private static final h MILLISECOND_STRATEGY = new f(14);

    public FastDateParser(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int adjustYear(int i3) {
        int i10 = this.century + i3;
        return i3 >= this.startYear ? i10 : i10 + 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Integer> appendDisplayNames(Calendar calendar, Locale locale, int i3, StringBuilder sb2) {
        HashMap map = new HashMap();
        int i10 = org.apache.commons.lang3.e.f36432a;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        Map<String, Integer> displayNames = calendar.getDisplayNames(i3, 0, locale);
        TreeSet treeSet = new TreeSet(LONGER_FIRST_LOWERCASE);
        for (Map.Entry<String, Integer> entry : displayNames.entrySet()) {
            String lowerCase = entry.getKey().toLowerCase(locale);
            if (treeSet.add(lowerCase)) {
                map.put(lowerCase, entry.getValue());
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            simpleQuote(sb2, (String) it.next()).append('|');
        }
        return map;
    }

    private static ConcurrentMap<Locale, h> getCache(int i3) {
        ConcurrentMap<Locale, h> concurrentMap;
        ConcurrentMap<Locale, h>[] concurrentMapArr = caches;
        synchronized (concurrentMapArr) {
            try {
                if (concurrentMapArr[i3] == null) {
                    concurrentMapArr[i3] = new ConcurrentHashMap(3);
                }
                concurrentMap = concurrentMapArr[i3];
            } catch (Throwable th) {
                throw th;
            }
        }
        return concurrentMap;
    }

    private h getLocaleSpecificStrategy(int i3, Calendar calendar) {
        ConcurrentMap<Locale, h> cache = getCache(i3);
        h hVar = cache.get(this.locale);
        if (hVar != null) {
            return hVar;
        }
        h kVar = i3 == 15 ? new k(this.locale) : new c(i3, calendar, this.locale);
        h hVarPutIfAbsent = cache.putIfAbsent(this.locale, kVar);
        return hVarPutIfAbsent != null ? hVarPutIfAbsent : kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h getStrategy(char c, int i3, Calendar calendar) {
        if (c != 'y') {
            if (c != 'z') {
                switch (c) {
                    case 'D':
                        return DAY_OF_YEAR_STRATEGY;
                    case 'E':
                        return getLocaleSpecificStrategy(7, calendar);
                    case 'F':
                        return DAY_OF_WEEK_IN_MONTH_STRATEGY;
                    case 'G':
                        return getLocaleSpecificStrategy(0, calendar);
                    case 'H':
                        return HOUR_OF_DAY_STRATEGY;
                    default:
                        switch (c) {
                            case 'K':
                                return HOUR_STRATEGY;
                            case 'M':
                                return i3 >= 3 ? getLocaleSpecificStrategy(2, calendar) : NUMBER_MONTH_STRATEGY;
                            case 'S':
                                return MILLISECOND_STRATEGY;
                            case 'a':
                                return getLocaleSpecificStrategy(9, calendar);
                            case 'd':
                                return DAY_OF_MONTH_STRATEGY;
                            case 'h':
                                return HOUR12_STRATEGY;
                            case GifError.ERR_WRONG_RECORD /* 107 */:
                                return HOUR24_OF_DAY_STRATEGY;
                            case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                                return MINUTE_STRATEGY;
                            case 's':
                                return SECOND_STRATEGY;
                            case 'u':
                                return DAY_OF_WEEK_STRATEGY;
                            case 'w':
                                return WEEK_OF_YEAR_STRATEGY;
                            default:
                                switch (c) {
                                    case 'W':
                                        return WEEK_OF_MONTH_STRATEGY;
                                    case 'X':
                                        if (i3 == 1) {
                                            return e.f36467b;
                                        }
                                        if (i3 == 2) {
                                            return e.c;
                                        }
                                        if (i3 == 3) {
                                            return e.f36468d;
                                        }
                                        e eVar = e.f36467b;
                                        throw new IllegalArgumentException("invalid number of X");
                                    case Opcodes.DUP /* 89 */:
                                        break;
                                    case 'Z':
                                        if (i3 == 2) {
                                            return e.f36468d;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Format '" + c + "' not supported");
                                }
                                break;
                        }
                        break;
                }
            }
            return getLocaleSpecificStrategy(15, calendar);
        }
        return i3 > 2 ? LITERAL_YEAR_STRATEGY : ABBREVIATED_YEAR_STRATEGY;
    }

    private void init(Calendar calendar) {
        i iVar;
        this.patterns = new ArrayList();
        int i3 = 0;
        while (true) {
            if (i3 >= this.pattern.length()) {
                iVar = null;
            } else {
                char cCharAt = this.pattern.charAt(i3);
                if (isFormatLetter(cCharAt)) {
                    int i10 = i3;
                    do {
                        i10++;
                        if (i10 >= this.pattern.length()) {
                            break;
                        }
                    } while (this.pattern.charAt(i10) == cCharAt);
                    int i11 = i10 - i3;
                    i iVar2 = new i(getStrategy(cCharAt, i11, calendar), i11);
                    i3 = i10;
                    iVar = iVar2;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    boolean z10 = false;
                    while (i3 < this.pattern.length()) {
                        char cCharAt2 = this.pattern.charAt(i3);
                        if (!z10 && isFormatLetter(cCharAt2)) {
                            break;
                        }
                        if (cCharAt2 != '\'' || ((i3 = i3 + 1) != this.pattern.length() && this.pattern.charAt(i3) == '\'')) {
                            i3++;
                            sb2.append(cCharAt2);
                        } else {
                            z10 = !z10;
                        }
                    }
                    if (z10) {
                        throw new IllegalArgumentException("Unterminated quote");
                    }
                    String string = sb2.toString();
                    iVar = new i(new d(string), string.length());
                }
            }
            if (iVar == null) {
                return;
            } else {
                this.patterns.add(iVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isFormatLetter(char c) {
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(Calendar.getInstance(this.timeZone, this.locale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    public static StringBuilder simpleQuote(StringBuilder sb2, String str) {
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '$' && cCharAt != '.' && cCharAt != '?' && cCharAt != '^' && cCharAt != '[' && cCharAt != '\\' && cCharAt != '{' && cCharAt != '|') {
                switch (cCharAt) {
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                        sb2.append('\\');
                        break;
                }
            } else {
                sb2.append('\\');
            }
            sb2.append(cCharAt);
        }
        if (sb2.charAt(sb2.length() - 1) == '.') {
            sb2.append('?');
        }
        return sb2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDateParser)) {
            return false;
        }
        FastDateParser fastDateParser = (FastDateParser) obj;
        return this.pattern.equals(fastDateParser.pattern) && this.timeZone.equals(fastDateParser.timeZone) && this.locale.equals(fastDateParser.locale);
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getPattern() {
        return this.pattern;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public int hashCode() {
        return (((this.locale.hashCode() * 13) + this.timeZone.hashCode()) * 13) + this.pattern.hashCode();
    }

    public Date parse(String str) throws ParseException {
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = parse(str, parsePosition);
        if (date != null) {
            return date;
        }
        if (!this.locale.equals(JAPANESE_IMPERIAL)) {
            throw new ParseException(D0.c.k("Unparseable date: ", str), parsePosition.getErrorIndex());
        }
        throw new ParseException("(The " + this.locale + " locale does not support dates before 1868 AD)\nUnparseable date: \"" + str, parsePosition.getErrorIndex());
    }

    public Object parseObject(String str) throws ParseException {
        return parse(str);
    }

    public String toString() {
        return "FastDateParser[" + this.pattern + ", " + this.locale + ", " + this.timeZone.getID() + "]";
    }

    public String toStringAll() {
        return "FastDateParser [pattern=" + this.pattern + ", timeZone=" + this.timeZone + ", locale=" + this.locale + ", century=" + this.century + ", startYear=" + this.startYear + ", patterns=" + this.patterns + "]";
    }

    public FastDateParser(String str, TimeZone timeZone, Locale locale, Date date) {
        int i3;
        this.pattern = str;
        this.timeZone = timeZone;
        int i10 = org.apache.commons.lang3.e.f36432a;
        locale = locale == null ? Locale.getDefault() : locale;
        this.locale = locale;
        Calendar calendar = Calendar.getInstance(timeZone, locale);
        if (date != null) {
            calendar.setTime(date);
            i3 = calendar.get(1);
        } else if (locale.equals(JAPANESE_IMPERIAL)) {
            i3 = 0;
        } else {
            calendar.setTime(new Date());
            i3 = calendar.get(1) - 80;
        }
        int i11 = (i3 / 100) * 100;
        this.century = i11;
        this.startYear = i3 - i11;
        init(calendar);
    }

    public Object parseObject(String str, ParsePosition parsePosition) {
        return parse(str, parsePosition);
    }

    public Date parse(String str, ParsePosition parsePosition) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        calendar.clear();
        if (parse(str, parsePosition, calendar)) {
            return calendar.getTime();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        int i3;
        ListIterator<i> listIterator = this.patterns.listIterator();
        while (listIterator.hasNext()) {
            i next = listIterator.next();
            if (next.f36471a.a() && listIterator.hasNext()) {
                h hVar = listIterator.next().f36471a;
                listIterator.previous();
                if (hVar.a()) {
                    i3 = next.f36472b;
                } else {
                    i3 = 0;
                }
            } else {
                i3 = 0;
            }
            String str2 = str;
            ParsePosition parsePosition2 = parsePosition;
            Calendar calendar2 = calendar;
            if (!next.f36471a.b(this, calendar2, str2, parsePosition2, i3)) {
                return false;
            }
            calendar = calendar2;
            str = str2;
            parsePosition = parsePosition2;
        }
        return true;
    }
}
