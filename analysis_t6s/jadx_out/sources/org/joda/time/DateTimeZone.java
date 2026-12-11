package org.joda.time;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.apache.commons.codec.language.Soundex;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.BaseChronology;
import org.joda.time.format.C2163b;
import org.joda.time.format.m;
import org.joda.time.format.u;
import org.joda.time.tz.FixedDateTimeZone;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class DateTimeZone implements Serializable {
    private static final int MAX_MILLIS = 86399999;
    public static final DateTimeZone UTC = new FixedDateTimeZone("UTC", "UTC", 0, 0);
    private static Set<String> cAvailableIDs = null;
    private static volatile DateTimeZone cDefault = null;
    private static org.joda.time.tz.f cNameProvider = null;
    private static C2163b cOffsetFormatter = null;
    private static org.joda.time.tz.g cProvider = null;
    private static Map<String, String> cZoneIdConversion = null;
    private static Map<String, SoftReference<DateTimeZone>> iFixedOffsetCache = null;
    private static final long serialVersionUID = 5546345482340108586L;
    private final String iID;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Stub implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;
        private transient String iID;

        public Stub(String str) {
            this.iID = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            this.iID = objectInputStream.readUTF();
        }

        private Object readResolve() throws ObjectStreamException {
            return DateTimeZone.forID(this.iID);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeUTF(this.iID);
        }
    }

    static {
        setProvider0(null);
        setNameProvider0(null);
    }

    public DateTimeZone(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        this.iID = str;
    }

    private static synchronized DateTimeZone fixedOffsetZone(String str, int i3) {
        DateTimeZone dateTimeZone;
        try {
            if (i3 == 0) {
                return UTC;
            }
            if (iFixedOffsetCache == null) {
                iFixedOffsetCache = new HashMap();
            }
            SoftReference<DateTimeZone> softReference = iFixedOffsetCache.get(str);
            if (softReference != null && (dateTimeZone = softReference.get()) != null) {
                return dateTimeZone;
            }
            FixedDateTimeZone fixedDateTimeZone = new FixedDateTimeZone(str, null, i3, i3);
            iFixedOffsetCache.put(str, new SoftReference<>(fixedDateTimeZone));
            return fixedDateTimeZone;
        } catch (Throwable th) {
            throw th;
        }
    }

    @FromString
    public static DateTimeZone forID(String str) {
        if (str == null) {
            return getDefault();
        }
        if (str.equals("UTC")) {
            return UTC;
        }
        DateTimeZone dateTimeZoneA = cProvider.a(str);
        if (dateTimeZoneA != null) {
            return dateTimeZoneA;
        }
        if (!str.startsWith(MqttTopic.SINGLE_LEVEL_WILDCARD) && !str.startsWith("-")) {
            throw new IllegalArgumentException(o.C("The datetime zone id '", str, "' is not recognised"));
        }
        int offset = parseOffset(str);
        return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
    }

    public static DateTimeZone forOffsetHours(int i3) throws IllegalArgumentException {
        return forOffsetHoursMinutes(i3, 0);
    }

    public static DateTimeZone forOffsetHoursMinutes(int i3, int i10) throws IllegalArgumentException {
        if (i3 == 0 && i10 == 0) {
            return UTC;
        }
        if (i3 < -23 || i3 > 23) {
            throw new IllegalArgumentException(B.b(i3, "Hours out of range: "));
        }
        if (i10 < -59 || i10 > 59) {
            throw new IllegalArgumentException(B.b(i10, "Minutes out of range: "));
        }
        if (i3 > 0 && i10 < 0) {
            throw new IllegalArgumentException(B.b(i10, "Positive hours must not have negative minutes: "));
        }
        int i11 = i3 * 60;
        try {
            return forOffsetMillis(com.bumptech.glide.e.I(i11 < 0 ? i11 - Math.abs(i10) : i11 + i10, AlcsConstUtils.HEARTBEAT_DEFAULT_TIME));
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("Offset is too large");
        }
    }

    public static DateTimeZone forOffsetMillis(int i3) {
        if (i3 < -86399999 || i3 > MAX_MILLIS) {
            throw new IllegalArgumentException(B.b(i3, "Millis out of range: "));
        }
        return fixedOffsetZone(printOffset(i3), i3);
    }

    public static DateTimeZone forTimeZone(TimeZone timeZone) {
        if (timeZone == null) {
            return getDefault();
        }
        String id2 = timeZone.getID();
        if (id2.equals("UTC")) {
            return UTC;
        }
        String convertedId = getConvertedId(id2);
        DateTimeZone dateTimeZoneA = convertedId != null ? cProvider.a(convertedId) : null;
        if (dateTimeZoneA == null) {
            dateTimeZoneA = cProvider.a(id2);
        }
        if (dateTimeZoneA != null) {
            return dateTimeZoneA;
        }
        if (convertedId == null) {
            String id3 = timeZone.getID();
            if (id3.startsWith("GMT+") || id3.startsWith("GMT-")) {
                int offset = parseOffset(id3.substring(3));
                return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
            }
        }
        throw new IllegalArgumentException(o.C("The datetime zone id '", id2, "' is not recognised"));
    }

    public static Set<String> getAvailableIDs() {
        return cAvailableIDs;
    }

    private static synchronized String getConvertedId(String str) {
        Map map;
        try {
            Map<String, String> map2 = cZoneIdConversion;
            map = map2;
            if (map2 == null) {
                HashMap map3 = new HashMap();
                map3.put("GMT", "UTC");
                map3.put("WET", "WET");
                map3.put("CET", "CET");
                map3.put("MET", "CET");
                map3.put("ECT", "CET");
                map3.put("EET", "EET");
                map3.put("MIT", "Pacific/Apia");
                map3.put("HST", "Pacific/Honolulu");
                map3.put("AST", "America/Anchorage");
                map3.put("PST", "America/Los_Angeles");
                map3.put("MST", "America/Denver");
                map3.put("PNT", "America/Phoenix");
                map3.put("CST", "America/Chicago");
                map3.put("EST", "America/New_York");
                map3.put("IET", "America/Indiana/Indianapolis");
                map3.put("PRT", "America/Puerto_Rico");
                map3.put("CNT", "America/St_Johns");
                map3.put("AGT", "America/Argentina/Buenos_Aires");
                map3.put("BET", "America/Sao_Paulo");
                map3.put("ART", "Africa/Cairo");
                map3.put("CAT", "Africa/Harare");
                map3.put("EAT", "Africa/Addis_Ababa");
                map3.put("NET", "Asia/Yerevan");
                map3.put("PLT", "Asia/Karachi");
                map3.put("IST", "Asia/Kolkata");
                map3.put("BST", "Asia/Dhaka");
                map3.put("VST", "Asia/Ho_Chi_Minh");
                map3.put("CTT", "Asia/Shanghai");
                map3.put("JST", "Asia/Tokyo");
                map3.put("ACT", "Australia/Darwin");
                map3.put("AET", "Australia/Sydney");
                map3.put("SST", "Pacific/Guadalcanal");
                map3.put("NST", "Pacific/Auckland");
                cZoneIdConversion = map3;
                map = map3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) map.get(str);
    }

    public static DateTimeZone getDefault() {
        DateTimeZone dateTimeZoneForTimeZone;
        DateTimeZone dateTimeZone = cDefault;
        if (dateTimeZone != null) {
            return dateTimeZone;
        }
        synchronized (DateTimeZone.class) {
            dateTimeZoneForTimeZone = cDefault;
            if (dateTimeZoneForTimeZone == null) {
                dateTimeZoneForTimeZone = null;
                try {
                    String property = System.getProperty("user.timezone");
                    if (property != null) {
                        dateTimeZoneForTimeZone = forID(property);
                    }
                } catch (RuntimeException unused) {
                }
                if (dateTimeZoneForTimeZone == null) {
                    try {
                        dateTimeZoneForTimeZone = forTimeZone(TimeZone.getDefault());
                    } catch (IllegalArgumentException unused2) {
                    }
                }
                if (dateTimeZoneForTimeZone == null) {
                    dateTimeZoneForTimeZone = UTC;
                }
                cDefault = dateTimeZoneForTimeZone;
            }
        }
        return dateTimeZoneForTimeZone;
    }

    private static org.joda.time.tz.f getDefaultNameProvider() {
        org.joda.time.tz.f fVar = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property != null) {
                try {
                    fVar = (org.joda.time.tz.f) Class.forName(property).newInstance();
                } catch (Exception e10) {
                    Thread threadCurrentThread = Thread.currentThread();
                    threadCurrentThread.getThreadGroup().uncaughtException(threadCurrentThread, e10);
                }
            }
        } catch (SecurityException unused) {
        }
        if (fVar != null) {
            return fVar;
        }
        org.joda.time.tz.e eVar = new org.joda.time.tz.e();
        eVar.f36913a = new HashMap(7);
        return eVar;
    }

    private static org.joda.time.tz.g getDefaultProvider() {
        org.joda.time.tz.g jVar = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Provider");
            if (property != null) {
                try {
                    jVar = (org.joda.time.tz.g) Class.forName(property).newInstance();
                } catch (Exception e10) {
                    Thread threadCurrentThread = Thread.currentThread();
                    threadCurrentThread.getThreadGroup().uncaughtException(threadCurrentThread, e10);
                }
            }
        } catch (SecurityException unused) {
        }
        if (jVar == null) {
            try {
                jVar = new org.joda.time.tz.j();
            } catch (Exception e11) {
                Thread threadCurrentThread2 = Thread.currentThread();
                threadCurrentThread2.getThreadGroup().uncaughtException(threadCurrentThread2, e11);
            }
        }
        return jVar == null ? new org.joda.time.tz.h() : jVar;
    }

    public static org.joda.time.tz.f getNameProvider() {
        return cNameProvider;
    }

    public static org.joda.time.tz.g getProvider() {
        return cProvider;
    }

    private static synchronized C2163b offsetFormatter() {
        try {
            if (cOffsetFormatter == null) {
                z zVar = new z(10);
                zVar.B(new m(null, null, true, 4));
                cOffsetFormatter = zVar.p0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return cOffsetFormatter;
    }

    private static int parseOffset(String str) {
        return -((int) offsetFormatter().h(new BaseChronology() { // from class: org.joda.time.DateTimeZone.1
            private static final long serialVersionUID = -3128740902654445468L;

            @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
            public DateTimeZone getZone() {
                return null;
            }

            @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
            public String toString() {
                return getClass().getName();
            }

            @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
            public a withUTC() {
                return this;
            }

            @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
            public a withZone(DateTimeZone dateTimeZone) {
                return this;
            }
        }).c(str));
    }

    private static String printOffset(int i3) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i3 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append(Soundex.SILENT_MARKER);
            i3 = -i3;
        }
        int i10 = i3 / 3600000;
        u.a(stringBuffer, i10, 2);
        int i11 = i3 - (i10 * 3600000);
        int i12 = i11 / AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;
        stringBuffer.append(':');
        u.a(stringBuffer, i12, 2);
        int i13 = i11 - (i12 * AlcsConstUtils.HEARTBEAT_DEFAULT_TIME);
        if (i13 == 0) {
            return stringBuffer.toString();
        }
        int i14 = i13 / 1000;
        stringBuffer.append(':');
        u.a(stringBuffer, i14, 2);
        int i15 = i13 - (i14 * 1000);
        if (i15 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        u.a(stringBuffer, i15, 3);
        return stringBuffer.toString();
    }

    public static void setDefault(DateTimeZone dateTimeZone) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setDefault"));
        }
        if (dateTimeZone == null) {
            throw new IllegalArgumentException("The datetime zone must not be null");
        }
        synchronized (DateTimeZone.class) {
            cDefault = dateTimeZone;
        }
    }

    public static void setNameProvider(org.joda.time.tz.f fVar) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setNameProvider"));
        }
        setNameProvider0(fVar);
    }

    private static void setNameProvider0(org.joda.time.tz.f fVar) {
        if (fVar == null) {
            fVar = getDefaultNameProvider();
        }
        cNameProvider = fVar;
    }

    public static void setProvider(org.joda.time.tz.g gVar) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setProvider"));
        }
        setProvider0(gVar);
    }

    private static void setProvider0(org.joda.time.tz.g gVar) {
        if (gVar == null) {
            gVar = getDefaultProvider();
        }
        Set<String> setB = gVar.b();
        if (setB == null || setB.size() == 0) {
            throw new IllegalArgumentException("The provider doesn't have any available ids");
        }
        if (!setB.contains("UTC")) {
            throw new IllegalArgumentException("The provider doesn't support UTC");
        }
        if (!UTC.equals(gVar.a("UTC"))) {
            throw new IllegalArgumentException("Invalid UTC zone provided");
        }
        cProvider = gVar;
        cAvailableIDs = setB;
    }

    public long adjustOffset(long j, boolean z10) {
        long j2 = j - 10800000;
        long offset = getOffset(j2);
        long offset2 = getOffset(10800000 + j);
        if (offset <= offset2) {
            return j;
        }
        long j3 = offset - offset2;
        long jNextTransition = nextTransition(j2);
        long j9 = jNextTransition - j3;
        long j10 = jNextTransition + j3;
        if (j < j9 || j >= j10) {
            return j;
        }
        if (j - j9 >= j3) {
            return z10 ? j : j - j3;
        }
        return z10 ? j + j3 : j;
    }

    public long convertLocalToUTC(long j, boolean z10, long j2) {
        int offset = getOffset(j2);
        long j3 = j - ((long) offset);
        return getOffset(j3) == offset ? j3 : convertLocalToUTC(j, z10);
    }

    public long convertUTCToLocal(long j) {
        long offset = getOffset(j);
        long j2 = j + offset;
        if ((j ^ j2) >= 0 || (j ^ offset) < 0) {
            return j2;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract boolean equals(Object obj);

    @ToString
    public final String getID() {
        return this.iID;
    }

    public long getMillisKeepLocal(DateTimeZone dateTimeZone, long j) {
        if (dateTimeZone == null) {
            dateTimeZone = getDefault();
        }
        DateTimeZone dateTimeZone2 = dateTimeZone;
        return dateTimeZone2 == this ? j : dateTimeZone2.convertLocalToUTC(convertUTCToLocal(j), false, j);
    }

    public final String getName(long j) {
        return getName(j, null);
    }

    public abstract String getNameKey(long j);

    public abstract int getOffset(long j);

    public final int getOffset(g gVar) {
        if (gVar != null) {
            return getOffset(gVar.getMillis());
        }
        Map map = c.f36703a;
        return getOffset(System.currentTimeMillis());
    }

    public int getOffsetFromLocal(long j) {
        int offset = getOffset(j);
        long j2 = j - ((long) offset);
        int offset2 = getOffset(j2);
        if (offset != offset2) {
            if (offset - offset2 < 0 && nextTransition(j2) != nextTransition(j - ((long) offset2))) {
                return offset;
            }
        } else if (offset >= 0) {
            long jPreviousTransition = previousTransition(j2);
            if (jPreviousTransition < j2) {
                int offset3 = getOffset(jPreviousTransition);
                if (j2 - jPreviousTransition <= offset3 - offset) {
                    return offset3;
                }
            }
        }
        return offset2;
    }

    public final String getShortName(long j) {
        return getShortName(j, null);
    }

    public abstract int getStandardOffset(long j);

    public int hashCode() {
        return getID().hashCode() + 57;
    }

    public abstract boolean isFixed();

    public boolean isLocalDateTimeGap(LocalDateTime localDateTime) {
        if (isFixed()) {
            return false;
        }
        try {
            localDateTime.toDateTime(this);
            return false;
        } catch (IllegalInstantException unused) {
            return true;
        }
    }

    public boolean isStandardOffset(long j) {
        return getOffset(j) == getStandardOffset(j);
    }

    public abstract long nextTransition(long j);

    public abstract long previousTransition(long j);

    public String toString() {
        return getID();
    }

    public TimeZone toTimeZone() {
        return DesugarTimeZone.getTimeZone(this.iID);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new Stub(this.iID);
    }

    public String getName(long j, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j);
        if (nameKey == null) {
            return this.iID;
        }
        String[] strArrA = ((org.joda.time.tz.e) cNameProvider).a(this.iID, nameKey, locale);
        String str = strArrA == null ? null : strArrA[1];
        return str != null ? str : printOffset(getOffset(j));
    }

    public String getShortName(long j, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j);
        if (nameKey == null) {
            return this.iID;
        }
        String[] strArrA = ((org.joda.time.tz.e) cNameProvider).a(this.iID, nameKey, locale);
        String str = strArrA == null ? null : strArrA[0];
        return str != null ? str : printOffset(getOffset(j));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public long convertLocalToUTC(long j, boolean z10) {
        int offset = getOffset(j);
        long j2 = j - ((long) offset);
        int offset2 = getOffset(j2);
        if (offset == offset2 || (!z10 && offset >= 0)) {
            offset = offset2;
        } else {
            long jNextTransition = nextTransition(j2);
            if (jNextTransition == j2) {
                jNextTransition = Long.MAX_VALUE;
            }
            long j3 = j - ((long) offset2);
            long jNextTransition2 = nextTransition(j3);
            if (jNextTransition == (jNextTransition2 != j3 ? jNextTransition2 : Long.MAX_VALUE)) {
                offset = offset2;
            } else if (z10) {
                throw new IllegalInstantException(j, getID());
            }
        }
        long j9 = offset;
        long j10 = j - j9;
        if ((j ^ j10) >= 0 || (j ^ j9) >= 0) {
            return j10;
        }
        throw new ArithmeticException("Subtracting time zone offset caused overflow");
    }
}
