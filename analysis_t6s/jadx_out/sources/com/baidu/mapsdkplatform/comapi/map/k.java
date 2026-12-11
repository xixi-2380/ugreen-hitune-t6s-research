package com.baidu.mapsdkplatform.comapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class k {
    private static double a(double d10) {
        return (d10 * 3.141592653589793d) / 180.0d;
    }

    private static double b(double d10) {
        return (d10 / 3.141592653589793d) * 180.0d;
    }

    private static double c(LatLng latLng, LatLng latLng2) {
        double dA = a(latLng.latitude);
        double dA2 = a(latLng2.latitude);
        double dA3 = a(latLng.longitude);
        double dA4 = a(latLng2.longitude);
        return Math.acos((Math.cos(Math.abs(dA4 - dA3)) * Math.cos(dA2) * Math.cos(dA)) + (Math.sin(dA2) * Math.sin(dA)));
    }

    private static LatLng a(LatLng latLng, LatLng latLng2, double d10, double d11) {
        double d12 = latLng.latitude;
        double d13 = latLng2.latitude;
        double d14 = latLng.longitude;
        double d15 = latLng2.longitude;
        double dSin = Math.sin((1.0d - d10) * d11) / Math.sin(d11);
        double dSin2 = Math.sin(d10 * d11) / Math.sin(d11);
        double dA = a(d12);
        double dA2 = a(d13);
        double dA3 = a(d14);
        double dA4 = a(d15);
        double dCos = (Math.cos(dA4) * Math.cos(dA2) * dSin2) + (Math.cos(dA3) * Math.cos(dA) * dSin);
        double dSin3 = (Math.sin(dA4) * Math.cos(dA2) * dSin2) + (Math.sin(dA3) * Math.cos(dA) * dSin);
        return new LatLng(b(Math.atan2((Math.sin(dA2) * dSin2) + (Math.sin(dA) * dSin), Math.sqrt(Math.pow(dSin3, 2.0d) + Math.pow(dCos, 2.0d)))), b(Math.atan2(dSin3, dCos)));
    }

    public static List<LatLng> b(LatLng latLng, LatLng latLng2) {
        double dA = a(latLng, latLng2);
        ArrayList arrayList = new ArrayList();
        if (150000.0d > dA || dA < 250000.0d) {
            arrayList.add(latLng);
            arrayList.add(latLng2);
            return arrayList;
        }
        double dRound = Math.round(dA / 150000.0d);
        double dC = c(latLng, latLng2);
        arrayList.add(latLng);
        double d10 = 0.0d;
        while (d10 < dRound) {
            LatLng latLng3 = latLng;
            LatLng latLng4 = latLng2;
            arrayList.add(a(latLng3, latLng4, d10 / dRound, dC));
            d10 += 1.0d;
            latLng = latLng3;
            latLng2 = latLng4;
        }
        arrayList.add(latLng2);
        return arrayList;
    }

    public static double a(LatLng latLng, LatLng latLng2) {
        if (latLng != null && latLng2 != null) {
            Point pointLl2point = CoordUtil.ll2point(latLng);
            Point pointLl2point2 = CoordUtil.ll2point(latLng2);
            if (pointLl2point != null && pointLl2point2 != null) {
                return CoordUtil.getDistance(pointLl2point, pointLl2point2);
            }
        }
        return -1.0d;
    }
}
