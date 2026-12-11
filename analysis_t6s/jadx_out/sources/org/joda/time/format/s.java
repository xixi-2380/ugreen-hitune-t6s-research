package org.joda.time.format;

import io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.joda.time.a f36828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DateTimeZone f36829b;
    public Integer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Locale f36830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q[] f36832f = new q[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f36835i;

    public s(org.joda.time.a aVar, Locale locale) {
        Map map = org.joda.time.c.f36703a;
        aVar = aVar == null ? ISOChronology.getInstance() : aVar;
        this.f36829b = aVar.getZone();
        this.f36828a = aVar.withUTC();
        this.f36830d = locale == null ? Locale.getDefault() : locale;
        this.f36831e = 2000;
    }

    public static int a(org.joda.time.d dVar, org.joda.time.d dVar2) {
        if (dVar == null || !dVar.isSupported()) {
            return (dVar2 == null || !dVar2.isSupported()) ? 0 : -1;
        }
        if (dVar2 == null || !dVar2.isSupported()) {
            return 1;
        }
        return -dVar.compareTo(dVar2);
    }

    public final long b(String str) {
        q[] qVarArr = this.f36832f;
        int i3 = this.f36833g;
        if (this.f36834h) {
            qVarArr = (q[]) qVarArr.clone();
            this.f36832f = qVarArr;
            this.f36834h = false;
        }
        if (i3 > 10) {
            Arrays.sort(qVarArr, 0, i3);
        } else {
            for (int i10 = 0; i10 < i3; i10++) {
                for (int i11 = i10; i11 > 0; i11--) {
                    int i12 = i11 - 1;
                    q qVar = qVarArr[i12];
                    q qVar2 = qVarArr[i11];
                    qVar.getClass();
                    org.joda.time.b bVar = qVar2.f36821a;
                    org.joda.time.b bVar2 = qVar.f36821a;
                    int iA = a(bVar2.getRangeDurationField(), bVar.getRangeDurationField());
                    if (iA == 0) {
                        iA = a(bVar2.getDurationField(), bVar.getDurationField());
                    }
                    if (iA <= 0) {
                        break;
                    }
                    q qVar3 = qVarArr[i11];
                    qVarArr[i11] = qVarArr[i12];
                    qVarArr[i12] = qVar3;
                }
            }
        }
        if (i3 > 0) {
            DurationFieldType durationFieldTypeMonths = DurationFieldType.months();
            org.joda.time.a aVar = this.f36828a;
            org.joda.time.d field = durationFieldTypeMonths.getField(aVar);
            org.joda.time.d field2 = DurationFieldType.days().getField(aVar);
            org.joda.time.d durationField = qVarArr[0].f36821a.getDurationField();
            if (a(durationField, field) >= 0 && a(durationField, field2) <= 0) {
                d(DateTimeFieldType.year(), this.f36831e);
                return b(str);
            }
        }
        long jRoundFloor = 0;
        for (int i13 = 0; i13 < i3; i13++) {
            try {
                q qVar4 = qVarArr[i13];
                org.joda.time.b bVar3 = qVar4.f36821a;
                String str2 = qVar4.c;
                jRoundFloor = bVar3.roundFloor(str2 == null ? bVar3.set(jRoundFloor, qVar4.f36822b) : bVar3.set(jRoundFloor, str2, qVar4.f36823d));
            } catch (IllegalFieldValueException e10) {
                if (str != null) {
                    e10.prependMessage("Cannot parse \"" + str + StringUtil.DOUBLE_QUOTE);
                }
                throw e10;
            }
        }
        int i14 = 0;
        while (i14 < i3) {
            q qVar5 = qVarArr[i14];
            boolean z10 = i14 == i3 + (-1);
            org.joda.time.b bVar4 = qVar5.f36821a;
            String str3 = qVar5.c;
            jRoundFloor = str3 == null ? bVar4.set(jRoundFloor, qVar5.f36822b) : bVar4.set(jRoundFloor, str3, qVar5.f36823d);
            if (z10) {
                jRoundFloor = bVar4.roundFloor(jRoundFloor);
            }
            i14++;
        }
        Integer num = this.c;
        if (num != null) {
            return jRoundFloor - ((long) num.intValue());
        }
        DateTimeZone dateTimeZone = this.f36829b;
        if (dateTimeZone != null) {
            int offsetFromLocal = dateTimeZone.getOffsetFromLocal(jRoundFloor);
            jRoundFloor -= (long) offsetFromLocal;
            if (offsetFromLocal != this.f36829b.getOffset(jRoundFloor)) {
                String strH = "Illegal instant due to time zone offset transition (" + this.f36829b + ')';
                if (str != null) {
                    strH = androidx.media3.common.d.h("Cannot parse \"", str, "\": ", strH);
                }
                throw new IllegalInstantException(strH);
            }
        }
        return jRoundFloor;
    }

    public final void c(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this != rVar.f36827e) {
                return;
            }
            this.f36829b = rVar.f36824a;
            this.c = rVar.f36825b;
            this.f36832f = rVar.c;
            int i3 = rVar.f36826d;
            if (i3 < this.f36833g) {
                this.f36834h = true;
            }
            this.f36833g = i3;
            this.f36835i = rVar;
        }
    }

    public final void d(DateTimeFieldType dateTimeFieldType, int i3) {
        e(new q(dateTimeFieldType.getField(this.f36828a), i3));
    }

    public final void e(q qVar) {
        q[] qVarArr = this.f36832f;
        int i3 = this.f36833g;
        if (i3 == qVarArr.length || this.f36834h) {
            q[] qVarArr2 = new q[i3 == qVarArr.length ? i3 * 2 : qVarArr.length];
            System.arraycopy(qVarArr, 0, qVarArr2, 0, i3);
            this.f36832f = qVarArr2;
            this.f36834h = false;
            qVarArr = qVarArr2;
        }
        this.f36835i = null;
        qVarArr[i3] = qVar;
        this.f36833g = i3 + 1;
    }
}
