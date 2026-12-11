package ze;

import java.util.Map;
import org.joda.time.MutablePeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends ve.a implements d, j {
    public static final k c = new k(26);

    @Override // ze.d
    public final long c(Object obj) {
        return ((org.joda.time.f) obj).getMillis();
    }

    @Override // ze.j
    public final void d(MutablePeriod mutablePeriod, Object obj, org.joda.time.a aVar) {
        org.joda.time.f fVar = (org.joda.time.f) obj;
        Map map = org.joda.time.c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        int[] iArr = aVar.get(mutablePeriod, fVar.getMillis());
        for (int i3 = 0; i3 < iArr.length; i3++) {
            mutablePeriod.setValue(i3, iArr[i3]);
        }
    }

    @Override // ze.b
    public final Class h() {
        return org.joda.time.f.class;
    }
}
