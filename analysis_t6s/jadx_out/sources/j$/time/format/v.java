package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements TemporalAccessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1893b f33328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TemporalAccessor f33329b;
    public final /* synthetic */ Chronology c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoneId f33330d;

    public v(InterfaceC1893b interfaceC1893b, TemporalAccessor temporalAccessor, Chronology chronology, ZoneId zoneId) {
        this.f33328a = interfaceC1893b;
        this.f33329b = temporalAccessor;
        this.c = chronology;
        this.f33330d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.q qVar) {
        InterfaceC1893b interfaceC1893b = this.f33328a;
        if (interfaceC1893b != null && qVar.isDateBased()) {
            return interfaceC1893b.i(qVar);
        }
        return this.f33329b.i(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        InterfaceC1893b interfaceC1893b = this.f33328a;
        if (interfaceC1893b != null && qVar.isDateBased()) {
            return interfaceC1893b.k(qVar);
        }
        return this.f33329b.k(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.q qVar) {
        InterfaceC1893b interfaceC1893b = this.f33328a;
        if (interfaceC1893b != null && qVar.isDateBased()) {
            return interfaceC1893b.j(qVar);
        }
        return this.f33329b.j(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(j$.time.f fVar) {
        if (fVar == j$.time.temporal.r.f33387b) {
            return this.c;
        }
        if (fVar == j$.time.temporal.r.f33386a) {
            return this.f33330d;
        }
        if (fVar == j$.time.temporal.r.c) {
            return this.f33329b.d(fVar);
        }
        return fVar.k(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        Chronology chronology = this.c;
        if (chronology != null) {
            str = " with chronology " + chronology;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f33330d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f33329b + str + str2;
    }
}
