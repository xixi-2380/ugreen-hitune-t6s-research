package ye;

import org.joda.convert.ToString;
import org.joda.time.Duration;
import org.joda.time.Period;
import org.joda.time.format.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements org.joda.time.f {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof org.joda.time.f) && getMillis() == ((org.joda.time.f) obj).getMillis();
    }

    public int hashCode() {
        long millis = getMillis();
        return (int) (millis ^ (millis >>> 32));
    }

    public boolean isEqual(org.joda.time.f fVar) {
        if (fVar == null) {
            fVar = Duration.ZERO;
        }
        return compareTo(fVar) == 0;
    }

    public boolean isLongerThan(org.joda.time.f fVar) {
        if (fVar == null) {
            fVar = Duration.ZERO;
        }
        return compareTo(fVar) > 0;
    }

    public boolean isShorterThan(org.joda.time.f fVar) {
        if (fVar == null) {
            fVar = Duration.ZERO;
        }
        return compareTo(fVar) < 0;
    }

    public Duration toDuration() {
        return new Duration(getMillis());
    }

    public Period toPeriod() {
        return new Period(getMillis());
    }

    @ToString
    public String toString() {
        long millis = getMillis();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        boolean z10 = millis < 0;
        int i3 = (int) millis;
        if (i3 == millis) {
            u.b(stringBuffer, i3);
        } else {
            int i10 = u.f36837b;
            stringBuffer.append(Long.toString(millis));
        }
        while (true) {
            int i11 = 3;
            if (stringBuffer.length() >= (z10 ? 7 : 6)) {
                break;
            }
            if (!z10) {
                i11 = 2;
            }
            stringBuffer.insert(i11, "0");
        }
        if ((millis / 1000) * 1000 == millis) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, ".");
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.f fVar) {
        long millis = getMillis();
        long millis2 = fVar.getMillis();
        if (millis < millis2) {
            return -1;
        }
        return millis > millis2 ? 1 : 0;
    }
}
