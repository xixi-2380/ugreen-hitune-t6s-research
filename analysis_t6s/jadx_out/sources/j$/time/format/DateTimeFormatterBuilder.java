package j$.time.format;

import com.facebook.hermes.intl.Constants;
import j$.time.LocalDate;
import j$.time.chrono.Chronology;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatterBuilder {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j$.time.f f33265h = new j$.time.f(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f33266i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DateTimeFormatterBuilder f33267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateTimeFormatterBuilder f33268b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f33271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33272g;

    static {
        HashMap map = new HashMap();
        f33266i = map;
        map.put('G', j$.time.temporal.a.ERA);
        map.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        map.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.h hVar = j$.time.temporal.j.f33377a;
        map.put('Q', hVar);
        map.put('q', hVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        map.put('M', aVar);
        map.put('L', aVar);
        map.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        map.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        map.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        map.put('E', aVar2);
        map.put('c', aVar2);
        map.put('e', aVar2);
        map.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        map.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        map.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        map.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        map.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        map.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        map.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        map.put('S', aVar3);
        map.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        map.put('n', aVar3);
        map.put('N', j$.time.temporal.a.NANO_OF_DAY);
        map.put('g', j$.time.temporal.l.f33383a);
    }

    public static String getLocalizedDateTimePattern(FormatStyle formatStyle, FormatStyle formatStyle2, Chronology chronology, Locale locale) {
        DateFormat dateTimeInstance;
        Objects.requireNonNull(locale, Constants.LOCALE);
        Objects.requireNonNull(chronology, "chrono");
        if (formatStyle == null && formatStyle2 == null) {
            throw new IllegalArgumentException("Either dateStyle or timeStyle must be non-null");
        }
        if (formatStyle2 == null) {
            dateTimeInstance = DateFormat.getDateInstance(formatStyle.ordinal(), locale);
        } else if (formatStyle == null) {
            dateTimeInstance = DateFormat.getTimeInstance(formatStyle2.ordinal(), locale);
        } else {
            dateTimeInstance = DateFormat.getDateTimeInstance(formatStyle.ordinal(), formatStyle2.ordinal(), locale);
        }
        if (dateTimeInstance instanceof SimpleDateFormat) {
            String pattern = ((SimpleDateFormat) dateTimeInstance).toPattern();
            if (pattern == null) {
                return null;
            }
            int i3 = 0;
            boolean z10 = pattern.indexOf(66) != -1;
            boolean z11 = pattern.indexOf(98) != -1;
            if (!z10 && !z11) {
                return pattern;
            }
            StringBuilder sb2 = new StringBuilder(pattern.length());
            char c = ' ';
            while (i3 < pattern.length()) {
                char cCharAt = pattern.charAt(i3);
                if (cCharAt != ' ') {
                    if (cCharAt != 'B' && cCharAt != 'b') {
                        sb2.append(cCharAt);
                    }
                } else if (i3 == 0 || (c != 'B' && c != 'b')) {
                    sb2.append(cCharAt);
                }
                i3++;
                c = cCharAt;
            }
            int length = sb2.length() - 1;
            if (length >= 0 && sb2.charAt(length) == ' ') {
                sb2.deleteCharAt(length);
            }
            return sb2.toString();
        }
        throw new UnsupportedOperationException("Can't determine pattern from " + dateTimeInstance);
    }

    public DateTimeFormatterBuilder() {
        this.f33267a = this;
        this.c = new ArrayList();
        this.f33272g = -1;
        this.f33268b = null;
        this.f33269d = false;
    }

    public DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder) {
        this.f33267a = this;
        this.c = new ArrayList();
        this.f33272g = -1;
        this.f33268b = dateTimeFormatterBuilder;
        this.f33269d = true;
    }

    public final void l(j$.time.temporal.q qVar) {
        k(new i(qVar, 1, 19, C.NORMAL));
    }

    public final void m(j$.time.temporal.q qVar, int i3) {
        Objects.requireNonNull(qVar, "field");
        if (i3 < 1 || i3 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i3);
        }
        k(new i(qVar, i3, i3, C.NOT_NEGATIVE));
    }

    public final void n(j$.time.temporal.q qVar, int i3, int i10, C c) {
        if (i3 == i10 && c == C.NOT_NEGATIVE) {
            m(qVar, i10);
            return;
        }
        Objects.requireNonNull(qVar, "field");
        Objects.requireNonNull(c, "signStyle");
        if (i3 < 1 || i3 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i3);
        }
        if (i10 < 1 || i10 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i10);
        }
        if (i10 < i3) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i10 + " < " + i3);
        }
        k(new i(qVar, i3, i10, c));
    }

    public final void k(i iVar) {
        i iVarD;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f33267a;
        int i3 = dateTimeFormatterBuilder.f33272g;
        if (i3 < 0) {
            dateTimeFormatterBuilder.f33272g = c(iVar);
            return;
        }
        i iVar2 = (i) ((ArrayList) dateTimeFormatterBuilder.c).get(i3);
        int i10 = iVar.f33290b;
        int i11 = iVar.c;
        if (i10 == i11 && iVar.f33291d == C.NOT_NEGATIVE) {
            iVarD = iVar2.e(i11);
            c(iVar.d());
            this.f33267a.f33272g = i3;
        } else {
            iVarD = iVar2.d();
            this.f33267a.f33272g = c(iVar);
        }
        ((ArrayList) this.f33267a.c).set(i3, iVarD);
    }

    public final void b(j$.time.temporal.a aVar, int i3, int i10, boolean z10) {
        if (i3 == i10 && !z10) {
            k(new f(aVar, i3, i10, z10));
        } else {
            c(new f(aVar, i3, i10, z10));
        }
    }

    public final void j(j$.time.temporal.q qVar, TextStyle textStyle) {
        Objects.requireNonNull(qVar, "field");
        Objects.requireNonNull(textStyle, "textStyle");
        c(new q(qVar, textStyle, z.c));
    }

    public final void i(j$.time.temporal.a aVar, Map map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        TextStyle textStyle = TextStyle.FULL;
        c(new q(aVar, textStyle, new C1900a(new y(Collections.singletonMap(textStyle, linkedHashMap)))));
    }

    public final void g(String str, String str2) {
        c(new j(str, str2));
    }

    public final void f(TextStyle textStyle) {
        Objects.requireNonNull(textStyle, "style");
        if (textStyle != TextStyle.FULL && textStyle != TextStyle.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        c(new h(textStyle, 0));
    }

    public final void d(char c) {
        c(new C1902c(c));
    }

    public final void e(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            c(new C1902c(str.charAt(0)));
        } else {
            c(new h(str, 1));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        C1903d c1903d = dateTimeFormatter.f33260a;
        if (c1903d.f33284b) {
            c1903d = new C1903d(c1903d.f33283a, false);
        }
        c(c1903d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:148:0x0262  */
    /* JADX WARN: Code duplicated, block: B:249:0x0458  */
    /* JADX WARN: Code duplicated, block: B:251:0x0462  */
    /* JADX WARN: Code duplicated, block: B:252:0x0466  */
    /* JADX WARN: Code duplicated, block: B:284:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0471 A[SYNTHETIC] */
    public final void h(String str) {
        String strSubstring;
        boolean z10;
        int i3;
        int i10;
        Objects.requireNonNull(str, "pattern");
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z')) {
                int i12 = i11 + 1;
                while (i12 < str.length() && str.charAt(i12) == cCharAt) {
                    i12++;
                }
                int i13 = i12 - i11;
                if (cCharAt == 'p') {
                    if (i12 >= str.length() || (((cCharAt = str.charAt(i12)) < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z'))) {
                        i3 = i12;
                        i10 = i13;
                        i13 = 0;
                    } else {
                        i3 = i12 + 1;
                        while (i3 < str.length() && str.charAt(i3) == cCharAt) {
                            i3++;
                        }
                        i10 = i3 - i12;
                    }
                    if (i13 == 0) {
                        throw new IllegalArgumentException("Pad letter 'p' must be followed by valid pad pattern: ".concat(str));
                    }
                    if (i13 < 1) {
                        throw new IllegalArgumentException("The pad width must be at least one but was " + i13);
                    }
                    DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f33267a;
                    dateTimeFormatterBuilder.f33270e = i13;
                    dateTimeFormatterBuilder.f33271f = ' ';
                    dateTimeFormatterBuilder.f33272g = -1;
                    i13 = i10;
                    i12 = i3;
                }
                j$.time.temporal.q qVar = (j$.time.temporal.q) ((HashMap) f33266i).get(Character.valueOf(cCharAt));
                if (qVar != null) {
                    if (cCharAt == 'A') {
                        n(qVar, i13, 19, C.NOT_NEGATIVE);
                    } else {
                        if (cCharAt == 'Q') {
                            z10 = false;
                        } else if (cCharAt == 'S') {
                            b(j$.time.temporal.a.NANO_OF_SECOND, i13, i13, false);
                        } else if (cCharAt == 'a') {
                            if (i13 != 1) {
                                throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                            }
                            j(qVar, TextStyle.SHORT);
                        } else if (cCharAt == 'k') {
                            if (i13 == 1) {
                                l(qVar);
                            } else {
                                if (i13 == 2) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                }
                                m(qVar, i13);
                            }
                        } else if (cCharAt == 'q') {
                            z10 = true;
                        } else if (cCharAt == 's') {
                            if (i13 == 1) {
                                l(qVar);
                            } else {
                                if (i13 == 2) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                }
                                m(qVar, i13);
                            }
                        } else if (cCharAt == 'u' || cCharAt == 'y') {
                            if (i13 == 2) {
                                LocalDate localDate = o.f33308h;
                                Objects.requireNonNull(localDate, "baseDate");
                                k(new o(qVar, 2, 2, localDate, 0));
                            } else if (i13 < 4) {
                                n(qVar, i13, 19, C.NORMAL);
                            } else {
                                n(qVar, i13, 19, C.EXCEEDS_PAD);
                            }
                        } else if (cCharAt == 'g') {
                            n(qVar, i13, 19, C.NORMAL);
                        } else if (cCharAt == 'h' || cCharAt == 'm') {
                            if (i13 == 1) {
                                l(qVar);
                            } else {
                                if (i13 == 2) {
                                    throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                }
                                m(qVar, i13);
                            }
                        } else if (cCharAt != 'n') {
                            switch (cCharAt) {
                                case 'D':
                                    if (i13 == 1) {
                                        l(qVar);
                                    } else {
                                        if (i13 != 2 && i13 != 3) {
                                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                        }
                                        n(qVar, i13, 3, C.NOT_NEGATIVE);
                                    }
                                    break;
                                case 'E':
                                    z10 = false;
                                    break;
                                case 'F':
                                    if (i13 != 1) {
                                        throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                    }
                                    l(qVar);
                                    break;
                                    break;
                                case 'G':
                                    if (i13 == 1 || i13 == 2 || i13 == 3) {
                                        j(qVar, TextStyle.SHORT);
                                    } else if (i13 == 4) {
                                        j(qVar, TextStyle.FULL);
                                    } else {
                                        if (i13 != 5) {
                                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                        }
                                        j(qVar, TextStyle.NARROW);
                                    }
                                    break;
                                default:
                                    switch (cCharAt) {
                                        case 'K':
                                            break;
                                        case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                                            z10 = true;
                                            break;
                                        case 'M':
                                            z10 = false;
                                            break;
                                        case 'N':
                                            n(qVar, i13, 19, C.NOT_NEGATIVE);
                                            break;
                                        default:
                                            switch (cCharAt) {
                                                case 'c':
                                                    if (i13 == 1) {
                                                        int i14 = i13;
                                                        k(new r(cCharAt, i14, i14, i14, 0));
                                                    } else {
                                                        if (i13 == 2) {
                                                            throw new IllegalArgumentException("Invalid pattern \"cc\"");
                                                        }
                                                        z10 = true;
                                                    }
                                                    break;
                                                case 'd':
                                                    break;
                                                case 'e':
                                                    z10 = false;
                                                    break;
                                                default:
                                                    if (i13 != 1) {
                                                        m(qVar, i13);
                                                    } else {
                                                        l(qVar);
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                case 'H':
                                    if (i13 == 1) {
                                        l(qVar);
                                    } else {
                                        if (i13 == 2) {
                                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                                        }
                                        m(qVar, i13);
                                    }
                                    break;
                            }
                        } else {
                            n(qVar, i13, 19, C.NOT_NEGATIVE);
                        }
                        if (i13 == 1 || i13 == 2) {
                            if (cCharAt == 'e') {
                                int i15 = i13;
                                k(new r(cCharAt, i15, i15, i15, 0));
                            } else if (cCharAt == 'E') {
                                j(qVar, TextStyle.SHORT);
                            } else if (i13 == 1) {
                                l(qVar);
                            } else {
                                m(qVar, 2);
                            }
                        } else if (i13 == 3) {
                            j(qVar, z10 ? TextStyle.SHORT_STANDALONE : TextStyle.SHORT);
                        } else if (i13 == 4) {
                            j(qVar, z10 ? TextStyle.FULL_STANDALONE : TextStyle.FULL);
                        } else {
                            if (i13 != 5) {
                                throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                            }
                            j(qVar, z10 ? TextStyle.NARROW_STANDALONE : TextStyle.NARROW);
                        }
                    }
                } else if (cCharAt == 'z') {
                    if (i13 > 4) {
                        throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                    }
                    if (i13 == 4) {
                        c(new t(TextStyle.FULL, false));
                    } else {
                        c(new t(TextStyle.SHORT, false));
                    }
                } else if (cCharAt == 'V') {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Pattern letter count must be 2: " + cCharAt);
                    }
                    c(new s(j$.time.temporal.r.f33386a, "ZoneId()"));
                } else if (cCharAt != 'v') {
                    String str2 = "+0000";
                    if (cCharAt == 'Z') {
                        if (i13 < 4) {
                            g("+HHMM", "+0000");
                        } else if (i13 == 4) {
                            f(TextStyle.FULL);
                        } else {
                            if (i13 != 5) {
                                throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                            }
                            g("+HH:MM:ss", "Z");
                        }
                    } else if (cCharAt == 'O') {
                        if (i13 == 1) {
                            f(TextStyle.SHORT);
                        } else {
                            if (i13 != 4) {
                                throw new IllegalArgumentException("Pattern letter count must be 1 or 4: " + cCharAt);
                            }
                            f(TextStyle.FULL);
                        }
                    } else if (cCharAt == 'X') {
                        if (i13 > 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        g(j.f33293d[i13 + (i13 == 1 ? 0 : 1)], "Z");
                    } else if (cCharAt == 'x') {
                        if (i13 > 5) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        if (i13 == 1) {
                            str2 = "+00";
                        } else if (i13 % 2 != 0) {
                            str2 = "+00:00";
                        }
                        g(j.f33293d[i13 + (i13 == 1 ? 0 : 1)], str2);
                    } else if (cCharAt != 'W') {
                        int i16 = i13;
                        if (cCharAt == 'w') {
                            if (i16 > 2) {
                                throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                            }
                            k(new r(cCharAt, i16, i16, 2, 0));
                        } else {
                            if (cCharAt != 'Y') {
                                throw new IllegalArgumentException("Unknown pattern letter: " + cCharAt);
                            }
                            if (i16 == 2) {
                                k(new r(cCharAt, i16, i16, 2, 0));
                            } else {
                                k(new r(cCharAt, i16, i16, 19, 0));
                            }
                        }
                    } else {
                        if (i13 > 1) {
                            throw new IllegalArgumentException("Too many pattern letters: " + cCharAt);
                        }
                        int i17 = i13;
                        k(new r(cCharAt, i17, i17, i17, 0));
                    }
                } else if (i13 == 1) {
                    c(new t(TextStyle.SHORT, true));
                } else {
                    if (i13 != 4) {
                        throw new IllegalArgumentException("Wrong number of  pattern letters: " + cCharAt);
                    }
                    c(new t(TextStyle.FULL, true));
                }
                i11 = i12 - 1;
            } else if (cCharAt == '\'') {
                int i18 = i11 + 1;
                int i19 = i18;
                while (i19 < str.length()) {
                    if (str.charAt(i19) == '\'') {
                        int i20 = i19 + 1;
                        if (i20 < str.length() && str.charAt(i20) == '\'') {
                            i19 = i20;
                        } else {
                            if (i19 < str.length()) {
                                throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                            }
                            strSubstring = str.substring(i18, i19);
                            if (strSubstring.isEmpty()) {
                                d('\'');
                            } else {
                                e(strSubstring.replace("''", "'"));
                            }
                            i11 = i19;
                        }
                    }
                    i19++;
                }
                if (i19 < str.length()) {
                    throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                }
                strSubstring = str.substring(i18, i19);
                if (strSubstring.isEmpty()) {
                    d('\'');
                } else {
                    e(strSubstring.replace("''", "'"));
                }
                i11 = i19;
            } else if (cCharAt == '[') {
                p();
            } else if (cCharAt == ']') {
                if (this.f33267a.f33268b == null) {
                    throw new IllegalArgumentException("Pattern invalid as it contains ] without previous [");
                }
                o();
            } else {
                if (cCharAt == '{' || cCharAt == '}' || cCharAt == '#') {
                    throw new IllegalArgumentException("Pattern includes reserved character: '" + cCharAt + "'");
                }
                d(cCharAt);
            }
            i11++;
        }
    }

    public final void p() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f33267a;
        dateTimeFormatterBuilder.f33272g = -1;
        this.f33267a = new DateTimeFormatterBuilder(dateTimeFormatterBuilder);
    }

    public final void o() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f33267a;
        if (dateTimeFormatterBuilder.f33268b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) dateTimeFormatterBuilder.c).size() > 0) {
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f33267a;
            C1903d c1903d = new C1903d(dateTimeFormatterBuilder2.c, dateTimeFormatterBuilder2.f33269d);
            this.f33267a = this.f33267a.f33268b;
            c(c1903d);
            return;
        }
        this.f33267a = this.f33267a.f33268b;
    }

    public final int c(e eVar) {
        Objects.requireNonNull(eVar, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f33267a;
        int i3 = dateTimeFormatterBuilder.f33270e;
        if (i3 > 0) {
            k kVar = new k(eVar, i3, dateTimeFormatterBuilder.f33271f);
            dateTimeFormatterBuilder.f33270e = 0;
            dateTimeFormatterBuilder.f33271f = (char) 0;
            eVar = kVar;
        }
        ((ArrayList) dateTimeFormatterBuilder.c).add(eVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f33267a;
        dateTimeFormatterBuilder2.f33272g = -1;
        return ((ArrayList) dateTimeFormatterBuilder2.c).size() - 1;
    }

    public final DateTimeFormatter q(B b10, Chronology chronology) {
        return r(Locale.getDefault(), b10, chronology);
    }

    public final DateTimeFormatter r(Locale locale, B b10, Chronology chronology) {
        Objects.requireNonNull(locale, Constants.LOCALE);
        while (this.f33267a.f33268b != null) {
            o();
        }
        return new DateTimeFormatter(new C1903d(this.c, false), locale, DecimalStyle.f33273d, b10, chronology, null);
    }
}
