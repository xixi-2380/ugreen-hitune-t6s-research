package io.netty.handler.codec;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.netty.util.AsciiString;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import j$.util.DesugarTimeZone;
import java.util.BitSet;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DateFormatter {
    private static final String[] CALENDAR_MONTH_TO_SHORT_NAME;
    private static final String[] DAY_OF_WEEK_TO_SHORT_NAME;
    private static final BitSet DELIMITERS;
    private static final FastThreadLocal<DateFormatter> INSTANCES;
    private final GregorianCalendar cal;
    private int dayOfMonth;
    private boolean dayOfMonthFound;
    private int hours;
    private int minutes;
    private int month;
    private boolean monthFound;

    /* JADX INFO: renamed from: sb, reason: collision with root package name */
    private final StringBuilder f32641sb;
    private int seconds;
    private boolean timeFound;
    private int year;
    private boolean yearFound;

    static {
        BitSet bitSet = new BitSet();
        DELIMITERS = bitSet;
        bitSet.set(9);
        for (char c = ' '; c <= '/'; c = (char) (c + 1)) {
            DELIMITERS.set(c);
        }
        for (char c10 = ';'; c10 <= '@'; c10 = (char) (c10 + 1)) {
            DELIMITERS.set(c10);
        }
        for (char c11 = '['; c11 <= '`'; c11 = (char) (c11 + 1)) {
            DELIMITERS.set(c11);
        }
        for (char c12 = '{'; c12 <= '~'; c12 = (char) (c12 + 1)) {
            DELIMITERS.set(c12);
        }
        DAY_OF_WEEK_TO_SHORT_NAME = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        CALENDAR_MONTH_TO_SHORT_NAME = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        INSTANCES = new FastThreadLocal<DateFormatter>() { // from class: io.netty.handler.codec.DateFormatter.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.concurrent.FastThreadLocal
            public DateFormatter initialValue() {
                return new DateFormatter();
            }
        };
    }

    public static StringBuilder append(Date date, StringBuilder sb2) {
        return formatter().append0((Date) ObjectUtil.checkNotNull(date, TmpConstant.TYPE_VALUE_DATE), (StringBuilder) ObjectUtil.checkNotNull(sb2, "sb"));
    }

    private StringBuilder append0(Date date, StringBuilder sb2) {
        this.cal.setTime(date);
        sb2.append(DAY_OF_WEEK_TO_SHORT_NAME[this.cal.get(7) - 1]);
        sb2.append(", ");
        sb2.append(this.cal.get(5));
        sb2.append(' ');
        sb2.append(CALENDAR_MONTH_TO_SHORT_NAME[this.cal.get(2)]);
        sb2.append(' ');
        sb2.append(this.cal.get(1));
        sb2.append(' ');
        appendZeroLeftPadded(this.cal.get(11), sb2).append(':');
        appendZeroLeftPadded(this.cal.get(12), sb2).append(':');
        StringBuilder sbAppendZeroLeftPadded = appendZeroLeftPadded(this.cal.get(13), sb2);
        sbAppendZeroLeftPadded.append(" GMT");
        return sbAppendZeroLeftPadded;
    }

    private static StringBuilder appendZeroLeftPadded(int i3, StringBuilder sb2) {
        if (i3 < 10) {
            sb2.append('0');
        }
        sb2.append(i3);
        return sb2;
    }

    private Date computeDate() {
        this.cal.set(5, this.dayOfMonth);
        this.cal.set(2, this.month);
        this.cal.set(1, this.year);
        this.cal.set(11, this.hours);
        this.cal.set(12, this.minutes);
        this.cal.set(13, this.seconds);
        return this.cal.getTime();
    }

    public static String format(Date date) {
        return formatter().format0((Date) ObjectUtil.checkNotNull(date, TmpConstant.TYPE_VALUE_DATE));
    }

    private String format0(Date date) {
        append0(date, this.f32641sb);
        return this.f32641sb.toString();
    }

    private static DateFormatter formatter() {
        DateFormatter dateFormatter = INSTANCES.get();
        dateFormatter.reset();
        return dateFormatter;
    }

    private static int getNumericalValue(char c) {
        return c - '0';
    }

    private static boolean isDelim(char c) {
        return DELIMITERS.get(c);
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private static boolean matchMonth(String str, CharSequence charSequence, int i3) {
        return AsciiString.regionMatchesAscii(str, true, 0, charSequence, i3, 3);
    }

    private boolean normalizeAndValidate() {
        int i3 = this.dayOfMonth;
        if (i3 < 1 || i3 > 31 || this.hours > 23 || this.minutes > 59 || this.seconds > 59) {
            return false;
        }
        int i10 = this.year;
        if (i10 >= 70 && i10 <= 99) {
            this.year = i10 + 1900;
        } else if (i10 >= 0 && i10 < 70) {
            this.year = i10 + 2000;
        } else if (i10 < 1601) {
            return false;
        }
        return true;
    }

    private Date parse0(CharSequence charSequence, int i3, int i10) {
        if (parse1(charSequence, i3, i10) && normalizeAndValidate()) {
            return computeDate();
        }
        return null;
    }

    private boolean parse1(CharSequence charSequence, int i3, int i10) {
        int i11 = -1;
        while (i3 < i10) {
            if (isDelim(charSequence.charAt(i3))) {
                if (i11 == -1) {
                    continue;
                } else {
                    if (parseToken(charSequence, i11, i3)) {
                        return true;
                    }
                    i11 = -1;
                }
            } else if (i11 == -1) {
                i11 = i3;
            }
            i3++;
        }
        return i11 != -1 && parseToken(charSequence, i11, charSequence.length());
    }

    public static Date parseHttpDate(CharSequence charSequence) {
        return parseHttpDate(charSequence, 0, charSequence.length());
    }

    private boolean parseToken(CharSequence charSequence, int i3, int i10) {
        if (!this.timeFound) {
            boolean zTryParseTime = tryParseTime(charSequence, i3, i10);
            this.timeFound = zTryParseTime;
            if (zTryParseTime) {
                return this.dayOfMonthFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.dayOfMonthFound) {
            boolean zTryParseDayOfMonth = tryParseDayOfMonth(charSequence, i3, i10);
            this.dayOfMonthFound = zTryParseDayOfMonth;
            if (zTryParseDayOfMonth) {
                return this.timeFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.monthFound) {
            boolean zTryParseMonth = tryParseMonth(charSequence, i3, i10);
            this.monthFound = zTryParseMonth;
            if (zTryParseMonth) {
                return this.timeFound && this.dayOfMonthFound && this.yearFound;
            }
        }
        if (!this.yearFound) {
            this.yearFound = tryParseYear(charSequence, i3, i10);
        }
        return this.timeFound && this.dayOfMonthFound && this.monthFound && this.yearFound;
    }

    private boolean tryParseDayOfMonth(CharSequence charSequence, int i3, int i10) {
        int i11 = i10 - i3;
        if (i11 == 1) {
            char cCharAt = charSequence.charAt(i3);
            if (!isDigit(cCharAt)) {
                return false;
            }
            this.dayOfMonth = getNumericalValue(cCharAt);
            return true;
        }
        if (i11 != 2) {
            return false;
        }
        char cCharAt2 = charSequence.charAt(i3);
        char cCharAt3 = charSequence.charAt(i3 + 1);
        if (!isDigit(cCharAt2) || !isDigit(cCharAt3)) {
            return false;
        }
        this.dayOfMonth = (getNumericalValue(cCharAt2) * 10) + getNumericalValue(cCharAt3);
        return true;
    }

    private boolean tryParseMonth(CharSequence charSequence, int i3, int i10) {
        if (i10 - i3 != 3) {
            return false;
        }
        if (matchMonth("Jan", charSequence, i3)) {
            this.month = 0;
        } else if (matchMonth("Feb", charSequence, i3)) {
            this.month = 1;
        } else if (matchMonth("Mar", charSequence, i3)) {
            this.month = 2;
        } else if (matchMonth("Apr", charSequence, i3)) {
            this.month = 3;
        } else if (matchMonth("May", charSequence, i3)) {
            this.month = 4;
        } else if (matchMonth("Jun", charSequence, i3)) {
            this.month = 5;
        } else if (matchMonth("Jul", charSequence, i3)) {
            this.month = 6;
        } else if (matchMonth("Aug", charSequence, i3)) {
            this.month = 7;
        } else if (matchMonth("Sep", charSequence, i3)) {
            this.month = 8;
        } else if (matchMonth("Oct", charSequence, i3)) {
            this.month = 9;
        } else if (matchMonth("Nov", charSequence, i3)) {
            this.month = 10;
        } else {
            if (!matchMonth("Dec", charSequence, i3)) {
                return false;
            }
            this.month = 11;
        }
        return true;
    }

    private boolean tryParseTime(CharSequence charSequence, int i3, int i10) {
        int i11 = i10 - i3;
        if (i11 >= 5 && i11 <= 8) {
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int numericalValue = 0;
            int i15 = 0;
            while (i3 < i10) {
                char cCharAt = charSequence.charAt(i3);
                if (isDigit(cCharAt)) {
                    numericalValue = (numericalValue * 10) + getNumericalValue(cCharAt);
                    i14++;
                    if (i14 > 2) {
                        return false;
                    }
                } else {
                    if (cCharAt != ':' || i14 == 0) {
                        return false;
                    }
                    if (i15 != 0) {
                        if (i15 != 1) {
                            return false;
                        }
                        i13 = numericalValue;
                        numericalValue = i12;
                    }
                    i15++;
                    i14 = 0;
                    i12 = numericalValue;
                    numericalValue = 0;
                }
                i3++;
            }
            int i16 = i14 > 0 ? numericalValue : -1;
            if (i12 >= 0 && i13 >= 0 && i16 >= 0) {
                this.hours = i12;
                this.minutes = i13;
                this.seconds = i16;
                return true;
            }
        }
        return false;
    }

    private boolean tryParseYear(CharSequence charSequence, int i3, int i10) {
        int i11 = i10 - i3;
        if (i11 == 2) {
            char cCharAt = charSequence.charAt(i3);
            char cCharAt2 = charSequence.charAt(i3 + 1);
            if (!isDigit(cCharAt) || !isDigit(cCharAt2)) {
                return false;
            }
            this.year = (getNumericalValue(cCharAt) * 10) + getNumericalValue(cCharAt2);
            return true;
        }
        if (i11 != 4) {
            return false;
        }
        char cCharAt3 = charSequence.charAt(i3);
        char cCharAt4 = charSequence.charAt(i3 + 1);
        char cCharAt5 = charSequence.charAt(i3 + 2);
        char cCharAt6 = charSequence.charAt(i3 + 3);
        if (!isDigit(cCharAt3) || !isDigit(cCharAt4) || !isDigit(cCharAt5) || !isDigit(cCharAt6)) {
            return false;
        }
        this.year = (getNumericalValue(cCharAt5) * 10) + (getNumericalValue(cCharAt4) * 100) + (getNumericalValue(cCharAt3) * 1000) + getNumericalValue(cCharAt6);
        return true;
    }

    public void reset() {
        this.timeFound = false;
        this.hours = -1;
        this.minutes = -1;
        this.seconds = -1;
        this.dayOfMonthFound = false;
        this.dayOfMonth = -1;
        this.monthFound = false;
        this.month = -1;
        this.yearFound = false;
        this.year = -1;
        this.cal.clear();
        this.f32641sb.setLength(0);
    }

    private DateFormatter() {
        this.cal = new GregorianCalendar(DesugarTimeZone.getTimeZone("UTC"));
        this.f32641sb = new StringBuilder(29);
        reset();
    }

    public static Date parseHttpDate(CharSequence charSequence, int i3, int i10) {
        int i11 = i10 - i3;
        if (i11 == 0) {
            return null;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Can't have end < start");
        }
        if (i11 <= 64) {
            return formatter().parse0((CharSequence) ObjectUtil.checkNotNull(charSequence, "txt"), i3, i10);
        }
        throw new IllegalArgumentException("Can't parse more than 64 chars,looks like a user error or a malformed header");
    }
}
