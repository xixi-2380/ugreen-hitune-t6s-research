package com.baidu.platform.comapi.map;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ak {
    void a();

    void a(MotionEvent motionEvent);

    void a(com.baidu.mapsdkplatform.comapi.map.x xVar);

    void a(GeoPoint geoPoint);

    void a(String str);

    void a(GL10 gl10, com.baidu.mapsdkplatform.comapi.map.x xVar);

    void a(boolean z10);

    void a(boolean z10, int i3);

    boolean a(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar);

    boolean a(Point point, com.baidu.mapsdkplatform.comapi.map.x xVar);

    boolean a(MotionEvent motionEvent, float f10, float f11, com.baidu.mapsdkplatform.comapi.map.x xVar);

    void b();

    void b(com.baidu.mapsdkplatform.comapi.map.x xVar);

    void b(GeoPoint geoPoint);

    boolean b(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar);

    boolean b(String str);

    void c();

    void c(com.baidu.mapsdkplatform.comapi.map.x xVar);

    void c(GeoPoint geoPoint);

    boolean c(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar);

    void d();

    void d(GeoPoint geoPoint);

    boolean d(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar);

    void e(GeoPoint geoPoint);
}
