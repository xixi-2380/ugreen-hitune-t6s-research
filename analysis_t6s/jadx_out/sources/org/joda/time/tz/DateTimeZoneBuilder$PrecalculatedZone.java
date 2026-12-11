package org.joda.time.tz;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class DateTimeZoneBuilder$PrecalculatedZone extends DateTimeZone {
    private static final long serialVersionUID = 7811976468055766265L;
    private final String[] iNameKeys;
    private final int[] iStandardOffsets;
    private final DateTimeZoneBuilder$DSTZone iTailZone;
    private final long[] iTransitions;
    private final int[] iWallOffsets;

    private DateTimeZoneBuilder$PrecalculatedZone(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone) {
        super(str);
        this.iTransitions = jArr;
        this.iWallOffsets = iArr;
        this.iStandardOffsets = iArr2;
        this.iNameKeys = strArr;
        this.iTailZone = dateTimeZoneBuilder$DSTZone;
    }

    public static DateTimeZoneBuilder$PrecalculatedZone create(String str, boolean z10, ArrayList<Object> arrayList, DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone) {
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone2;
        int i3;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalArgumentException();
        }
        long[] jArr = new long[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        String[] strArr = new String[size];
        int i10 = 0;
        if (size > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
        String[] strArr2 = new String[5];
        for (String[] strArr3 : new DateFormatSymbols(Locale.ENGLISH).getZoneStrings()) {
            if (strArr3 != null && strArr3.length == 5) {
                if (str.equals(strArr3[0])) {
                    strArr2 = strArr3;
                }
            }
        }
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        while (i10 < size - 1) {
            String str2 = strArr[i10];
            int i11 = i10 + 1;
            String str3 = strArr[i11];
            long j = iArr[i10];
            long j2 = iArr[i11];
            int i12 = size;
            int i13 = i10;
            long j3 = iArr2[i10];
            long j9 = iArr2[i11];
            Period period = new Period(jArr[i13], jArr[i11], PeriodType.yearMonthDay(), instanceUTC);
            ISOChronology iSOChronology = instanceUTC;
            if (j != j2 && j3 == j9 && str2.equals(str3) && period.getYears() == 0 && period.getMonths() > 4 && period.getMonths() < 8 && str2.equals(strArr2[2]) && str2.equals(strArr2[4])) {
                if (((Boolean) i.f36914a.get()).booleanValue()) {
                    System.out.println("Fixing duplicate name key - " + str3);
                    System.out.println("     - " + new DateTime(jArr[i13], iSOChronology) + " - " + new DateTime(jArr[i11], iSOChronology));
                }
                if (j > j2) {
                    strArr[i13] = str2.concat("-Summer").intern();
                } else {
                    if (j < j2) {
                        strArr[i11] = (str3 + "-Summer").intern();
                        i3 = i11;
                    }
                    i10 = i3 + 1;
                    strArr = strArr;
                    instanceUTC = iSOChronology;
                    iArr = iArr;
                    iArr2 = iArr2;
                    size = i12;
                }
            } else {
                iArr = iArr;
                iArr2 = iArr2;
                strArr = strArr;
            }
            i3 = i13;
            i10 = i3 + 1;
            strArr = strArr;
            instanceUTC = iSOChronology;
            iArr = iArr;
            iArr2 = iArr2;
            size = i12;
        }
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        String[] strArr4 = strArr;
        if (dateTimeZoneBuilder$DSTZone == null || !dateTimeZoneBuilder$DSTZone.iStartRecurrence.f36912b.equals(dateTimeZoneBuilder$DSTZone.iEndRecurrence.f36912b)) {
            dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$DSTZone;
        } else {
            if (((Boolean) i.f36914a.get()).booleanValue()) {
                System.out.println("Fixing duplicate recurrent name key - " + dateTimeZoneBuilder$DSTZone.iStartRecurrence.f36912b);
            }
            dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$DSTZone.iStartRecurrence.c > 0 ? new DateTimeZoneBuilder$DSTZone(dateTimeZoneBuilder$DSTZone.getID(), dateTimeZoneBuilder$DSTZone.iStandardOffset, dateTimeZoneBuilder$DSTZone.iStartRecurrence.d(), dateTimeZoneBuilder$DSTZone.iEndRecurrence) : new DateTimeZoneBuilder$DSTZone(dateTimeZoneBuilder$DSTZone.getID(), dateTimeZoneBuilder$DSTZone.iStandardOffset, dateTimeZoneBuilder$DSTZone.iStartRecurrence, dateTimeZoneBuilder$DSTZone.iEndRecurrence.d());
        }
        return new DateTimeZoneBuilder$PrecalculatedZone(z10 ? str : "", jArr, iArr3, iArr4, strArr4, dateTimeZoneBuilder$DSTZone2);
    }

    public static DateTimeZoneBuilder$PrecalculatedZone readFrom(DataInput dataInput, String str) throws IOException {
        int unsignedByte;
        int unsignedShort = dataInput.readUnsignedShort();
        String[] strArr = new String[unsignedShort];
        for (int i3 = 0; i3 < unsignedShort; i3++) {
            strArr[i3] = dataInput.readUTF();
        }
        int i10 = dataInput.readInt();
        long[] jArr = new long[i10];
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        String[] strArr2 = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = d.b(dataInput);
            iArr[i11] = (int) d.b(dataInput);
            iArr2[i11] = (int) d.b(dataInput);
            if (unsignedShort < 256) {
                try {
                    unsignedByte = dataInput.readUnsignedByte();
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw new IOException("Invalid encoding");
                }
            } else {
                unsignedByte = dataInput.readUnsignedShort();
            }
            strArr2[i11] = strArr[unsignedByte];
        }
        return new DateTimeZoneBuilder$PrecalculatedZone(str, jArr, iArr, iArr2, strArr2, dataInput.readBoolean() ? DateTimeZoneBuilder$DSTZone.readFrom(dataInput, str) : null);
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateTimeZoneBuilder$PrecalculatedZone) {
            DateTimeZoneBuilder$PrecalculatedZone dateTimeZoneBuilder$PrecalculatedZone = (DateTimeZoneBuilder$PrecalculatedZone) obj;
            if (getID().equals(dateTimeZoneBuilder$PrecalculatedZone.getID()) && Arrays.equals(this.iTransitions, dateTimeZoneBuilder$PrecalculatedZone.iTransitions) && Arrays.equals(this.iNameKeys, dateTimeZoneBuilder$PrecalculatedZone.iNameKeys) && Arrays.equals(this.iWallOffsets, dateTimeZoneBuilder$PrecalculatedZone.iWallOffsets) && Arrays.equals(this.iStandardOffsets, dateTimeZoneBuilder$PrecalculatedZone.iStandardOffsets)) {
                DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
                DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$PrecalculatedZone.iTailZone;
                if (dateTimeZoneBuilder$DSTZone != null ? dateTimeZoneBuilder$DSTZone.equals(dateTimeZoneBuilder$DSTZone2) : dateTimeZoneBuilder$DSTZone2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch >= 0) {
            return this.iNameKeys[iBinarySearch];
        }
        int i3 = ~iBinarySearch;
        if (i3 < jArr.length) {
            return i3 > 0 ? this.iNameKeys[i3 - 1] : "UTC";
        }
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        return dateTimeZoneBuilder$DSTZone == null ? this.iNameKeys[i3 - 1] : dateTimeZoneBuilder$DSTZone.getNameKey(j);
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch >= 0) {
            return this.iWallOffsets[iBinarySearch];
        }
        int i3 = ~iBinarySearch;
        if (i3 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            return dateTimeZoneBuilder$DSTZone == null ? this.iWallOffsets[i3 - 1] : dateTimeZoneBuilder$DSTZone.getOffset(j);
        }
        if (i3 > 0) {
            return this.iWallOffsets[i3 - 1];
        }
        return 0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch >= 0) {
            return this.iStandardOffsets[iBinarySearch];
        }
        int i3 = ~iBinarySearch;
        if (i3 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            return dateTimeZoneBuilder$DSTZone == null ? this.iStandardOffsets[i3 - 1] : dateTimeZoneBuilder$DSTZone.getStandardOffset(j);
        }
        if (i3 > 0) {
            return this.iStandardOffsets[i3 - 1];
        }
        return 0;
    }

    public boolean isCachable() {
        if (this.iTailZone != null) {
            return true;
        }
        long[] jArr = this.iTransitions;
        if (jArr.length <= 1) {
            return false;
        }
        double d10 = 0.0d;
        int i3 = 0;
        for (int i10 = 1; i10 < jArr.length; i10++) {
            long j = jArr[i10] - jArr[i10 - 1];
            if (j < 63158400000L) {
                d10 += j;
                i3++;
            }
        }
        return i3 > 0 && (d10 / ((double) i3)) / 8.64E7d >= 25.0d;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        int i3 = iBinarySearch >= 0 ? iBinarySearch + 1 : ~iBinarySearch;
        if (i3 < jArr.length) {
            return jArr[i3];
        }
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        if (dateTimeZoneBuilder$DSTZone == null) {
            return j;
        }
        long j2 = jArr[jArr.length - 1];
        if (j < j2) {
            j = j2;
        }
        return dateTimeZoneBuilder$DSTZone.nextTransition(j);
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            int i3 = ~iBinarySearch;
            if (i3 >= jArr.length) {
                DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
                if (dateTimeZoneBuilder$DSTZone != null) {
                    long jPreviousTransition = dateTimeZoneBuilder$DSTZone.previousTransition(j);
                    if (jPreviousTransition < j) {
                        return jPreviousTransition;
                    }
                }
                long j2 = jArr[i3 - 1];
                if (j2 > Long.MIN_VALUE) {
                    return j2 - 1;
                }
            } else if (i3 > 0) {
                long j3 = jArr[i3 - 1];
                if (j3 > Long.MIN_VALUE) {
                    return j3 - 1;
                }
            }
        } else if (j > Long.MIN_VALUE) {
            return j - 1;
        }
        return j;
    }

    public void writeTo(DataOutput dataOutput) throws IOException {
        int length = this.iTransitions.length;
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < length; i3++) {
            hashSet.add(this.iNameKeys[i3]);
        }
        int size = hashSet.size();
        if (size > 65535) {
            throw new UnsupportedOperationException("String pool is too large");
        }
        String[] strArr = new String[size];
        Iterator it = hashSet.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = (String) it.next();
            i10++;
        }
        dataOutput.writeShort(size);
        for (int i11 = 0; i11 < size; i11++) {
            dataOutput.writeUTF(strArr[i11]);
        }
        dataOutput.writeInt(length);
        for (int i12 = 0; i12 < length; i12++) {
            d.c(dataOutput, this.iTransitions[i12]);
            d.c(dataOutput, this.iWallOffsets[i12]);
            d.c(dataOutput, this.iStandardOffsets[i12]);
            String str = this.iNameKeys[i12];
            for (int i13 = 0; i13 < size; i13++) {
                if (strArr[i13].equals(str)) {
                    if (size < 256) {
                        dataOutput.writeByte(i13);
                        break;
                    } else {
                        dataOutput.writeShort(i13);
                        break;
                    }
                }
            }
        }
        dataOutput.writeBoolean(this.iTailZone != null);
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        if (dateTimeZoneBuilder$DSTZone != null) {
            dateTimeZoneBuilder$DSTZone.writeTo(dataOutput);
        }
    }
}
