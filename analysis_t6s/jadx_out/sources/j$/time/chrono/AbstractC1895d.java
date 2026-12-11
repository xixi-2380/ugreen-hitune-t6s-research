package j$.time.chrono;

import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1895d implements InterfaceC1893b, j$.time.temporal.m, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public abstract InterfaceC1893b F(long j);

    public abstract InterfaceC1893b I(long j);

    public abstract InterfaceC1893b z(long j);

    @Override // j$.time.chrono.InterfaceC1893b, j$.time.temporal.m
    public /* bridge */ /* synthetic */ j$.time.temporal.m c(long j, j$.time.temporal.s sVar) {
        return c(j, sVar);
    }

    public static InterfaceC1893b r(Chronology chronology, j$.time.temporal.m mVar) {
        InterfaceC1893b interfaceC1893b = (InterfaceC1893b) mVar;
        if (chronology.equals(interfaceC1893b.g())) {
            return interfaceC1893b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + chronology.p() + ", actual: " + interfaceC1893b.g().p());
    }

    @Override // j$.time.temporal.m
    public InterfaceC1893b b(long j, j$.time.temporal.s sVar) {
        boolean z10 = sVar instanceof j$.time.temporal.b;
        if (!z10) {
            if (!z10) {
                return r(g(), sVar.r(this, j));
            }
            throw new j$.time.temporal.t("Unsupported unit: " + sVar);
        }
        switch (AbstractC1894c.f33198a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return z(j);
            case 2:
                return z(Math.multiplyExact(j, 7));
            case 3:
                return F(j);
            case 4:
                return I(j);
            case 5:
                return I(Math.multiplyExact(j, 10));
            case 6:
                return I(Math.multiplyExact(j, 100));
            case 7:
                return I(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j), (j$.time.temporal.q) aVar);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + sVar);
        }
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC1893b) && compareTo((InterfaceC1893b) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public int hashCode() {
        long jK = K();
        return ((int) (jK ^ (jK >>> 32))) ^ g().hashCode();
    }

    @Override // j$.time.temporal.m
    public InterfaceC1893b l(j$.time.temporal.n nVar) {
        return r(g(), nVar.f(this));
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public final String toString() {
        long j = j(j$.time.temporal.a.YEAR_OF_ERA);
        long j2 = j(j$.time.temporal.a.MONTH_OF_YEAR);
        long j3 = j(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(g().toString());
        sb2.append(" ");
        sb2.append(N());
        sb2.append(" ");
        sb2.append(j);
        sb2.append(j2 < 10 ? "-0" : "-");
        sb2.append(j2);
        sb2.append(j3 < 10 ? "-0" : "-");
        sb2.append(j3);
        return sb2.toString();
    }

    @Override // j$.time.temporal.m
    public InterfaceC1893b a(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(j$.time.d.a("Unsupported field: ", qVar));
        }
        return r(g(), qVar.W(this, j));
    }

    @Override // j$.time.chrono.InterfaceC1893b
    public InterfaceC1893b R(j$.time.temporal.p pVar) {
        return r(g(), pVar.r(this));
    }
}
