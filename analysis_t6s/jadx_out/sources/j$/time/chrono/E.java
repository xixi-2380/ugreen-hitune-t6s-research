package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends AbstractC1892a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E f33192d = new E();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // j$.time.chrono.Chronology
    public final k A(int i3) {
        if (i3 == 0) {
            return H.BEFORE_BE;
        }
        if (i3 == 1) {
            return H.BE;
        }
        throw new j$.time.c("Invalid era: " + i3);
    }

    @Override // j$.time.chrono.Chronology
    public final String p() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.Chronology
    public final String t() {
        return "buddhist";
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b Q(int i3, int i10, int i11) {
        return new G(LocalDate.of(i3 - 543, i10, i11));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b u(int i3, int i10) {
        return new G(LocalDate.b0(i3 - 543, i10));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b o(long j) {
        return new G(LocalDate.a0(j));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b M() {
        return new G(LocalDate.F(LocalDate.Z(j$.time.b.b())));
    }

    @Override // j$.time.chrono.Chronology
    public final InterfaceC1893b G(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof G) {
            return (G) temporalAccessor;
        }
        return new G(LocalDate.F(temporalAccessor));
    }

    @Override // j$.time.chrono.Chronology
    public final boolean X(long j) {
        return q.f33224d.X(j - 543);
    }

    @Override // j$.time.chrono.Chronology
    public final int C(k kVar, int i3) {
        if (kVar instanceof H) {
            return kVar == H.BE ? i3 : 1 - i3;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    private E() {
    }

    @Override // j$.time.chrono.Chronology
    public final List y() {
        return j$.time.b.a(H.values());
    }

    @Override // j$.time.chrono.Chronology
    public final j$.time.temporal.u x(j$.time.temporal.a aVar) {
        int i3 = D.f33191a[aVar.ordinal()];
        if (i3 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.f33369b;
            return j$.time.temporal.u.f(uVar.f33392a + 6516, uVar.f33394d + 6516);
        }
        if (i3 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.f33369b;
            return j$.time.temporal.u.g(1L, (-(uVar2.f33392a + 543)) + 1, uVar2.f33394d + 543);
        }
        if (i3 != 3) {
            return aVar.f33369b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.f33369b;
        return j$.time.temporal.u.f(uVar3.f33392a + 543, uVar3.f33394d + 543);
    }

    @Override // j$.time.chrono.AbstractC1892a, j$.time.chrono.Chronology
    public final InterfaceC1893b S(Map map, j$.time.format.B b10) {
        return (G) super.S(map, b10);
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
