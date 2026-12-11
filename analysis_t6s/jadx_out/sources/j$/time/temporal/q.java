package j$.time.temporal;

import j$.time.format.A;
import j$.time.format.B;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface q {
    u I();

    long P(TemporalAccessor temporalAccessor);

    m W(m mVar, long j);

    boolean isDateBased();

    boolean r(TemporalAccessor temporalAccessor);

    u z(TemporalAccessor temporalAccessor);

    default TemporalAccessor F(Map map, A a2, B b10) {
        return null;
    }
}
