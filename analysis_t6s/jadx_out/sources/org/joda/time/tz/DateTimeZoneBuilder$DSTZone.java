package org.joda.time.tz;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class DateTimeZoneBuilder$DSTZone extends DateTimeZone {
    private static final long serialVersionUID = 6941492635554961361L;
    final c iEndRecurrence;
    final int iStandardOffset;
    final c iStartRecurrence;

    public DateTimeZoneBuilder$DSTZone(String str, int i3, c cVar, c cVar2) {
        super(str);
        this.iStandardOffset = i3;
        this.iStartRecurrence = cVar;
        this.iEndRecurrence = cVar2;
    }

    private c findMatchingRecurrence(long j) {
        long jA;
        int i3 = this.iStandardOffset;
        c cVar = this.iStartRecurrence;
        c cVar2 = this.iEndRecurrence;
        try {
            jA = cVar.a(i3, cVar2.c, j);
        } catch (ArithmeticException | IllegalArgumentException unused) {
            jA = j;
        }
        try {
            j = cVar2.a(i3, cVar.c, j);
        } catch (ArithmeticException | IllegalArgumentException unused2) {
        }
        return jA > j ? cVar : cVar2;
    }

    public static DateTimeZoneBuilder$DSTZone readFrom(DataInput dataInput, String str) throws IOException {
        return new DateTimeZoneBuilder$DSTZone(str, (int) d.b(dataInput), c.c(dataInput), c.c(dataInput));
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateTimeZoneBuilder$DSTZone) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = (DateTimeZoneBuilder$DSTZone) obj;
            if (getID().equals(dateTimeZoneBuilder$DSTZone.getID()) && this.iStandardOffset == dateTimeZoneBuilder$DSTZone.iStandardOffset && this.iStartRecurrence.equals(dateTimeZoneBuilder$DSTZone.iStartRecurrence) && this.iEndRecurrence.equals(dateTimeZoneBuilder$DSTZone.iEndRecurrence)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j) {
        return findMatchingRecurrence(j).f36912b;
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j) {
        return this.iStandardOffset + findMatchingRecurrence(j).c;
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j) {
        return this.iStandardOffset;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j) {
        long jA;
        int i3 = this.iStandardOffset;
        c cVar = this.iStartRecurrence;
        c cVar2 = this.iEndRecurrence;
        try {
            jA = cVar.a(i3, cVar2.c, j);
            if (j > 0 && jA < 0) {
                jA = j;
            }
        } catch (ArithmeticException | IllegalArgumentException unused) {
        }
        try {
            long jA2 = cVar2.a(i3, cVar.c, j);
            if (j <= 0 || jA2 >= 0) {
                j = jA2;
            }
        } catch (ArithmeticException | IllegalArgumentException unused2) {
        }
        return jA > j ? j : jA;
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j) {
        long jB;
        long j2 = j + 1;
        int i3 = this.iStandardOffset;
        c cVar = this.iStartRecurrence;
        c cVar2 = this.iEndRecurrence;
        try {
            jB = cVar.b(i3, cVar2.c, j2);
            if (j2 < 0 && jB > 0) {
                jB = j2;
            }
        } catch (ArithmeticException | IllegalArgumentException unused) {
        }
        try {
            long jB2 = cVar2.b(i3, cVar.c, j2);
            if (j2 >= 0 || jB2 <= 0) {
                j2 = jB2;
            }
        } catch (ArithmeticException | IllegalArgumentException unused2) {
        }
        if (jB <= j2) {
            jB = j2;
        }
        return jB - 1;
    }

    public void writeTo(DataOutput dataOutput) throws IOException {
        d.c(dataOutput, this.iStandardOffset);
        this.iStartRecurrence.e(dataOutput);
        this.iEndRecurrence.e(dataOutput);
    }
}
