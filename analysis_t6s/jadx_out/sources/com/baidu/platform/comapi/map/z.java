package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.location.CoordinateUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class z {
    public static GeoPoint a(GeoPoint geoPoint) {
        Point pointBd09llTobd09mc = CoordinateUtil.bd09llTobd09mc(geoPoint.getLongitude(), geoPoint.getLatitude());
        if (pointBd09llTobd09mc != null) {
            return new GeoPoint(pointBd09llTobd09mc.getDoubleY(), pointBd09llTobd09mc.getDoubleX());
        }
        return null;
    }
}
