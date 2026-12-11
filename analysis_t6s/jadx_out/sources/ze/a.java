package ze;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Map;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.BuddhistChronology;
import org.joda.time.chrono.GJChronology;
import org.joda.time.chrono.GregorianChronology;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.chrono.JulianChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends ve.a implements e, i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f39643d = new a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f39644e = new a(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f39645f = new a(2);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3) {
        super(26);
        this.c = i3;
    }

    @Override // ve.a, ze.e, ze.i
    public org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        DateTimeZone dateTimeZoneForTimeZone;
        switch (this.c) {
            case 0:
                if (aVar != null) {
                    return aVar;
                }
                Calendar calendar = (Calendar) obj;
                try {
                    dateTimeZoneForTimeZone = DateTimeZone.forTimeZone(calendar.getTimeZone());
                    break;
                } catch (IllegalArgumentException unused) {
                    dateTimeZoneForTimeZone = DateTimeZone.getDefault();
                }
                return b(calendar, dateTimeZoneForTimeZone);
            case 1:
            default:
                return super.a(obj, aVar);
            case 2:
                if (aVar != null) {
                    return aVar;
                }
                org.joda.time.a chronology = ((org.joda.time.g) obj).getChronology();
                Map map = org.joda.time.c.f36703a;
                return chronology == null ? ISOChronology.getInstance() : chronology;
        }
    }

    @Override // ve.a, ze.e, ze.i
    public org.joda.time.a b(Object obj, DateTimeZone dateTimeZone) {
        switch (this.c) {
            case 0:
                if (obj.getClass().getName().endsWith(".BuddhistCalendar")) {
                    return BuddhistChronology.getInstance(dateTimeZone);
                }
                if (!(obj instanceof GregorianCalendar)) {
                    return ISOChronology.getInstance(dateTimeZone);
                }
                long time = ((GregorianCalendar) obj).getGregorianChange().getTime();
                if (time == Long.MIN_VALUE) {
                    return GregorianChronology.getInstance(dateTimeZone);
                }
                return time == Long.MAX_VALUE ? JulianChronology.getInstance(dateTimeZone) : GJChronology.getInstance(dateTimeZone, time, 4);
            case 1:
            default:
                return super.b(obj, dateTimeZone);
            case 2:
                org.joda.time.a chronology = ((org.joda.time.g) obj).getChronology();
                if (chronology == null) {
                    return ISOChronology.getInstance(dateTimeZone);
                }
                if (chronology.getZone() == dateTimeZone) {
                    return chronology;
                }
                org.joda.time.a aVarWithZone = chronology.withZone(dateTimeZone);
                return aVarWithZone == null ? ISOChronology.getInstance(dateTimeZone) : aVarWithZone;
        }
    }

    @Override // ve.a, ze.e
    public final long f(Object obj, org.joda.time.a aVar) {
        switch (this.c) {
            case 0:
                return ((Calendar) obj).getTime().getTime();
            case 1:
                return ((Date) obj).getTime();
            default:
                return ((org.joda.time.g) obj).getMillis();
        }
    }

    @Override // ze.b
    public final Class h() {
        switch (this.c) {
            case 0:
                return Calendar.class;
            case 1:
                return Date.class;
            default:
                return org.joda.time.g.class;
        }
    }
}
