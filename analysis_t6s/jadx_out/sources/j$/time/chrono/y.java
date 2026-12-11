package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends AbstractC1892a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f33237d = new y();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // j$.time.chrono.Chronology
    public final String p() {
        return "Minguo";
    }

    @Override // j$.time.chrono.Chronology
    public final k A(int i3) {
        if (i3 == 0) {
            return B.BEFORE_ROC;
        }
        if (i3 == 1) {
            return B.ROC;
        }
        throw new j$.time.c("Invalid era: " + i3);
    }

    @Override // j$.time.chrono.Chronology
    public final String t() {
        return "roc";
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b Q(int i3, int i10, int i11) {
        return new A(LocalDate.of(i3 + 1911, i10, i11));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b u(int i3, int i10) {
        return new A(LocalDate.b0(i3 + 1911, i10));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b o(long j) {
        return new A(LocalDate.a0(j));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b M() {
        return new A(LocalDate.F(LocalDate.Z(j$.time.b.b())));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b G(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof A) {
            return (A) temporalAccessor;
        }
        return new A(LocalDate.F(temporalAccessor));
    }

    @Override // j$.time.chrono.Chronology
    public final boolean X(long j) {
        return q.f33224d.X(j + 1911);
    }

    @Override // j$.time.chrono.Chronology
    public final int C(k kVar, int i3) {
        if (kVar instanceof B) {
            return kVar == B.ROC ? i3 : 1 - i3;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.Chronology
    public final List y() {
        return j$.time.b.a(B.values());
    }

    @Override // j$.time.chrono.Chronology
    public final j$.time.temporal.u x(j$.time.temporal.a aVar) {
        int i3 = x.f33236a[aVar.ordinal()];
        if (i3 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.f33369b;
            return j$.time.temporal.u.f(uVar.f33392a - 22932, uVar.f33394d - 22932);
        }
        if (i3 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.f33369b;
            return j$.time.temporal.u.g(1L, uVar2.f33394d - 1911, (-uVar2.f33392a) + 1912);
        }
        if (i3 != 3) {
            return aVar.f33369b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.f33369b;
        return j$.time.temporal.u.f(uVar3.f33392a - 1911, uVar3.f33394d - 1911);
    }

    @Override // j$.time.chrono.AbstractC1892a, j$.time.chrono.Chronology
    public final InterfaceC1893b S(Map map, j$.time.format.B b10) {
        return (A) super.S(map, b10);
    }

    private y() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.Chronology
    public final ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return j.F(this, instant, zoneId);
    }

    public Object writeReplace() {
        return new C((byte) 1, this);
    }
}
