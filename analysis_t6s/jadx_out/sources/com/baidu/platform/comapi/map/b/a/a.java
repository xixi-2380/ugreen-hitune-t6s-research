package com.baidu.platform.comapi.map.b.a;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.x;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.ak;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f18827a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18828b = false;
    private com.baidu.platform.comapi.map.b.a.C0106a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MapController f18829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0107a f18830e;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.b.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface InterfaceC0107a {
        boolean a(a aVar);
    }

    public a(InterfaceC0107a interfaceC0107a, MapController mapController) {
        this.f18830e = interfaceC0107a;
        this.f18829d = mapController;
    }

    private void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.c == null) {
            return;
        }
        com.baidu.platform.comapi.map.b.a.C0106a c0106aA = com.baidu.platform.comapi.map.b.a.C0106a.a(motionEvent);
        com.baidu.platform.comapi.map.b.a.C0106a c0106a = new com.baidu.platform.comapi.map.b.a.C0106a(this.c.f18819a, c0106aA.f18819a);
        com.baidu.platform.comapi.map.b.a.C0106a c0106a2 = new com.baidu.platform.comapi.map.b.a.C0106a(this.c.f18820b, c0106aA.f18820b);
        double dAbs = Math.abs(c0106a.b());
        boolean z10 = dAbs < 20.0d && Math.abs(c0106a2.b()) < 20.0d;
        boolean z11 = System.currentTimeMillis() - this.f18827a < 200;
        if (this.f18829d != null) {
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y6 = motionEvent.getY(1) - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y6));
            this.f18829d.getMapView();
            if (z10 && z11 && this.f18828b) {
                List<ak> listeners = this.f18829d.getListeners();
                x mapStatusInner = this.f18829d.getMapStatusInner();
                if (listeners != null) {
                    for (int i3 = 0; i3 < listeners.size(); i3++) {
                        ak akVar = listeners.get(i3);
                        if (akVar != null && akVar.d(point, point2, mapStatusInner)) {
                            return;
                        }
                    }
                }
                this.f18830e.a(this);
            }
        }
    }

    private void c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.c = com.baidu.platform.comapi.map.b.a.C0106a.a(motionEvent);
        this.f18828b = true;
    }

    public void a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f18827a = System.currentTimeMillis();
            return;
        }
        if (action != 5) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                }
            }
            b(motionEvent);
            a();
            return;
        }
        c(motionEvent);
    }

    private void a() {
        this.f18828b = false;
        this.c = null;
        this.f18827a = 0L;
    }
}
