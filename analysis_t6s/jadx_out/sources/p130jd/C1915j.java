package p130jd;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import p082g1.a;
import p167n.B;

/* JADX INFO: renamed from: jd.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C1915j extends AbstractC1924t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33674a;

    static {
        new C1907b(C1915j.class, 6);
    }

    public C1915j(String str) {
        this.f33674a = h.b(str);
        try {
            u();
        } catch (ParseException e10) {
            throw new IllegalArgumentException("invalid date string: " + e10.getMessage());
        }
    }

    public static String t(int i3) {
        return i3 < 10 ? B.b(i3, "0") : Integer.toString(i3);
    }

    public static String z(String str) {
        String str2;
        StringBuilder sb2;
        char cCharAt;
        String strSubstring = str.substring(14);
        int i3 = 1;
        while (i3 < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i3)) && cCharAt <= '9') {
            i3++;
        }
        int i10 = i3 - 1;
        if (i10 > 3) {
            str2 = strSubstring.substring(0, 4) + strSubstring.substring(i3);
            sb2 = new StringBuilder();
        } else if (i10 == 1) {
            str2 = strSubstring.substring(0, i3) + "00" + strSubstring.substring(i3);
            sb2 = new StringBuilder();
        } else {
            if (i10 != 2) {
                return str;
            }
            str2 = strSubstring.substring(0, i3) + "0" + strSubstring.substring(i3);
            sb2 = new StringBuilder();
        }
        sb2.append(str.substring(0, 14));
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (!(abstractC1924t instanceof C1915j)) {
            return false;
        }
        return Arrays.equals(this.f33674a, ((C1915j) abstractC1924t).f33674a);
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33674a);
    }

    @Override // p130jd.AbstractC1924t
    public void i(a aVar, boolean z10) throws IOException {
        aVar.p(24, this.f33674a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public int n(boolean z10) {
        return a.i(this.f33674a.length, z10);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        return new T(this.f33674a);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        return new T(this.f33674a);
    }

    public final SimpleDateFormat s() {
        SimpleDateFormat simpleDateFormat;
        if (v()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSSz");
        } else if (x()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        } else {
            simpleDateFormat = w() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
        }
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:81:0x0204 A[Catch: all -> 0x0224, TryCatch #0 {all -> 0x0224, blocks: (B:79:0x01fc, B:81:0x0204, B:85:0x0220, B:84:0x021b, B:89:0x0228, B:90:0x0236, B:92:0x0238), top: B:97:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0219  */
    /* JADX WARN: Code duplicated, block: B:84:0x021b A[Catch: all -> 0x0224, TryCatch #0 {all -> 0x0224, blocks: (B:79:0x01fc, B:81:0x0204, B:85:0x0220, B:84:0x021b, B:89:0x0228, B:90:0x0236, B:92:0x0238), top: B:97:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0228 A[Catch: all -> 0x0224, TryCatch #0 {all -> 0x0224, blocks: (B:79:0x01fc, B:81:0x0204, B:85:0x0220, B:84:0x021b, B:89:0x0228, B:90:0x0236, B:92:0x0238), top: B:97:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0238 A[Catch: all -> 0x0224, DONT_GENERATE, TryCatch #0 {all -> 0x0224, blocks: (B:79:0x01fc, B:81:0x0204, B:85:0x0220, B:84:0x021b, B:89:0x0228, B:90:0x0236, B:92:0x0238), top: B:97:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Date u() throws ParseException {
        StringBuilder sb2;
        String strSubstring;
        String str;
        SimpleDateFormat simpleDateFormatS;
        SimpleTimeZone simpleTimeZone;
        Date date;
        Locale locale;
        HashMap map;
        Long lValueOf;
        long time;
        String strA = h.a(this.f33674a);
        if (!strA.endsWith("Z")) {
            if (strA.indexOf(45) > 0 || strA.indexOf(43) > 0) {
                String strA2 = h.a(this.f33674a);
                if (strA2.charAt(strA2.length() - 1) == 'Z') {
                    strA = strA2.substring(0, strA2.length() - 1) + "GMT+00:00";
                } else {
                    int length = strA2.length();
                    char cCharAt = strA2.charAt(length - 6);
                    if ((cCharAt == '-' || cCharAt == '+') && strA2.indexOf("GMT") == length - 9) {
                        strA = strA2;
                    } else {
                        int length2 = strA2.length();
                        int i3 = length2 - 5;
                        char cCharAt2 = strA2.charAt(i3);
                        if (cCharAt2 == '-' || cCharAt2 == '+') {
                            sb2 = new StringBuilder();
                            sb2.append(strA2.substring(0, i3));
                            sb2.append("GMT");
                            int i10 = length2 - 2;
                            sb2.append(strA2.substring(i3, i10));
                            sb2.append(":");
                            strSubstring = strA2.substring(i10);
                        } else {
                            int length3 = strA2.length() - 3;
                            char cCharAt3 = strA2.charAt(length3);
                            if (cCharAt3 == '-' || cCharAt3 == '+') {
                                strA = strA2.substring(0, length3) + "GMT" + strA2.substring(length3) + ":00";
                            } else {
                                sb2 = o.w(strA2);
                                TimeZone timeZone = TimeZone.getDefault();
                                int rawOffset = timeZone.getRawOffset();
                                if (rawOffset < 0) {
                                    str = "-";
                                    rawOffset = -rawOffset;
                                } else {
                                    str = MqttTopic.SINGLE_LEVEL_WILDCARD;
                                }
                                int i11 = rawOffset / 3600000;
                                int i12 = (rawOffset - (3600000 * i11)) / AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;
                                try {
                                    if (timeZone.useDaylightTime()) {
                                        if (v()) {
                                            strA2 = z(strA2);
                                        }
                                        if (timeZone.inDaylightTime(s().parse(strA2 + "GMT" + str + t(i11) + ":" + t(i12)))) {
                                            i11 += str.equals(MqttTopic.SINGLE_LEVEL_WILDCARD) ? 1 : -1;
                                        }
                                    }
                                } catch (ParseException unused) {
                                }
                                strSubstring = "GMT" + str + t(i11) + ":" + t(i12);
                            }
                        }
                        sb2.append(strSubstring);
                        strA = sb2.toString();
                    }
                }
                simpleDateFormatS = s();
            } else {
                if (v()) {
                    simpleDateFormatS = new SimpleDateFormat("yyyyMMddHHmmss.SSS");
                } else if (x()) {
                    simpleDateFormatS = new SimpleDateFormat("yyyyMMddHHmmss");
                } else {
                    simpleDateFormatS = w() ? new SimpleDateFormat("yyyyMMddHHmm") : new SimpleDateFormat("yyyyMMddHH");
                }
                simpleTimeZone = new SimpleTimeZone(0, TimeZone.getDefault().getID());
            }
            if (v()) {
                strA = z(strA);
            }
            date = simpleDateFormatS.parse(strA);
            HashMap map2 = o0.f33685a;
            locale = Locale.getDefault();
            if (locale == null) {
                return date;
            }
            map = o0.f33685a;
            synchronized (map) {
                try {
                    lValueOf = (Long) map.get(locale);
                    if (lValueOf == null) {
                        time = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                        if (time == 0) {
                            lValueOf = 0L;
                        } else {
                            lValueOf = Long.valueOf(time);
                        }
                        map.put(locale, lValueOf);
                    }
                    if (lValueOf != 0L) {
                        return new Date(date.getTime() - lValueOf.longValue());
                    }
                    return date;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (v()) {
            simpleDateFormatS = new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'");
        } else if (x()) {
            simpleDateFormatS = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        } else {
            simpleDateFormatS = w() ? new SimpleDateFormat("yyyyMMddHHmm'Z'") : new SimpleDateFormat("yyyyMMddHH'Z'");
        }
        simpleTimeZone = new SimpleTimeZone(0, "Z");
        simpleDateFormatS.setTimeZone(simpleTimeZone);
        if (v()) {
            strA = z(strA);
        }
        date = simpleDateFormatS.parse(strA);
        HashMap map3 = o0.f33685a;
        locale = Locale.getDefault();
        if (locale == null) {
            return date;
        }
        map = o0.f33685a;
        synchronized (map) {
            lValueOf = (Long) map.get(locale);
            if (lValueOf == null) {
                time = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                if (time == 0) {
                    lValueOf = 0L;
                } else {
                    lValueOf = Long.valueOf(time);
                }
                map.put(locale, lValueOf);
            }
            if (lValueOf != 0L) {
                return new Date(date.getTime() - lValueOf.longValue());
            }
            return date;
        }
    }

    public final boolean v() {
        int i3 = 0;
        while (true) {
            byte[] bArr = this.f33674a;
            if (i3 == bArr.length) {
                return false;
            }
            if (bArr[i3] == 46 && i3 == 14) {
                return true;
            }
            i3++;
        }
    }

    public final boolean w() {
        return y(10) && y(11);
    }

    public final boolean x() {
        return y(12) && y(13);
    }

    public final boolean y(int i3) {
        byte b10;
        byte[] bArr = this.f33674a;
        return bArr.length > i3 && (b10 = bArr[i3]) >= 48 && b10 <= 57;
    }

    public C1915j(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f33674a = bArr;
        if (!y(0) || !y(1) || !y(2) || !y(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }
}
