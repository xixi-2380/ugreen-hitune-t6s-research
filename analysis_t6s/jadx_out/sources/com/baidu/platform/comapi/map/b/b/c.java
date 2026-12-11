package com.baidu.platform.comapi.map.b.b;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.x;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.ak;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18846b;
    private long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MapController f18847d;

    public c(MapController mapController) {
        super(mapController);
        this.f18846b = true;
        this.f18847d = mapController;
    }

    @Override // com.baidu.platform.comapi.map.b.b.a
    public void a(com.baidu.platform.comapi.map.b.a.b bVar, MotionEvent motionEvent) {
        com.baidu.platform.comapi.map.b.a.C0106a c0106a = bVar.f18832b;
        com.baidu.platform.comapi.map.b.a.C0106a c0106a2 = bVar.c;
        MapStatus mapStatus = this.f18847d.getMapStatus();
        double d10 = c0106a2.f18819a.f18822b - c0106a.f18819a.f18822b;
        double d11 = c0106a2.f18820b.f18822b - c0106a.f18820b.f18822b;
        double d12 = d10 * d11;
        if (d12 > 0.0d) {
            a(d10, mapStatus);
        } else if (d12 == 0.0d) {
            if (d10 != 0.0d) {
                a(d10, mapStatus);
            } else if (d11 != 0.0d) {
                a(d11, mapStatus);
            }
        } else if (Math.abs(d10) > Math.abs(d11)) {
            a(d10, mapStatus);
        } else {
            a(d11, mapStatus);
        }
        float x = motionEvent.getX(1) - motionEvent.getX(0);
        float y6 = motionEvent.getY(1) - motionEvent.getY(0);
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y6));
        List<ak> listeners = this.f18847d.getListeners();
        if (listeners != null) {
            x mapStatusInner = this.f18847d.getMapStatusInner();
            for (int i3 = 0; i3 < listeners.size(); i3++) {
                ak akVar = listeners.get(i3);
                if (akVar != null && akVar.c(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        this.f18847d.setMapStatus(mapStatus);
        if (this.f18846b) {
            this.f18846b = false;
            this.f18847d.getGestureMonitor().d();
        }
    }

    @Override // com.baidu.platform.comapi.map.b.b.a
    public void a(com.baidu.platform.comapi.map.b.a.b bVar, Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d> pair) {
        MapStatus mapStatus = this.f18847d.getMapStatus();
        if (mapStatus.bOverlookSpringback) {
            if (mapStatus.overlooking > 0) {
                mapStatus.overlooking = 0;
            } else {
                mapStatus.overlooking = mapStatus.minOverlooking;
            }
            this.f18847d.setMapStatusWithAnimation(mapStatus, 200);
        }
    }

    private void a(double d10, MapStatus mapStatus) {
        if (this.c == 0) {
            this.c = System.currentTimeMillis();
        }
        this.c = System.currentTimeMillis();
        if (0 > 50 || Math.abs(d10) < 4.0d) {
            return;
        }
        if (d10 > 0.0d) {
            mapStatus.overlooking -= 4;
        } else {
            mapStatus.overlooking = (int) (((double) mapStatus.overlooking) + 2.0d);
        }
    }
}
