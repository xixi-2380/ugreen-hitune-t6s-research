package ze;

import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends ve.a implements j {
    public static final n c = new n(26);

    @Override // ze.j
    public final void d(MutablePeriod mutablePeriod, Object obj, org.joda.time.a aVar) {
        mutablePeriod.setPeriod((org.joda.time.j) obj);
    }

    @Override // ve.a, ze.j
    public final PeriodType e(Object obj) {
        return ((org.joda.time.j) obj).getPeriodType();
    }

    @Override // ze.b
    public final Class h() {
        return org.joda.time.j.class;
    }
}
