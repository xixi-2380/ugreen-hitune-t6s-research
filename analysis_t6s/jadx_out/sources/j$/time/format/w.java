package j$.time.format;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.Chronology;
import j$.time.chrono.InterfaceC1893b;
import j$.time.temporal.TemporalAccessor;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemporalAccessor f33331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateTimeFormatter f33332b;
    public int c;

    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00bb, please report this as an issue */
    public w(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        int i3;
        ZoneId zoneIdD;
        Chronology chronology = dateTimeFormatter.f33263e;
        ZoneId zoneId = dateTimeFormatter.f33264f;
        if (chronology != null || zoneId != null) {
            Chronology chronology2 = (Chronology) temporalAccessor.d(j$.time.temporal.r.f33387b);
            ZoneId zoneId2 = (ZoneId) temporalAccessor.d(j$.time.temporal.r.f33386a);
            InterfaceC1893b interfaceC1893bG = null;
            chronology = Objects.equals(chronology, chronology2) ? null : chronology;
            zoneId = Objects.equals(zoneId, zoneId2) ? null : zoneId;
            if (chronology != null || zoneId != null) {
                Chronology chronology3 = chronology != null ? chronology : chronology2;
                if (zoneId == null) {
                    zoneId2 = zoneId != null ? zoneId : zoneId2;
                    if (chronology != null) {
                        if (temporalAccessor.i(j$.time.temporal.a.EPOCH_DAY)) {
                            interfaceC1893bG = chronology3.G(temporalAccessor);
                        } else if (chronology == j$.time.chrono.q.f33224d || chronology2 != null) {
                            for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                                if (!aVar.isDateBased() && temporalAccessor.i(aVar)) {
                                    throw new j$.time.c("Unable to apply override chronology '" + chronology + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                                }
                            }
                        }
                    }
                    temporalAccessor = new v(interfaceC1893bG, temporalAccessor, chronology3, zoneId2);
                } else if (temporalAccessor.i(j$.time.temporal.a.INSTANT_SECONDS)) {
                    j$.time.chrono.q qVar = j$.time.chrono.q.f33224d;
                    if (chronology3 == null) {
                        Objects.requireNonNull(qVar, "defaultObj");
                        chronology3 = qVar;
                    }
                    temporalAccessor = chronology3.T(Instant.z(temporalAccessor), zoneId);
                } else {
                    try {
                        j$.time.zone.f fVarZ = zoneId.z();
                        zoneIdD = fVarZ.h() ? fVarZ.d(Instant.c) : zoneId;
                    } catch (j$.time.zone.g unused) {
                    }
                    if (zoneIdD instanceof ZoneOffset) {
                        j$.time.temporal.a aVar2 = j$.time.temporal.a.OFFSET_SECONDS;
                        if (temporalAccessor.i(aVar2) && temporalAccessor.h(aVar2) != zoneId.z().d(Instant.c).f33182b) {
                            throw new j$.time.c("Unable to apply override zone '" + zoneId + "' because the temporal object being formatted has a different offset but does not represent an instant: " + temporalAccessor);
                        }
                    }
                    if (zoneId != null) {
                    }
                    if (chronology != null) {
                        if (temporalAccessor.i(j$.time.temporal.a.EPOCH_DAY)) {
                            interfaceC1893bG = chronology3.G(temporalAccessor);
                        } else if (chronology == j$.time.chrono.q.f33224d) {
                            while (i3 < r2) {
                                if (!aVar.isDateBased()) {
                                }
                            }
                        } else {
                            while (i3 < r2) {
                                if (!aVar.isDateBased()) {
                                }
                            }
                        }
                    }
                    temporalAccessor = new v(interfaceC1893bG, temporalAccessor, chronology3, zoneId2);
                }
            }
        }
        this.f33331a = temporalAccessor;
        this.f33332b = dateTimeFormatter;
    }

    public final Object b(j$.time.f fVar) {
        TemporalAccessor temporalAccessor = this.f33331a;
        Object objD = temporalAccessor.d(fVar);
        if (objD != null || this.c != 0) {
            return objD;
        }
        throw new j$.time.c("Unable to extract " + fVar + " from temporal " + temporalAccessor);
    }

    public final Long a(j$.time.temporal.q qVar) {
        int i3 = this.c;
        TemporalAccessor temporalAccessor = this.f33331a;
        if (i3 <= 0 || temporalAccessor.i(qVar)) {
            return Long.valueOf(temporalAccessor.j(qVar));
        }
        return null;
    }

    public final String toString() {
        return this.f33331a.toString();
    }
}
