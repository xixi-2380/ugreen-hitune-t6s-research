package com.baidu.platform.comapi.map.b;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapViewInterface;
import java.util.IllegalFormatException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f18858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuffer f18859b = new StringBuffer();
    private StringBuffer c = new StringBuffer();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MapController f18860d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        ZOOM_OUT,
        ZOOM_IN,
        FLING,
        MOVE,
        ROTATE,
        DOUBLE_CLICK_ZOOM_IN,
        TWO_CLICK_ZOOM_OUT,
        MOVE_OVERLOOK
    }

    public d(MapController mapController) {
        this.f18860d = mapController;
    }

    private void d(float f10) {
        this.f18858a = f10;
    }

    private boolean e(float f10) {
        return f10 > this.f18858a;
    }

    private boolean f(float f10) {
        return f10 < this.f18858a;
    }

    public void a() {
        a(a.FLING);
    }

    public void b(float f10) {
        a(a.DOUBLE_CLICK_ZOOM_IN);
        d(f10);
    }

    public void c(float f10) {
        a(a.TWO_CLICK_ZOOM_OUT);
        d(f10);
    }

    public void a(float f10) {
        if (e(f10)) {
            a(a.ZOOM_OUT);
        }
        if (f(f10)) {
            a(a.ZOOM_IN);
        }
        d(f10);
    }

    public void d() {
        a(a.MOVE_OVERLOOK);
    }

    public void b() {
        a(a.MOVE);
    }

    public void c() {
        a(a.ROTATE);
    }

    private String b(a aVar) {
        switch (e.f18869a[aVar.ordinal()]) {
            case 1:
            case 2:
                return "0";
            case 3:
                return "1";
            case 4:
                return "2";
            case 5:
                return "3";
            case 6:
                return "4";
            case 7:
                return "5";
            case 8:
                return "6";
            default:
                return "";
        }
    }

    private void a(a aVar) {
        MapViewInterface mapView;
        String strB;
        MapController mapController = this.f18860d;
        if (mapController == null || (mapView = mapController.getMapView()) == null) {
            return;
        }
        GeoPoint mapCenter = mapView.getMapCenter();
        try {
            strB = String.format("(%s,%d,%d,%d,%d)", b(aVar), Double.valueOf(mapCenter.getLongitudeE6()), Double.valueOf(mapCenter.getLatitudeE6()), Integer.valueOf((int) mapView.getZoomLevel()), Long.valueOf(System.currentTimeMillis()));
        } catch (IllegalFormatException unused) {
            strB = b(aVar);
        }
        StringBuffer stringBuffer = this.f18859b;
        if (stringBuffer == null) {
            return;
        }
        stringBuffer.append(strB);
        StringBuffer stringBuffer2 = this.c;
        if (stringBuffer2 == null) {
            return;
        }
        stringBuffer2.append(b(aVar));
    }
}
