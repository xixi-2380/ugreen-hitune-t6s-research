package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;
import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f37062l = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long[] f37063m = {604800000, 86400000, 3600000, 60000, 1000};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f37064n = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f37067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37070i;
    public final String[] j;
    public final String k;

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public e(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7) {
        long j;
        super(ParsedResultType.CALENDAR, 15);
        this.c = str;
        try {
            this.f37065d = E1(str2);
            if (str3 == null) {
                if (str4 != null) {
                    Matcher matcher = f37062l.matcher(str4);
                    if (matcher.matches()) {
                        int i3 = 0;
                        j = 0;
                        while (true) {
                            long[] jArr = f37063m;
                            if (i3 >= jArr.length) {
                                break;
                            }
                            int i10 = i3 + 1;
                            String strGroup = matcher.group(i10);
                            if (strGroup != null) {
                                j += jArr[i3] * ((long) Integer.parseInt(strGroup));
                            }
                            i3 = i10;
                        }
                    } else {
                        j = -1;
                    }
                } else {
                    j = -1;
                }
                this.f37067f = j >= 0 ? this.f37065d + j : -1L;
            } else {
                try {
                    this.f37067f = E1(str3);
                } catch (ParseException e10) {
                    throw new IllegalArgumentException(e10.toString());
                }
            }
            this.f37066e = str2.length() == 8;
            this.f37068g = str3 != null && str3.length() == 8;
            this.f37069h = str5;
            this.f37070i = str6;
            this.j = strArr;
            this.k = str7;
        } catch (ParseException e11) {
            throw new IllegalArgumentException(e11.toString());
        }
    }

    public static long E1(String str) throws ParseException {
        if (!f37064n.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
        }
        long time = new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str.substring(0, 15)).getTime();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long j = time + ((long) gregorianCalendar.get(15));
        gregorianCalendar.setTime(new Date(j));
        return j + ((long) gregorianCalendar.get(16));
    }

    @Override // Ac.c
    public final String j1() {
        String str;
        StringBuilder sb2 = new StringBuilder(100);
        c.t1(sb2, this.c);
        long j = this.f37065d;
        String str2 = null;
        if (j < 0) {
            str = null;
        } else {
            str = (this.f37066e ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j));
        }
        c.t1(sb2, str);
        long j2 = this.f37067f;
        if (j2 >= 0) {
            str2 = (this.f37068g ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j2));
        }
        c.t1(sb2, str2);
        c.t1(sb2, this.f37069h);
        c.t1(sb2, this.f37070i);
        c.u1(this.j, sb2);
        c.t1(sb2, this.k);
        return sb2.toString();
    }
}
