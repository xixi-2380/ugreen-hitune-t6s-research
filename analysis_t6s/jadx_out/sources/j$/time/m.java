package j$.time;

import j$.time.chrono.Chronology;
import j$.time.format.B;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements TemporalAccessor, j$.time.temporal.n, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = -939150713474957432L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33347b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        m mVar = (m) obj;
        int i3 = this.f33346a - mVar.f33346a;
        return i3 == 0 ? this.f33347b - mVar.f33347b : i3;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.e("--");
        dateTimeFormatterBuilder.m(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        dateTimeFormatterBuilder.d(Soundex.SILENT_MARKER);
        dateTimeFormatterBuilder.m(j$.time.temporal.a.DAY_OF_MONTH, 2);
        dateTimeFormatterBuilder.r(Locale.getDefault(), B.SMART, null);
    }

    public m(int i3, int i10) {
        this.f33346a = i3;
        this.f33347b = i10;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return qVar == j$.time.temporal.a.MONTH_OF_YEAR || qVar == j$.time.temporal.a.DAY_OF_MONTH;
        }
        return qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        int i3;
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return qVar.I();
        }
        if (qVar != j$.time.temporal.a.DAY_OF_MONTH) {
            return super.k(qVar);
        }
        Month monthI = Month.I(this.f33346a);
        monthI.getClass();
        int i10 = k.f33344a[monthI.ordinal()];
        if (i10 != 1) {
            i3 = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? 30 : 31;
        } else {
            i3 = 28;
        }
        return j$.time.temporal.u.g(1L, i3, Month.I(this.f33346a).F());
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.q qVar) {
        return k(qVar).a(j(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        int i3;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.P(this);
        }
        int i10 = l.f33345a[((j$.time.temporal.a) qVar).ordinal()];
        if (i10 == 1) {
            i3 = this.f33347b;
        } else {
            if (i10 != 2) {
                throw new j$.time.temporal.t(d.a("Unsupported field: ", qVar));
            }
            i3 = this.f33346a;
        }
        return i3;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.r.f33387b) {
            return j$.time.chrono.q.f33224d;
        }
        return super.d(fVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m f(j$.time.temporal.m mVar) {
        if (!Chronology.q(mVar).equals(j$.time.chrono.q.f33224d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        j$.time.temporal.m mVarA = mVar.a(this.f33346a, j$.time.temporal.a.MONTH_OF_YEAR);
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return mVarA.a(Math.min(mVarA.k(aVar).f33394d, this.f33347b), aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f33346a == mVar.f33346a && this.f33347b == mVar.f33347b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f33346a << 6) + this.f33347b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(10);
        sb2.append("--");
        sb2.append(this.f33346a < 10 ? "0" : "");
        sb2.append(this.f33346a);
        sb2.append(this.f33347b < 10 ? "-0" : "-");
        sb2.append(this.f33347b);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new o((byte) 13, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
