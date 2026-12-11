package A7;

import com.squareup.moshi.JsonDataException;
import j$.util.DesugarTimeZone;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f125a = DesugarTimeZone.getTimeZone("GMT");

    public static boolean a(String str, int i3, char c) {
        return i3 < str.length() && str.charAt(i3) == c;
    }

    public static String b(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(f125a, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(24);
        c(sb2, gregorianCalendar.get(1), 4);
        sb2.append(Soundex.SILENT_MARKER);
        c(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append(Soundex.SILENT_MARKER);
        c(sb2, gregorianCalendar.get(5), 2);
        sb2.append('T');
        c(sb2, gregorianCalendar.get(11), 2);
        sb2.append(':');
        c(sb2, gregorianCalendar.get(12), 2);
        sb2.append(':');
        c(sb2, gregorianCalendar.get(13), 2);
        sb2.append('.');
        c(sb2, gregorianCalendar.get(14), 3);
        sb2.append('Z');
        return sb2.toString();
    }

    public static void c(StringBuilder sb2, int i3, int i10) {
        String string = Integer.toString(i3);
        for (int length = i10 - string.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(string);
    }

    public static Date d(String str) {
        int i3;
        int iPow;
        int iE;
        int iE2;
        char cCharAt;
        try {
            int iE3 = e(str, 0, 4);
            int i10 = a(str, 4, Soundex.SILENT_MARKER) ? 5 : 4;
            int i11 = i10 + 2;
            int iE4 = e(str, i10, i11);
            if (a(str, i11, Soundex.SILENT_MARKER)) {
                i11 = i10 + 3;
            }
            int i12 = i11 + 2;
            int iE5 = e(str, i11, i12);
            boolean zA = a(str, i12, 'T');
            if (!zA && str.length() <= i12) {
                return new GregorianCalendar(iE3, iE4 - 1, iE5).getTime();
            }
            if (zA) {
                int i13 = i11 + 5;
                int iE6 = e(str, i11 + 3, i13);
                if (a(str, i13, ':')) {
                    i13 = i11 + 6;
                }
                int i14 = i13 + 2;
                iE2 = e(str, i13, i14);
                if (a(str, i14, ':')) {
                    i14 = i13 + 3;
                }
                if (str.length() <= i14 || (cCharAt = str.charAt(i14)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i3 = iE6;
                    i12 = i14;
                    iPow = 0;
                    iE = 0;
                } else {
                    int i15 = i14 + 2;
                    iE = e(str, i14, i15);
                    if (iE > 59 && iE < 63) {
                        iE = 59;
                    }
                    if (a(str, i15, '.')) {
                        int i16 = i14 + 3;
                        int length = i14 + 4;
                        while (true) {
                            if (length >= str.length()) {
                                length = str.length();
                                break;
                            }
                            char cCharAt2 = str.charAt(length);
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                break;
                                break;
                            }
                            length++;
                        }
                        int iMin = Math.min(length, i14 + 6);
                        iPow = (int) (Math.pow(10.0d, 3 - (iMin - i16)) * ((double) e(str, i16, iMin)));
                        i3 = iE6;
                        i12 = length;
                    } else {
                        i3 = iE6;
                        i12 = i15;
                        iPow = 0;
                    }
                }
            } else {
                i3 = 0;
                iPow = 0;
                iE = 0;
                iE2 = 0;
            }
            if (str.length() <= i12) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt3 = str.charAt(i12);
            TimeZone timeZone = f125a;
            if (cCharAt3 != 'Z') {
                if (cCharAt3 != '+' && cCharAt3 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt3 + "'");
                }
                String strSubstring = str.substring(i12);
                if (!"+0000".equals(strSubstring) && !"+00:00".equals(strSubstring)) {
                    String str2 = "GMT" + strSubstring;
                    timeZone = DesugarTimeZone.getTimeZone(str2);
                    String id2 = timeZone.getID();
                    if (!id2.equals(str2) && !id2.replace(":", "").equals(str2)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                    }
                }
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, iE3);
            gregorianCalendar.set(2, iE4 - 1);
            gregorianCalendar.set(5, iE5);
            gregorianCalendar.set(11, i3);
            gregorianCalendar.set(12, iE2);
            gregorianCalendar.set(13, iE);
            gregorianCalendar.set(14, iPow);
            return gregorianCalendar.getTime();
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new JsonDataException(D0.c.k("Not an RFC 3339 date: ", str), e);
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            throw new JsonDataException(D0.c.k("Not an RFC 3339 date: ", str), e);
        }
    }

    public static int e(String str, int i3, int i10) {
        int i11;
        int i12;
        if (i3 < 0 || i10 > str.length() || i3 > i10) {
            throw new NumberFormatException(str);
        }
        if (i3 < i10) {
            i12 = i3 + 1;
            int iDigit = Character.digit(str.charAt(i3), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i3, i10));
            }
            i11 = -iDigit;
        } else {
            i11 = 0;
            i12 = i3;
        }
        while (i12 < i10) {
            int i13 = i12 + 1;
            int iDigit2 = Character.digit(str.charAt(i12), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i3, i10));
            }
            i11 = (i11 * 10) - iDigit2;
            i12 = i13;
        }
        return -i11;
    }
}
