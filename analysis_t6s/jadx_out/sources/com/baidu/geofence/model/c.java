package com.baidu.geofence.model;

import android.location.Location;
import com.baidu.location.BDLocation;
import com.baidu.location.indoor.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    /* JADX WARN: Code duplicated, block: B:33:0x00fd  */
    public static boolean a(DPoint dPoint, List<DPoint> list) {
        int size = list.size();
        DPoint dPoint2 = list.get(0);
        int i3 = 0;
        int i10 = 1;
        while (i10 <= size) {
            if (!dPoint.equals(dPoint2)) {
                DPoint dPoint3 = list.get(i10 % size);
                if (dPoint.getLatitude() >= Math.min(dPoint2.getLatitude(), dPoint3.getLatitude()) && dPoint.getLatitude() <= Math.max(dPoint2.getLatitude(), dPoint3.getLatitude())) {
                    if (dPoint.getLatitude() <= Math.min(dPoint2.getLatitude(), dPoint3.getLatitude()) || dPoint.getLatitude() >= Math.max(dPoint2.getLatitude(), dPoint3.getLatitude())) {
                        if (dPoint.getLatitude() == dPoint3.getLatitude() && dPoint.getLongitude() <= dPoint3.getLongitude()) {
                            DPoint dPoint4 = list.get((i10 + 1) % size);
                            if (dPoint.getLatitude() < Math.min(dPoint2.getLatitude(), dPoint4.getLatitude()) || dPoint.getLatitude() > Math.max(dPoint2.getLatitude(), dPoint4.getLatitude())) {
                                i3 += 2;
                            } else {
                                i3++;
                            }
                        }
                    } else if (dPoint.getLongitude() > Math.max(dPoint2.getLongitude(), dPoint3.getLongitude())) {
                        continue;
                    } else if (dPoint2.getLatitude() != dPoint3.getLatitude() || dPoint.getLongitude() < Math.min(dPoint2.getLongitude(), dPoint3.getLongitude())) {
                        if (dPoint2.getLongitude() == dPoint3.getLongitude()) {
                            if (dPoint2.getLongitude() == dPoint.getLongitude()) {
                            }
                            i3++;
                        } else {
                            double longitude = dPoint2.getLongitude() + (((dPoint3.getLongitude() - dPoint2.getLongitude()) * (dPoint.getLatitude() - dPoint2.getLatitude())) / (dPoint3.getLatitude() - dPoint2.getLatitude()));
                            if (Math.abs(dPoint.getLongitude() - longitude) >= 2.0E-10d) {
                                if (dPoint.getLongitude() < longitude) {
                                    i3++;
                                }
                            }
                        }
                    }
                }
                i10++;
                dPoint2 = dPoint3;
            }
            return true;
        }
        return i3 % 2 != 0;
    }

    public static boolean a(BDLocation bDLocation, ArrayList<DPoint> arrayList) {
        double d10 = 0.0d;
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            latitude += arrayList.get(i3).getLatitude();
            longitude += arrayList.get(i3).getLongitude();
        }
        DPoint dPoint = new DPoint(latitude / ((double) arrayList.size()), longitude / ((double) arrayList.size()));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            double dA = u.a(arrayList.get(i10).getLatitude(), arrayList.get(i10).getLongitude(), dPoint.getLatitude(), dPoint.getLongitude());
            if (dA > d10) {
                d10 = dA;
            }
        }
        float[] fArr = new float[2];
        Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), dPoint.getLatitude(), dPoint.getLongitude(), fArr);
        return ((double) fArr[0]) < d10 + 500.0d;
    }
}
