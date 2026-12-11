package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public interface Chronology extends Comparable<Chronology> {
    k A(int i3);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    int compareTo(Chronology chronology);

    int C(k kVar, int i3);

    InterfaceC1893b G(TemporalAccessor temporalAccessor);

    InterfaceC1893b M();

    InterfaceC1893b Q(int i3, int i10, int i11);

    InterfaceC1893b S(Map map, j$.time.format.B b10);

    boolean X(long j);

    boolean equals(Object obj);

    int hashCode();

    InterfaceC1893b o(long j);

    String p();

    String t();

    String toString();

    InterfaceC1893b u(int i3, int i10);

    j$.time.temporal.u x(j$.time.temporal.a aVar);

    List y();

    static Chronology q(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        Chronology chronology = (Chronology) temporalAccessor.d(j$.time.temporal.r.f33387b);
        q qVar = q.f33224d;
        if (chronology != null) {
            return chronology;
        }
        Objects.requireNonNull(qVar, "defaultObj");
        return qVar;
    }

    static Chronology ofLocale(Locale locale) {
        return AbstractC1892a.ofLocale(locale);
    }

    static Chronology of(String str) {
        ConcurrentHashMap concurrentHashMap = AbstractC1892a.f33196a;
        Objects.requireNonNull(str, "id");
        do {
            Chronology chronology = (Chronology) AbstractC1892a.f33196a.get(str);
            if (chronology == null) {
                chronology = (Chronology) AbstractC1892a.f33197b.get(str);
            }
            if (chronology != null) {
                return chronology;
            }
        } while (AbstractC1892a.z());
        for (Chronology chronology2 : ServiceLoader.load(Chronology.class)) {
            if (str.equals(chronology2.p()) || str.equals(chronology2.t())) {
                return chronology2;
            }
        }
        throw new j$.time.c("Unknown chronology: ".concat(str));
    }

    default ChronoLocalDateTime H(LocalDateTime localDateTime) {
        try {
            return G(localDateTime).L(LocalTime.F(localDateTime));
        } catch (j$.time.c e10) {
            throw new j$.time.c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e10);
        }
    }

    default ChronoZonedDateTime T(Instant instant, ZoneId zoneId) {
        return j.F(this, instant, zoneId);
    }
}
