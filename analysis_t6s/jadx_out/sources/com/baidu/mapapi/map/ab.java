package com.baidu.mapapi.map;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ab implements com.baidu.platform.comapi.map.ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TextureMapView f17833a;

    public ab(TextureMapView textureMapView) {
        this.f17833a = textureMapView;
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
        if (this.f17833a.f17763b == null || this.f17833a.f17763b.getController() == null) {
            return;
        }
        float zoomLevel = this.f17833a.f17763b.getZoomLevel();
        if (zoomLevel < this.f17833a.f17763b.getController().mMinZoomLevel) {
            zoomLevel = this.f17833a.f17763b.getController().mMinZoomLevel;
        } else if (zoomLevel > this.f17833a.f17763b.getController().mMaxZoomLevel) {
            zoomLevel = this.f17833a.f17763b.getController().mMaxZoomLevel;
        }
        if (Math.abs(this.f17833a.f17774r - zoomLevel) > CropImageView.DEFAULT_ASPECT_RATIO) {
            Integer num = (Integer) TextureMapView.f17760q.get(Math.round(zoomLevel));
            int iIntValue = num.intValue();
            int zoomUnitsInMeter = (int) (((double) iIntValue) / this.f17833a.f17763b.getController().getZoomUnitsInMeter());
            if (this.f17833a.f17772o != null) {
                int i3 = zoomUnitsInMeter / 2;
                this.f17833a.f17772o.setPadding(i3, 0, i3, 0);
            }
            if (iIntValue >= 1000) {
                str = String.format(" %d公里 ", Integer.valueOf(iIntValue / 1000));
            } else {
                str = String.format(" %d米 ", num);
            }
            if (this.f17833a.f17770m != null) {
                this.f17833a.f17770m.setText(str);
            }
            if (this.f17833a.f17771n != null) {
                this.f17833a.f17771n.setText(str);
            }
            this.f17833a.f17774r = zoomLevel;
        }
        this.f17833a.d();
        this.f17833a.requestLayout();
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
