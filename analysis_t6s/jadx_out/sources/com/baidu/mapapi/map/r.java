package com.baidu.mapapi.map;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class r implements com.baidu.platform.comapi.map.ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MapView f17874a;

    public r(MapView mapView) {
        this.f17874a = mapView;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a() {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void b() {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void c() {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void d() {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(MotionEvent motionEvent) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void b(com.baidu.mapsdkplatform.comapi.map.x xVar) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void c(GeoPoint geoPoint) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void d(GeoPoint geoPoint) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(com.baidu.mapsdkplatform.comapi.map.x xVar) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void b(GeoPoint geoPoint) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean c(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean d(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(GeoPoint geoPoint) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean b(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void c(com.baidu.mapsdkplatform.comapi.map.x xVar) {
        String str;
        if (this.f17874a.f17543e == null || this.f17874a.f17543e.getController() == null) {
            return;
        }
        float zoomLevel = this.f17874a.f17543e.getZoomLevel();
        if (zoomLevel < this.f17874a.f17543e.getController().mMinZoomLevel) {
            zoomLevel = this.f17874a.f17543e.getController().mMinZoomLevel;
        } else if (zoomLevel > this.f17874a.f17543e.getController().mMaxZoomLevel) {
            zoomLevel = this.f17874a.f17543e.getController().mMaxZoomLevel;
        }
        if (Math.abs(this.f17874a.f17556u - zoomLevel) > CropImageView.DEFAULT_ASPECT_RATIO) {
            int i3 = MapView.f17540q.get(Math.round(zoomLevel));
            int zoomUnitsInMeter = (int) (((double) i3) / this.f17874a.f17543e.getController().getZoomUnitsInMeter());
            if (this.f17874a.f17551o != null) {
                int i10 = zoomUnitsInMeter / 2;
                this.f17874a.f17551o.setPadding(i10, 0, i10, 0);
            }
            if (i3 >= 1000) {
                str = String.format(" %d公里 ", Integer.valueOf(i3 / 1000));
            } else {
                str = String.format(" %d米 ", Integer.valueOf(i3));
            }
            if (this.f17874a.f17549m != null) {
                this.f17874a.f17549m.setText(str);
            }
            if (this.f17874a.f17550n != null) {
                this.f17874a.f17550n.setText(str);
            }
            this.f17874a.f17556u = zoomLevel;
        }
        this.f17874a.d();
        this.f17874a.requestLayout();
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(String str) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean b(String str) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(GL10 gl10, com.baidu.mapsdkplatform.comapi.map.x xVar) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void a(boolean z10, int i3) {
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean a(Point point, Point point2, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean a(Point point, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public boolean a(MotionEvent motionEvent, float f10, float f11, com.baidu.mapsdkplatform.comapi.map.x xVar) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.ak
    public void e(GeoPoint geoPoint) {
    }
}
