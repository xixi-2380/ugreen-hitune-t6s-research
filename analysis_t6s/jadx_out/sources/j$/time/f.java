package j$.time;

import j$.time.chrono.Chronology;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements j$.time.temporal.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33240a;

    public /* synthetic */ f(int i3) {
        this.f33240a = i3;
    }

    @Override // j$.time.temporal.n
    public j$.time.temporal.m f(j$.time.temporal.m mVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return mVar.a(mVar.k(aVar).f33394d, aVar);
    }

    public Object k(TemporalAccessor temporalAccessor) {
        int i3 = this.f33240a;
        f fVar = j$.time.temporal.r.f33386a;
        switch (i3) {
            case 0:
                return Instant.z(temporalAccessor);
            case 1:
                return LocalDate.F(temporalAccessor);
            case 2:
                return LocalDateTime.z(temporalAccessor);
            case 3:
                return LocalTime.F(temporalAccessor);
            case 4:
                int i10 = OffsetDateTime.c;
                if (temporalAccessor instanceof OffsetDateTime) {
                    return (OffsetDateTime) temporalAccessor;
                }
                try {
                    ZoneOffset zoneOffsetY = ZoneOffset.Y(temporalAccessor);
                    LocalDate localDate = (LocalDate) temporalAccessor.d(j$.time.temporal.r.f33390f);
                    LocalTime localTime = (LocalTime) temporalAccessor.d(j$.time.temporal.r.f33391g);
                    temporalAccessor = (localDate == null || localTime == null) ? OffsetDateTime.r(Instant.z(temporalAccessor), zoneOffsetY) : new OffsetDateTime(LocalDateTime.of(localDate, localTime), zoneOffsetY);
                    return temporalAccessor;
                } catch (c e10) {
                    throw new c("Unable to obtain OffsetDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e10);
                }
            case 5:
                int i11 = OffsetTime.c;
                if (temporalAccessor instanceof OffsetTime) {
                    return (OffsetTime) temporalAccessor;
                }
                try {
                    return new OffsetTime(LocalTime.F(temporalAccessor), ZoneOffset.Y(temporalAccessor));
                } catch (c e11) {
                    throw new c("Unable to obtain OffsetTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e11);
                }
            case 6:
                if (temporalAccessor instanceof ZonedDateTime) {
                    return (ZonedDateTime) temporalAccessor;
                }
                try {
                    ZoneId zoneIdR = ZoneId.r(temporalAccessor);
                    j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
                    temporalAccessor = temporalAccessor.i(aVar) ? ZonedDateTime.r(temporalAccessor.j(aVar), temporalAccessor.h(j$.time.temporal.a.NANO_OF_SECOND), zoneIdR) : ZonedDateTime.z(LocalDateTime.of(LocalDate.F(temporalAccessor), LocalTime.F(temporalAccessor)), zoneIdR, null);
                    return temporalAccessor;
                } catch (c e12) {
                    throw new c("Unable to obtain ZonedDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e12);
                }
            case 7:
                f fVar2 = DateTimeFormatterBuilder.f33265h;
                ZoneId zoneId = (ZoneId) temporalAccessor.d(fVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 8:
            default:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_DAY;
                if (temporalAccessor.i(aVar2)) {
                    return LocalTime.P(temporalAccessor.j(aVar2));
                }
                return null;
            case 9:
                return (ZoneId) temporalAccessor.d(fVar);
            case 10:
                return (Chronology) temporalAccessor.d(j$.time.temporal.r.f33387b);
            case 11:
                return (j$.time.temporal.s) temporalAccessor.d(j$.time.temporal.r.c);
            case 12:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.OFFSET_SECONDS;
                if (temporalAccessor.i(aVar3)) {
                    return ZoneOffset.b0(temporalAccessor.h(aVar3));
                }
                return null;
            case 13:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.d(fVar);
                return zoneId2 != null ? zoneId2 : (ZoneId) temporalAccessor.d(j$.time.temporal.r.f33388d);
            case 14:
                j$.time.temporal.a aVar4 = j$.time.temporal.a.EPOCH_DAY;
                if (temporalAccessor.i(aVar4)) {
                    return LocalDate.a0(temporalAccessor.j(aVar4));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f33240a) {
            case 9:
                return "ZoneId";
            case 10:
                return "Chronology";
            case 11:
                return "Precision";
            case 12:
                return "ZoneOffset";
            case 13:
                return "Zone";
            case 14:
                return "LocalDate";
            case 15:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
