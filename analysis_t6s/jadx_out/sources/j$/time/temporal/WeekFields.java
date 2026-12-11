package j$.time.temporal;

import com.facebook.hermes.intl.Constants;
import j$.time.DayOfWeek;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class WeekFields implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConcurrentMap f33361g = new ConcurrentHashMap(4, 0.75f, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f33362h;
    private static final long serialVersionUID = -1177360819670808121L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DayOfWeek f33363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33364b;
    public final transient v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient v f33365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient v f33366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient v f33367f;

    static {
        new WeekFields(DayOfWeek.MONDAY, 4);
        a(DayOfWeek.SUNDAY, 1);
        f33362h = j.f33379d;
    }

    public static WeekFields of(Locale locale) {
        Objects.requireNonNull(locale, Constants.LOCALE);
        Calendar calendar = Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry()));
        return a(DayOfWeek.f33148a[((((int) (((long) (calendar.getFirstDayOfWeek() - 1)) % 7)) + 7) + DayOfWeek.SUNDAY.ordinal()) % 7], calendar.getMinimalDaysInFirstWeek());
    }

    public static WeekFields a(DayOfWeek dayOfWeek, int i3) {
        String str = dayOfWeek.toString() + i3;
        ConcurrentMap concurrentMap = f33361g;
        WeekFields weekFields = (WeekFields) concurrentMap.get(str);
        if (weekFields != null) {
            return weekFields;
        }
        concurrentMap.putIfAbsent(str, new WeekFields(dayOfWeek, i3));
        return (WeekFields) concurrentMap.get(str);
    }

    public WeekFields(DayOfWeek dayOfWeek, int i3) {
        b bVar = b.DAYS;
        b bVar2 = b.WEEKS;
        this.c = new v("DayOfWeek", this, bVar, bVar2, v.f33395f);
        this.f33365d = new v("WeekOfMonth", this, bVar2, b.MONTHS, v.f33396g);
        i iVar = j.f33379d;
        this.f33366e = new v("WeekOfWeekBasedYear", this, bVar2, iVar, v.f33398i);
        this.f33367f = new v("WeekBasedYear", this, iVar, b.FOREVER, a.YEAR.f33369b);
        Objects.requireNonNull(dayOfWeek, "firstDayOfWeek");
        if (i3 < 1 || i3 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.f33363a = dayOfWeek;
        this.f33364b = i3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.f33363a == null) {
            throw new InvalidObjectException("firstDayOfWeek is null");
        }
        int i3 = this.f33364b;
        if (i3 < 1 || i3 > 7) {
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return a(this.f33363a, this.f33364b);
        } catch (IllegalArgumentException e10) {
            throw new InvalidObjectException("Invalid serialized WeekFields: " + e10.getMessage());
        }
    }

    public DayOfWeek getFirstDayOfWeek() {
        return this.f33363a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WeekFields) && hashCode() == obj.hashCode();
    }

    public final int hashCode() {
        return (this.f33363a.ordinal() * 7) + this.f33364b;
    }

    public final String toString() {
        return "WeekFields[" + this.f33363a + "," + this.f33364b + "]";
    }
}
