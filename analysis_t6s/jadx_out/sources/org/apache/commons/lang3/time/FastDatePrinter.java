package org.apache.commons.lang3.time;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.lib.gif.GifError;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FastDatePrinter implements Serializable {
    public static final int FULL = 0;
    public static final int LONG = 1;
    private static final int MAX_DIGITS = 10;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static final long serialVersionUID = 1;
    private final Locale mLocale;
    private transient int mMaxLengthEstimate;
    private final String mPattern;
    private transient q[] mRules;
    private final TimeZone mTimeZone;
    private static final q[] EMPTY_RULE_ARRAY = new q[0];
    private static final ConcurrentMap<t, String> cTimeZoneDisplayCache = new ConcurrentHashMap(7);

    public FastDatePrinter(String str, TimeZone timeZone, Locale locale) {
        this.mPattern = str;
        this.mTimeZone = timeZone;
        int i3 = org.apache.commons.lang3.e.f36432a;
        this.mLocale = locale == null ? Locale.getDefault() : locale;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendDigits(Appendable appendable, int i3) throws IOException {
        appendable.append((char) ((i3 / 10) + 48));
        appendable.append((char) ((i3 % 10) + 48));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendFullDigits(Appendable appendable, int i3, int i10) throws IOException {
        int i11;
        if (i3 < 10000) {
            if (i3 >= 1000) {
                i11 = 4;
            } else if (i3 < 100) {
                i11 = i3 < 10 ? 1 : 2;
            } else {
                i11 = 3;
            }
            for (int i12 = i10 - i11; i12 > 0; i12--) {
                appendable.append('0');
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            return;
                        }
                        appendable.append((char) ((i3 / 1000) + 48));
                        i3 %= 1000;
                    }
                    if (i3 >= 100) {
                        appendable.append((char) ((i3 / 100) + 48));
                        i3 %= 100;
                    } else {
                        appendable.append('0');
                    }
                }
                if (i3 >= 10) {
                    appendable.append((char) ((i3 / 10) + 48));
                    i3 %= 10;
                } else {
                    appendable.append('0');
                }
            }
            appendable.append((char) (i3 + 48));
            return;
        }
        char[] cArr = new char[10];
        int i13 = 0;
        while (i3 != 0) {
            cArr[i13] = (char) ((i3 % 10) + 48);
            i3 /= 10;
            i13++;
        }
        while (i13 < i10) {
            appendable.append('0');
            i10--;
        }
        while (true) {
            i13--;
            if (i13 < 0) {
                return;
            } else {
                appendable.append(cArr[i13]);
            }
        }
    }

    private String applyRulesToString(Calendar calendar) {
        return ((StringBuilder) applyRules(calendar, new StringBuilder(this.mMaxLengthEstimate))).toString();
    }

    public static String getTimeZoneDisplay(TimeZone timeZone, boolean z10, int i3, Locale locale) {
        t tVar = new t(timeZone, z10, i3, locale);
        ConcurrentMap<t, String> concurrentMap = cTimeZoneDisplayCache;
        String str = concurrentMap.get(tVar);
        if (str != null) {
            return str;
        }
        String displayName = timeZone.getDisplayName(z10, i3, locale);
        String strPutIfAbsent = concurrentMap.putIfAbsent(tVar, displayName);
        return strPutIfAbsent != null ? strPutIfAbsent : displayName;
    }

    private void init() {
        q[] qVarArr = (q[]) parsePattern().toArray(EMPTY_RULE_ARRAY);
        this.mRules = qVarArr;
        int length = qVarArr.length;
        int iA = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.mMaxLengthEstimate = iA;
                return;
            }
            iA += this.mRules[length].a();
        }
    }

    private Calendar newCalendar() {
        return Calendar.getInstance(this.mTimeZone, this.mLocale);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init();
    }

    @Deprecated
    public StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        return (StringBuffer) applyRules(calendar, stringBuffer);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDatePrinter)) {
            return false;
        }
        FastDatePrinter fastDatePrinter = (FastDatePrinter) obj;
        return this.mPattern.equals(fastDatePrinter.mPattern) && this.mTimeZone.equals(fastDatePrinter.mTimeZone) && this.mLocale.equals(fastDatePrinter.mLocale);
    }

    @Deprecated
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (obj instanceof Date) {
            return format((Date) obj, stringBuffer);
        }
        if (obj instanceof Calendar) {
            return format((Calendar) obj, stringBuffer);
        }
        if (obj instanceof Long) {
            return format(((Long) obj).longValue(), stringBuffer);
        }
        throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
    }

    public Locale getLocale() {
        return this.mLocale;
    }

    public int getMaxLengthEstimate() {
        return this.mMaxLengthEstimate;
    }

    public String getPattern() {
        return this.mPattern;
    }

    public TimeZone getTimeZone() {
        return this.mTimeZone;
    }

    public int hashCode() {
        return (((this.mLocale.hashCode() * 13) + this.mTimeZone.hashCode()) * 13) + this.mPattern.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:73:0x0170  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:88:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [org.apache.commons.lang3.time.u] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v33, types: [org.apache.commons.lang3.time.s] */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v6, types: [org.apache.commons.lang3.time.o] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    public List<q> parsePattern() {
        int i3;
        ?? mVar;
        q lVar;
        q qVarSelectNumberRule;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.mLocale);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.mPattern.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length) {
            int[] iArr = {i11};
            String token = parseToken(this.mPattern, iArr);
            int i12 = iArr[i10];
            int length2 = token.length();
            if (length2 == 0) {
                return arrayList;
            }
            char cCharAt = token.charAt(i10);
            if (cCharAt == 'y') {
                i3 = 0;
                if (length2 == 2) {
                    mVar = w.c;
                } else {
                    mVar = selectNumberRule(1, Math.max(length2, 4));
                }
                if (cCharAt == 'Y') {
                    mVar = new m(mVar, 3);
                    continue;
                }
            } else if (cCharAt != 'z') {
                switch (cCharAt) {
                    case '\'':
                        String strSubstring = token.substring(1);
                        lVar = strSubstring.length() == 1 ? new l(strSubstring.charAt(0)) : new r(strSubstring);
                        mVar = lVar;
                        i3 = 0;
                        break;
                    case 'K':
                        qVarSelectNumberRule = selectNumberRule(10, length2);
                        mVar = qVarSelectNumberRule;
                        i3 = 0;
                        break;
                    case 'M':
                        if (length2 >= 4) {
                            lVar = new s(2, months);
                        } else if (length2 != 3) {
                            qVarSelectNumberRule = length2 == 2 ? w.f36494b : w.f36495d;
                            mVar = qVarSelectNumberRule;
                            i3 = 0;
                        } else {
                            lVar = new s(2, shortMonths);
                        }
                        mVar = lVar;
                        i3 = 0;
                        break;
                    case 'S':
                        qVarSelectNumberRule = selectNumberRule(14, length2);
                        mVar = qVarSelectNumberRule;
                        i3 = 0;
                        break;
                    case 'a':
                        mVar = new s(9, amPmStrings);
                        i3 = 0;
                        break;
                    case 'd':
                        qVarSelectNumberRule = selectNumberRule(5, length2);
                        mVar = qVarSelectNumberRule;
                        i3 = 0;
                        break;
                    case 'h':
                        mVar = new m(selectNumberRule(10, length2), 1);
                        i3 = 0;
                        break;
                    case GifError.ERR_WRONG_RECORD /* 107 */:
                        mVar = new m(selectNumberRule(11, length2), 2);
                        i3 = 0;
                        break;
                    case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                        qVarSelectNumberRule = selectNumberRule(12, length2);
                        mVar = qVarSelectNumberRule;
                        i3 = 0;
                        break;
                    case 's':
                        qVarSelectNumberRule = selectNumberRule(13, length2);
                        mVar = qVarSelectNumberRule;
                        i3 = 0;
                        break;
                    case 'u':
                        mVar = new m(selectNumberRule(7, length2), 0);
                        i3 = 0;
                        break;
                    case 'w':
                        qVarSelectNumberRule = selectNumberRule(3, length2);
                        mVar = qVarSelectNumberRule;
                        i3 = 0;
                        break;
                    default:
                        switch (cCharAt) {
                            case 'D':
                                qVarSelectNumberRule = selectNumberRule(6, length2);
                                mVar = qVarSelectNumberRule;
                                i3 = 0;
                                break;
                            case 'E':
                                lVar = new s(7, length2 < 4 ? shortWeekdays : weekdays);
                                mVar = lVar;
                                i3 = 0;
                                break;
                            case 'F':
                                qVarSelectNumberRule = selectNumberRule(8, length2);
                                mVar = qVarSelectNumberRule;
                                i3 = 0;
                                break;
                            case 'G':
                                mVar = new s(0, eras);
                                i3 = 0;
                                break;
                            case 'H':
                                qVarSelectNumberRule = selectNumberRule(11, length2);
                                mVar = qVarSelectNumberRule;
                                i3 = 0;
                                break;
                            default:
                                qVarSelectNumberRule = n.f36480d;
                                switch (cCharAt) {
                                    case 'W':
                                        qVarSelectNumberRule = selectNumberRule(4, length2);
                                        break;
                                    case 'X':
                                        if (length2 == 1) {
                                            qVarSelectNumberRule = n.f36479b;
                                        } else if (length2 == 2) {
                                            qVarSelectNumberRule = n.c;
                                        } else if (length2 != 3) {
                                            throw new IllegalArgumentException("invalid number of X");
                                        }
                                        break;
                                    case Opcodes.DUP /* 89 */:
                                        i3 = 0;
                                        if (length2 == 2) {
                                            mVar = w.c;
                                        } else {
                                            mVar = selectNumberRule(1, Math.max(length2, 4));
                                        }
                                        if (cCharAt == 'Y') {
                                            mVar = new m(mVar, 3);
                                            continue;
                                        }
                                        break;
                                    case 'Z':
                                        if (length2 == 1) {
                                            qVarSelectNumberRule = v.c;
                                        } else if (length2 != 2) {
                                            qVarSelectNumberRule = v.f36492b;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Illegal pattern component: ".concat(token));
                                }
                                mVar = qVarSelectNumberRule;
                                i3 = 0;
                                break;
                        }
                        break;
                }
            } else if (length2 >= 4) {
                mVar = new u(1, this.mTimeZone, this.mLocale);
                i3 = 0;
            } else {
                i3 = 0;
                mVar = new u(0, this.mTimeZone, this.mLocale);
            }
            arrayList.add(mVar);
            i11 = i12 + 1;
            i10 = i3;
        }
        return arrayList;
    }

    public String parseToken(String str, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int i3 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i3);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb2.append('\'');
            boolean z10 = false;
            while (i3 < length) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 != '\'') {
                    if (!z10 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i3--;
                        break;
                    }
                    sb2.append(cCharAt2);
                } else {
                    int i10 = i3 + 1;
                    if (i10 >= length || str.charAt(i10) != '\'') {
                        z10 = !z10;
                    } else {
                        sb2.append(cCharAt2);
                        i3 = i10;
                    }
                }
                i3++;
            }
        } else {
            sb2.append(cCharAt);
            while (true) {
                int i11 = i3 + 1;
                if (i11 >= length || str.charAt(i11) != cCharAt) {
                    break;
                }
                sb2.append(cCharAt);
                i3 = i11;
            }
        }
        iArr[0] = i3;
        return sb2.toString();
    }

    public o selectNumberRule(int i3, int i10) {
        if (i10 != 1) {
            return i10 != 2 ? new p(i3, i10) : new x(i3, 0);
        }
        return new x(i3, 1);
    }

    public String toString() {
        return "FastDatePrinter[" + this.mPattern + "," + this.mLocale + "," + this.mTimeZone.getID() + "]";
    }

    private <B extends Appendable> B applyRules(Calendar calendar, B b10) {
        for (q qVar : this.mRules) {
            qVar.b(calendar, b10);
        }
        return b10;
    }

    public String format(Object obj) {
        if (obj instanceof Date) {
            return format((Date) obj);
        }
        if (obj instanceof Calendar) {
            return format((Calendar) obj);
        }
        if (obj instanceof Long) {
            return format(((Long) obj).longValue());
        }
        throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
    }

    public String format(long j) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTimeInMillis(j);
        return applyRulesToString(calendarNewCalendar);
    }

    public String format(Date date) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTime(date);
        return applyRulesToString(calendarNewCalendar);
    }

    public String format(Calendar calendar) {
        return ((StringBuilder) format(calendar, new StringBuilder(this.mMaxLengthEstimate))).toString();
    }

    public StringBuffer format(long j, StringBuffer stringBuffer) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTimeInMillis(j);
        return (StringBuffer) applyRules(calendarNewCalendar, stringBuffer);
    }

    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTime(date);
        return (StringBuffer) applyRules(calendarNewCalendar, stringBuffer);
    }

    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        return format(calendar.getTime(), stringBuffer);
    }

    public <B extends Appendable> B format(long j, B b10) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTimeInMillis(j);
        return (B) applyRules(calendarNewCalendar, b10);
    }

    public <B extends Appendable> B format(Date date, B b10) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTime(date);
        return (B) applyRules(calendarNewCalendar, b10);
    }

    public <B extends Appendable> B format(Calendar calendar, B b10) {
        if (!calendar.getTimeZone().equals(this.mTimeZone)) {
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.mTimeZone);
        }
        return (B) applyRules(calendar, b10);
    }
}
