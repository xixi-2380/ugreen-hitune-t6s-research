package com.baidu.platform.comapi.location;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.basestruct.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinateUtilEx {
    public static Point Coordinate_encryptEx(float f10, float f11, String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("")) {
            str = "bd09ll";
        }
        switch (str) {
            case "bd09ll":
                return CoordinateUtil.bd09llTobd09mc(f10, f11);
            case "bd09mc":
                return new Point(f10, f11);
            case "gcj02":
                return CoordinateUtil.gcj02Tobd09mc(f10, f11);
            case "wgs84":
                return CoordinateUtil.wgs84Tobd09mc(f10, f11);
            default:
                return null;
        }
    }

    public static ArrayList<Point> Coordinate_encryptExArray(ArrayList<Point> arrayList, String str) {
        Point pointBd09llTobd09mc;
        String str2 = str;
        Point point = null;
        if (str2 == null) {
            return null;
        }
        if (str2.equals("")) {
            str2 = "bd09ll";
        }
        if (!str2.equals("bd09ll") && !str2.equals("bd09mc") && !str2.equals("gcj02") && !str2.equals("wgs84")) {
            return null;
        }
        int size = arrayList.size();
        float[] fArr = new float[size];
        float[] fArr2 = new float[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            fArr[i3] = arrayList.get(i3).getIntX() / 100000.0f;
            fArr2[i3] = arrayList.get(i3).getIntY() / 100000.0f;
        }
        ArrayList<Point> arrayList2 = new ArrayList<>();
        int i10 = 0;
        while (i10 < size) {
            switch (str2) {
                case "bd09ll":
                    pointBd09llTobd09mc = CoordinateUtil.bd09llTobd09mc(fArr[i10], fArr2[i10]);
                    break;
                case "bd09mc":
                    pointBd09llTobd09mc = new Point(fArr[i10], fArr2[i10]);
                    break;
                case "gcj02":
                    pointBd09llTobd09mc = CoordinateUtil.gcj02Tobd09mc(fArr[i10], fArr2[i10]);
                    break;
                case "wgs84":
                    pointBd09llTobd09mc = CoordinateUtil.wgs84Tobd09mc(fArr[i10], fArr2[i10]);
                    break;
                default:
                    pointBd09llTobd09mc = point;
                    break;
            }
            if (pointBd09llTobd09mc != null) {
                arrayList2.add(pointBd09llTobd09mc);
            }
            i10++;
            size = size;
            point = null;
        }
        return arrayList2;
    }

    public static double getDistanceByMc(Point point, Point point2) {
        return CoordinateUtil.getDistanceByMc(point.getDoubleX(), point.getDoubleY(), point2.getDoubleX(), point2.getDoubleY());
    }

    @Deprecated
    public static a getGeoComplexPointFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToComplexPt(str);
    }

    @Deprecated
    public static a getGeoComplexPtBoundFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToComplexPtBound(str);
    }

    public static Point getGeoPointFromString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return CoordinateUtil.geoStringToPoint(str);
    }

    public static String getStringFromGeoPoint(Point point) {
        return CoordinateUtil.pointToGeoString(point);
    }

    public static double getDistanceByMc(GeoPoint geoPoint, GeoPoint geoPoint2) {
        return CoordinateUtil.getDistanceByMc(geoPoint.getLongitude(), geoPoint.getLatitude(), geoPoint2.getLongitude(), geoPoint2.getLatitude());
    }
}
