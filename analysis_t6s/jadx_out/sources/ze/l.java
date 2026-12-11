package ze;

import java.util.Map;
import org.joda.time.MutableInterval;
import org.joda.time.MutablePeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends ve.a implements f, d, j {
    public static final l c = new l(26);

    @Override // ze.d
    public final long c(Object obj) {
        return ((org.joda.time.h) obj).toDurationMillis();
    }

    @Override // ze.j
    public final void d(MutablePeriod mutablePeriod, Object obj, org.joda.time.a aVar) {
        org.joda.time.h hVar = (org.joda.time.h) obj;
        if (aVar == null) {
            Map map = org.joda.time.c.f36703a;
            if (hVar == null || (aVar = hVar.getChronology()) == null) {
                aVar = ISOChronology.getInstance();
            }
        }
        int[] iArr = aVar.get(mutablePeriod, hVar.getStartMillis(), hVar.getEndMillis());
        for (int i3 = 0; i3 < iArr.length; i3++) {
            mutablePeriod.setValue(i3, iArr[i3]);
        }
    }

    @Override // ze.b
    public final Class h() {
        return org.joda.time.h.class;
    }

    @Override // ze.f
    public final void i(MutableInterval mutableInterval, Object obj, org.joda.time.a aVar) {
        org.joda.time.h hVar = (org.joda.time.h) obj;
        mutableInterval.setInterval(hVar);
        if (aVar != null) {
            mutableInterval.setChronology(aVar);
        } else {
            mutableInterval.setChronology(hVar.getChronology());
        }
    }
}
