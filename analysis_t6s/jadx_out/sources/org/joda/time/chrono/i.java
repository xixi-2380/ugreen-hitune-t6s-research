package org.joda.time.chrono;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.UnsupportedDurationField;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends org.joda.time.field.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36750b = 1;
    public final Serializable c;

    public i(BasicChronology basicChronology) {
        super(DateTimeFieldType.era());
        this.c = basicChronology;
    }

    @Override // org.joda.time.b
    public final int get(long j) {
        switch (this.f36750b) {
            case 0:
                return ((BasicChronology) this.c).getYear(j) <= 0 ? 0 : 1;
            default:
                return 1;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final String getAsText(int i3, Locale locale) {
        switch (this.f36750b) {
            case 0:
                return j.b(locale).f36754b[i3];
            default:
                return (String) this.c;
        }
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getDurationField() {
        switch (this.f36750b) {
            case 0:
                break;
        }
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final int getMaximumTextLength(Locale locale) {
        switch (this.f36750b) {
            case 0:
                return j.b(locale).k;
            default:
                return ((String) this.c).length();
        }
    }

    @Override // org.joda.time.b
    public final int getMaximumValue() {
        switch (this.f36750b) {
        }
        return 1;
    }

    @Override // org.joda.time.b
    public final int getMinimumValue() {
        switch (this.f36750b) {
            case 0:
                return 0;
            default:
                return 1;
        }
    }

    @Override // org.joda.time.b
    public final org.joda.time.d getRangeDurationField() {
        switch (this.f36750b) {
        }
        return null;
    }

    @Override // org.joda.time.b
    public final boolean isLenient() {
        switch (this.f36750b) {
        }
        return false;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundCeiling(long j) {
        switch (this.f36750b) {
            case 0:
                if (get(j) == 0) {
                    return ((BasicChronology) this.c).setYear(0L, 1);
                }
                return Long.MAX_VALUE;
            default:
                return Long.MAX_VALUE;
        }
    }

    @Override // org.joda.time.b
    public final long roundFloor(long j) {
        switch (this.f36750b) {
            case 0:
                if (get(j) == 1) {
                    return ((BasicChronology) this.c).setYear(0L, 1);
                }
                return Long.MIN_VALUE;
            default:
                return Long.MIN_VALUE;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfCeiling(long j) {
        switch (this.f36750b) {
            case 0:
                return roundFloor(j);
            default:
                return Long.MIN_VALUE;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfEven(long j) {
        switch (this.f36750b) {
            case 0:
                return roundFloor(j);
            default:
                return Long.MIN_VALUE;
        }
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long roundHalfFloor(long j) {
        switch (this.f36750b) {
            case 0:
                return roundFloor(j);
            default:
                return Long.MIN_VALUE;
        }
    }

    @Override // org.joda.time.b
    public final long set(long j, int i3) {
        switch (this.f36750b) {
            case 0:
                BasicChronology basicChronology = (BasicChronology) this.c;
                com.bumptech.glide.e.S(this, i3, 0, 1);
                return get(j) != i3 ? basicChronology.setYear(j, -basicChronology.getYear(j)) : j;
            default:
                com.bumptech.glide.e.S(this, i3, 1, 1);
                return j;
        }
    }

    public i(String str) {
        super(DateTimeFieldType.era());
        this.c = str;
    }

    @Override // org.joda.time.field.b, org.joda.time.b
    public final long set(long j, String str, Locale locale) {
        switch (this.f36750b) {
            case 0:
                Integer num = (Integer) j.b(locale).f36759h.get(str);
                if (num != null) {
                    return set(j, num.intValue());
                }
                throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
            default:
                if (((String) this.c).equals(str) || "1".equals(str)) {
                    return j;
                }
                throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
        }
    }
}
