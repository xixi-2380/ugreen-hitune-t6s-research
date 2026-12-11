package ze;

import java.util.Map;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends ve.a implements i {
    public static final m c = new m(26);

    @Override // ve.a, ze.e, ze.i
    public final org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        if (aVar != null) {
            return aVar;
        }
        org.joda.time.a chronology = ((org.joda.time.i) obj).getChronology();
        Map map = org.joda.time.c.f36703a;
        return chronology == null ? ISOChronology.getInstance() : chronology;
    }

    @Override // ve.a, ze.e, ze.i
    public final org.joda.time.a b(Object obj, DateTimeZone dateTimeZone) {
        return a(obj, null).withZone(dateTimeZone);
    }

    @Override // ze.b
    public final Class h() {
        return org.joda.time.i.class;
    }

    @Override // ve.a, ze.i
    public final int[] j(ye.e eVar, Object obj, org.joda.time.a aVar) {
        org.joda.time.i iVar = (org.joda.time.i) obj;
        int size = eVar.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = iVar.get(eVar.getFieldType(i3));
        }
        aVar.validate(eVar, iArr);
        return iArr;
    }
}
