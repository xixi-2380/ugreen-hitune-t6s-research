package org.joda.time;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.AbstractC2162a;
import org.joda.time.format.C2163b;
import org.joda.time.format.w;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Partial extends ye.e implements Serializable {
    private static final long serialVersionUID = 12324121189002L;
    private final a iChronology;
    private transient C2163b[] iFormatter;
    private final DateTimeFieldType[] iTypes;
    private final int[] iValues;

    public Partial(a aVar) {
        Map map = c.f36703a;
        this.iChronology = (aVar == null ? ISOChronology.getInstance() : aVar).withUTC();
        this.iTypes = new DateTimeFieldType[0];
        this.iValues = new int[0];
    }

    @Override // org.joda.time.i
    public a getChronology() {
        return this.iChronology;
    }

    @Override // ye.e
    public b getField(int i3, a aVar) {
        return this.iTypes[i3].getField(aVar);
    }

    @Override // ye.e, org.joda.time.i
    public DateTimeFieldType getFieldType(int i3) {
        return this.iTypes[i3];
    }

    @Override // ye.e
    public DateTimeFieldType[] getFieldTypes() {
        return (DateTimeFieldType[]) this.iTypes.clone();
    }

    public C2163b getFormatter() {
        C2163b[] c2163bArr = this.iFormatter;
        if (c2163bArr == null) {
            if (size() == 0) {
                return null;
            }
            c2163bArr = new C2163b[2];
            try {
                ArrayList arrayList = new ArrayList(Arrays.asList(this.iTypes));
                c2163bArr[0] = w.d(arrayList, false);
                if (arrayList.size() == 0) {
                    c2163bArr[1] = c2163bArr[0];
                }
            } catch (IllegalArgumentException unused) {
            }
            this.iFormatter = c2163bArr;
        }
        return c2163bArr[0];
    }

    @Override // org.joda.time.i
    public int getValue(int i3) {
        return this.iValues[i3];
    }

    @Override // ye.e
    public int[] getValues() {
        return (int[]) this.iValues.clone();
    }

    public boolean isMatch(g gVar) {
        long jD = c.d(gVar);
        a aVarC = c.c(gVar);
        int i3 = 0;
        while (true) {
            DateTimeFieldType[] dateTimeFieldTypeArr = this.iTypes;
            if (i3 >= dateTimeFieldTypeArr.length) {
                return true;
            }
            if (dateTimeFieldTypeArr[i3].getField(aVarC).get(jD) != this.iValues[i3]) {
                return false;
            }
            i3++;
        }
    }

    public Partial minus(j jVar) {
        return withPeriodAdded(jVar, -1);
    }

    public Partial plus(j jVar) {
        return withPeriodAdded(jVar, 1);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.i
    public int size() {
        return this.iTypes.length;
    }

    public String toString() {
        C2163b[] c2163bArr = this.iFormatter;
        if (c2163bArr == null) {
            getFormatter();
            c2163bArr = this.iFormatter;
            if (c2163bArr == null) {
                return toStringList();
            }
        }
        C2163b c2163b = c2163bArr[1];
        return c2163b == null ? toStringList() : c2163b.d(this);
    }

    public String toStringList() {
        int size = size();
        StringBuilder sb2 = new StringBuilder(size * 20);
        sb2.append('[');
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 > 0) {
                sb2.append(", ");
            }
            sb2.append(this.iTypes[i3].getName());
            sb2.append('=');
            sb2.append(this.iValues[i3]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Partial with(DateTimeFieldType dateTimeFieldType, int i3) {
        int i10;
        int iCompareTo;
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The field type must not be null");
        }
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf != -1) {
            return i3 == getValue(iIndexOf) ? this : new Partial(this, getField(iIndexOf).set(this, iIndexOf, getValues(), i3));
        }
        int length = this.iTypes.length + 1;
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[length];
        int[] iArr = new int[length];
        d field = dateTimeFieldType.getDurationType().getField(this.iChronology);
        if (field.isSupported()) {
            i10 = 0;
            while (true) {
                DateTimeFieldType[] dateTimeFieldTypeArr2 = this.iTypes;
                if (i10 >= dateTimeFieldTypeArr2.length) {
                    break;
                }
                DateTimeFieldType dateTimeFieldType2 = dateTimeFieldTypeArr2[i10];
                d field2 = dateTimeFieldType2.getDurationType().getField(this.iChronology);
                if (field2.isSupported() && ((iCompareTo = field.compareTo(field2)) > 0 || (iCompareTo == 0 && dateTimeFieldType.getRangeDurationType().getField(this.iChronology).compareTo(dateTimeFieldType2.getRangeDurationType().getField(this.iChronology)) > 0))) {
                    break;
                }
                i10++;
            }
        } else {
            i10 = 0;
        }
        System.arraycopy(this.iTypes, 0, dateTimeFieldTypeArr, 0, i10);
        System.arraycopy(this.iValues, 0, iArr, 0, i10);
        dateTimeFieldTypeArr[i10] = dateTimeFieldType;
        iArr[i10] = i3;
        int i11 = i10 + 1;
        int i12 = (length - i10) - 1;
        System.arraycopy(this.iTypes, i10, dateTimeFieldTypeArr, i11, i12);
        System.arraycopy(this.iValues, i10, iArr, i11, i12);
        Partial partial = new Partial(this.iChronology, dateTimeFieldTypeArr, iArr);
        this.iChronology.validate(partial, iArr);
        return partial;
    }

    public Partial withChronologyRetainFields(a aVar) {
        Map map = c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        a aVarWithUTC = aVar.withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        Partial partial = new Partial(aVarWithUTC, this.iTypes, this.iValues);
        aVarWithUTC.validate(partial, this.iValues);
        return partial;
    }

    public Partial withField(DateTimeFieldType dateTimeFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i3 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i3));
    }

    public Partial withFieldAddWrapped(DurationFieldType durationFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i3 == 0) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).addWrapPartial(this, iIndexOfSupported, getValues(), i3));
    }

    public Partial withFieldAdded(DurationFieldType durationFieldType, int i3) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i3 == 0) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i3));
    }

    public Partial withPeriodAdded(j jVar, int i3) {
        if (jVar == null || i3 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i10 = 0; i10 < jVar.size(); i10++) {
            int iIndexOf = indexOf(jVar.getFieldType(i10));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).add(this, iIndexOf, values, com.bumptech.glide.e.I(jVar.getValue(i10), i3));
            }
        }
        return new Partial(this, values);
    }

    public Partial without(DateTimeFieldType dateTimeFieldType) {
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf == -1) {
            return this;
        }
        int size = size() - 1;
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[size];
        int size2 = size() - 1;
        int[] iArr = new int[size2];
        System.arraycopy(this.iTypes, 0, dateTimeFieldTypeArr, 0, iIndexOf);
        int i3 = iIndexOf + 1;
        System.arraycopy(this.iTypes, i3, dateTimeFieldTypeArr, iIndexOf, size - iIndexOf);
        System.arraycopy(this.iValues, 0, iArr, 0, iIndexOf);
        System.arraycopy(this.iValues, i3, iArr, iIndexOf, size2 - iIndexOf);
        Partial partial = new Partial(this.iChronology, dateTimeFieldTypeArr, iArr);
        this.iChronology.validate(partial, iArr);
        return partial;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 53278362873888L;
        private final int iFieldIndex;
        private final Partial iPartial;

        public Property(Partial partial, int i3) {
            this.iPartial = partial;
            this.iFieldIndex = i3;
        }

        public Partial addToCopy(int i3) {
            return new Partial(this.iPartial, getField().add(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i3));
        }

        public Partial addWrapFieldToCopy(int i3) {
            return new Partial(this.iPartial, getField().addWrapField(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i3));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iPartial.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iPartial.getField(this.iFieldIndex);
        }

        public Partial getPartial() {
            return this.iPartial;
        }

        @Override // org.joda.time.field.a
        public i getReadablePartial() {
            return this.iPartial;
        }

        public Partial setCopy(int i3) {
            return new Partial(this.iPartial, getField().set(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i3));
        }

        public Partial withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public Partial withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public Partial setCopy(String str, Locale locale) {
            return new Partial(this.iPartial, getField().set(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), str, locale));
        }

        public Partial setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public boolean isMatch(i iVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("The partial must not be null");
        }
        int i3 = 0;
        while (true) {
            DateTimeFieldType[] dateTimeFieldTypeArr = this.iTypes;
            if (i3 >= dateTimeFieldTypeArr.length) {
                return true;
            }
            if (iVar.get(dateTimeFieldTypeArr[i3]) != this.iValues[i3]) {
                return false;
            }
            i3++;
        }
    }

    public Partial(a aVar, DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr) {
        this.iChronology = aVar;
        this.iTypes = dateTimeFieldTypeArr;
        this.iValues = iArr;
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).d(this);
    }

    public String toString(String str, Locale locale) {
        if (str == null) {
            return toString();
        }
        return AbstractC2162a.a(str).i(locale).d(this);
    }

    public Partial(DateTimeFieldType dateTimeFieldType, int i3, a aVar) {
        Map map = c.f36703a;
        a aVarWithUTC = (aVar == null ? ISOChronology.getInstance() : aVar).withUTC();
        this.iChronology = aVarWithUTC;
        if (dateTimeFieldType != null) {
            this.iTypes = new DateTimeFieldType[]{dateTimeFieldType};
            int[] iArr = {i3};
            this.iValues = iArr;
            aVarWithUTC.validate(this, iArr);
            return;
        }
        throw new IllegalArgumentException("The field type must not be null");
    }

    public Partial(Partial partial, int[] iArr) {
        this.iChronology = partial.iChronology;
        this.iTypes = partial.iTypes;
        this.iValues = iArr;
    }

    public Partial(i iVar) {
        if (iVar != null) {
            a chronology = iVar.getChronology();
            Map map = c.f36703a;
            this.iChronology = (chronology == null ? ISOChronology.getInstance() : chronology).withUTC();
            this.iTypes = new DateTimeFieldType[iVar.size()];
            this.iValues = new int[iVar.size()];
            for (int i3 = 0; i3 < iVar.size(); i3++) {
                this.iTypes[i3] = iVar.getFieldType(i3);
                this.iValues[i3] = iVar.getValue(i3);
            }
            return;
        }
        throw new IllegalArgumentException("The partial must not be null");
    }

    public Partial(DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr, a aVar) {
        Map map = c.f36703a;
        a aVarWithUTC = (aVar == null ? ISOChronology.getInstance() : aVar).withUTC();
        this.iChronology = aVarWithUTC;
        if (dateTimeFieldTypeArr == null) {
            throw new IllegalArgumentException("Types array must not be null");
        }
        if (iArr != null) {
            if (iArr.length == dateTimeFieldTypeArr.length) {
                if (dateTimeFieldTypeArr.length == 0) {
                    this.iTypes = dateTimeFieldTypeArr;
                    this.iValues = iArr;
                    return;
                }
                int i3 = 0;
                for (int i10 = 0; i10 < dateTimeFieldTypeArr.length; i10++) {
                    if (dateTimeFieldTypeArr[i10] == null) {
                        throw new IllegalArgumentException(B.b(i10, "Types array must not contain null: index "));
                    }
                }
                d dVar = null;
                while (i3 < dateTimeFieldTypeArr.length) {
                    DateTimeFieldType dateTimeFieldType = dateTimeFieldTypeArr[i3];
                    d field = dateTimeFieldType.getDurationType().getField(this.iChronology);
                    if (i3 > 0) {
                        int iCompareTo = dVar.compareTo(field);
                        if (iCompareTo < 0 || !(iCompareTo == 0 || field.isSupported())) {
                            throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i3 - 1].getName() + " < " + dateTimeFieldType.getName());
                        }
                        if (iCompareTo == 0) {
                            int i11 = i3 - 1;
                            if (dateTimeFieldTypeArr[i11].getRangeDurationType() == null) {
                                if (dateTimeFieldType.getRangeDurationType() == null) {
                                    throw new IllegalArgumentException("Types array must not contain duplicate: " + dateTimeFieldType.getName());
                                }
                            } else {
                                if (dateTimeFieldType.getRangeDurationType() == null) {
                                    throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i11].getName() + " < " + dateTimeFieldType.getName());
                                }
                                d field2 = dateTimeFieldTypeArr[i11].getRangeDurationType().getField(this.iChronology);
                                d field3 = dateTimeFieldType.getRangeDurationType().getField(this.iChronology);
                                if (field2.compareTo(field3) < 0) {
                                    throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i11].getName() + " < " + dateTimeFieldType.getName());
                                }
                                if (field2.compareTo(field3) == 0) {
                                    throw new IllegalArgumentException("Types array must not contain duplicate: " + dateTimeFieldType.getName());
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    i3++;
                    dVar = field;
                }
                this.iTypes = (DateTimeFieldType[]) dateTimeFieldTypeArr.clone();
                aVarWithUTC.validate(this, iArr);
                this.iValues = (int[]) iArr.clone();
                return;
            }
            throw new IllegalArgumentException("Values array must be the same length as the types array");
        }
        throw new IllegalArgumentException("Values array must not be null");
    }

    public Partial() {
        this((a) null);
    }

    public Partial(DateTimeFieldType dateTimeFieldType, int i3) {
        this(dateTimeFieldType, i3, (a) null);
    }

    public Partial(DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr) {
        this(dateTimeFieldTypeArr, iArr, (a) null);
    }
}
