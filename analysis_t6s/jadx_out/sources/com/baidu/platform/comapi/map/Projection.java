package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface Projection {
    GeoPoint fromPixels(int i3, int i10);

    float metersToEquatorPixels(float f10);

    Point toPixels(GeoPoint geoPoint, int i3, Point point);

    Point toPixels(GeoPoint geoPoint, Point point);

    Point world2Screen(float f10, float f11, float f12);
}
