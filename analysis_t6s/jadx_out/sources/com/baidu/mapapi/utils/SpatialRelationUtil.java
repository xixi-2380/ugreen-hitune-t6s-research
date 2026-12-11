package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SpatialRelationUtil {
    private static Point a(List<Point> list, Point point) {
        Point point2 = null;
        if (list != null && point != null && list.size() != 0) {
            if (list.size() < 2) {
                return null;
            }
            Point point3 = list.get(0);
            int size = list.size();
            int i3 = 1;
            while (true) {
                int i10 = size - 1;
                if (i3 <= i10) {
                    Point point4 = list.get(i3);
                    if ((i3 == i10 && point4.equals(point)) || point3.equals(point)) {
                        break;
                    }
                    Point pointA = a(point.doubleX, point.doubleY, point3.doubleX, point3.doubleY, point4.doubleX, point4.doubleY);
                    i3++;
                    point3 = point4;
                    point2 = pointA;
                    size = size;
                }
            }
            return point;
        }
        return point2;
    }

    public static LatLng getNearestDistancePointFromLine(List<LatLng> list, LatLng latLng) {
        if (list != null && list.size() != 0 && latLng != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<LatLng> it = list.iterator();
            while (it != null && it.hasNext()) {
                LatLng next = it.next();
                arrayList.add(new Point(next.longitude, next.latitude));
                if (next.equals(latLng)) {
                    return next;
                }
            }
            Point pointA = a(arrayList, new Point(latLng.longitude, latLng.latitude));
            if (pointA != null) {
                return new LatLng(pointA.doubleY, pointA.doubleX);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    public static LatLng getNearestPointFromLine(List<LatLng> list, LatLng latLng) {
        LatLng latLng2;
        LatLng latLng3 = null;
        if (list != null && list.size() != 0 && latLng != null) {
            int i3 = 0;
            while (i3 < list.size() - 1) {
                int i10 = i3 + 1;
                LatLng latLngA = a(list.get(i3), list.get(i10), latLng);
                if ((latLngA.latitude - list.get(i10).latitude) * (latLngA.latitude - list.get(i3).latitude) <= 0.0d) {
                    if ((latLngA.longitude - list.get(i10).longitude) * (latLngA.longitude - list.get(i3).longitude) > 0.0d) {
                        if (DistanceUtil.getDistance(latLng, list.get(i3)) < DistanceUtil.getDistance(latLng, list.get(i10))) {
                            latLng2 = list.get(i3);
                        } else {
                            latLng2 = list.get(i10);
                        }
                        latLngA = latLng2;
                    }
                } else {
                    if (DistanceUtil.getDistance(latLng, list.get(i3)) < DistanceUtil.getDistance(latLng, list.get(i10))) {
                        latLng2 = list.get(i3);
                    } else {
                        latLng2 = list.get(i10);
                    }
                    latLngA = latLng2;
                }
                if (latLng3 == null || DistanceUtil.getDistance(latLng, latLngA) < DistanceUtil.getDistance(latLng, latLng3)) {
                    latLng3 = latLngA;
                }
                i3 = i10;
            }
        }
        return latLng3;
    }

    public static boolean isCircleContainsPoint(LatLng latLng, int i3, LatLng latLng2) {
        return (latLng == null || i3 == 0 || latLng2 == null || DistanceUtil.getDistance(latLng, latLng2) > ((double) i3)) ? false : true;
    }

    public static boolean isPolygonContainsPoint(List<LatLng> list, LatLng latLng) {
        int i3;
        if (list == null || list.size() == 0 || latLng == null) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (latLng.longitude == list.get(i10).longitude && latLng.latitude == list.get(i10).latitude) {
                return true;
            }
        }
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            LatLng latLng2 = list.get(i11);
            i11++;
            LatLng latLng3 = list.get(i11 % size);
            double d10 = latLng2.latitude;
            double d11 = latLng3.latitude;
            if (d10 != d11 && latLng.latitude >= Math.min(d10, d11) && latLng.latitude < Math.max(latLng2.latitude, latLng3.latitude)) {
                double d12 = latLng.latitude;
                double d13 = latLng2.latitude;
                double d14 = latLng3.longitude;
                i3 = size;
                double d15 = latLng2.longitude;
                double d16 = (((d14 - d15) * (d12 - d13)) / (latLng3.latitude - d13)) + d15;
                double d17 = latLng.longitude;
                if (d16 == d17) {
                    return true;
                }
                if (d16 < d17) {
                    i12++;
                }
            } else {
                i3 = size;
            }
            size = i3;
        }
        return i12 % 2 == 1;
    }

    private static Point a(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d14 - d12;
        double d17 = d15 - d13;
        double d18 = ((d11 - d13) * d17) + ((d10 - d12) * d16);
        if (d18 <= 0.0d) {
            return new Point(d12, d13);
        }
        double d19 = (d17 * d17) + (d16 * d16);
        if (d18 >= d19) {
            return new Point(d14, d15);
        }
        double d20 = d18 / d19;
        return new Point((d16 * d20) + d12, (d17 * d20) + d13);
    }

    private static LatLng a(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
        GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLng3);
        double dSqrt = Math.sqrt(((geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()) * (geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6())) + ((geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()) * (geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6())));
        double latitudeE6 = (((geoPointLl2mc3.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()) * (geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6())) + ((geoPointLl2mc3.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()) * (geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()))) / (dSqrt * dSqrt);
        return CoordUtil.mc2ll(new GeoPoint(((geoPointLl2mc2.getLatitudeE6() - geoPointLl2mc.getLatitudeE6()) * latitudeE6) + geoPointLl2mc.getLatitudeE6(), ((geoPointLl2mc2.getLongitudeE6() - geoPointLl2mc.getLongitudeE6()) * latitudeE6) + geoPointLl2mc.getLongitudeE6()));
    }
}
