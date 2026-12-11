package U3;

import C4.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Ac.c {
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f5200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f5201e;

    public static Serializable E1(int i3, w wVar) {
        if (i3 == 0) {
            return Double.valueOf(Double.longBitsToDouble(wVar.l()));
        }
        if (i3 == 1) {
            return Boolean.valueOf(wVar.q() == 1);
        }
        if (i3 == 2) {
            return G1(wVar);
        }
        if (i3 != 3) {
            if (i3 == 8) {
                return F1(wVar);
            }
            if (i3 != 10) {
                if (i3 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(wVar.l()));
                wVar.B(2);
                return date;
            }
            int iT = wVar.t();
            ArrayList arrayList = new ArrayList(iT);
            for (int i10 = 0; i10 < iT; i10++) {
                Serializable serializableE1 = E1(wVar.q(), wVar);
                if (serializableE1 != null) {
                    arrayList.add(serializableE1);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strG1 = G1(wVar);
            int iQ = wVar.q();
            if (iQ == 9) {
                return map;
            }
            Serializable serializableE2 = E1(iQ, wVar);
            if (serializableE2 != null) {
                map.put(strG1, serializableE2);
            }
        }
    }

    public static HashMap F1(w wVar) {
        int iT = wVar.t();
        HashMap map = new HashMap(iT);
        for (int i3 = 0; i3 < iT; i3++) {
            String strG1 = G1(wVar);
            Serializable serializableE1 = E1(wVar.q(), wVar);
            if (serializableE1 != null) {
                map.put(strG1, serializableE1);
            }
        }
        return map;
    }

    public static String G1(w wVar) {
        int iV = wVar.v();
        int i3 = wVar.c;
        wVar.B(iV);
        return new String(wVar.f646b, i3, iV);
    }
}
