package com.baidu.platform.comapi.map.b.b;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.x;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.ak;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GeoPoint f18848b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f18849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Queue<com.baidu.platform.comapi.map.b.a.c> f18850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.baidu.platform.comapi.map.b.a.c f18851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.baidu.platform.comapi.map.b.a.c f18852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.baidu.platform.comapi.map.b.a.b f18854i;
    private boolean j;
    private double k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f18856m;

    public d(MapController mapController) {
        super(mapController);
        this.f18850e = new LinkedList();
        this.f18853h = false;
        this.j = false;
        this.k = 0.0d;
        this.f18855l = false;
        this.f18856m = 0L;
    }

    private void b(MapStatus mapStatus) {
        MapViewInterface mapView;
        com.baidu.platform.comapi.map.b.a.b bVarA;
        Point pixels;
        com.baidu.platform.comapi.map.b.a.b bVarA2;
        Point pixels2;
        if (this.f18848b != null) {
            if (Math.abs(this.f18852g.c.f18825a) > 0.0d || Math.abs(this.f18852g.c.f18826b) > 0.0d) {
                com.baidu.platform.comapi.map.b.a.b bVarA3 = this.f18854i.f18831a.a();
                com.baidu.platform.comapi.map.b.a.b bVarA4 = this.f18854i.c.a();
                double d10 = bVarA4.f18821a;
                double d11 = bVarA3.f18821a;
                double d12 = (d10 - d11) * (d10 - d11);
                double d13 = bVarA4.f18822b;
                double d14 = bVarA3.f18822b;
                double dSqrt = Math.sqrt(((d13 - d14) * (d13 - d14)) + d12);
                if ((!MapController.isCompass || dSqrt >= 100.0d) && (mapView = this.f18840a.getMapView()) != null) {
                    if (MapController.isCompass || this.f18855l) {
                        this.f18855l = false;
                        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.a());
                        MapController mapController = this.f18840a;
                        if (mapController == null || mapController.getPointGesturesCenter() == null) {
                            MapController mapController2 = this.f18840a;
                            if (mapController2 == null || mapController2.getLatLngGesturesCenter() == null) {
                                bVarA = this.f18854i.c.a();
                            } else {
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18840a.getLatLngGesturesCenter());
                                if (geoPointLl2mc == null || (pixels = this.f18840a.getMapView().getProjection().toPixels(geoPointLl2mc, null)) == null) {
                                    return;
                                }
                                android.graphics.Point point = new android.graphics.Point(pixels.getIntX(), pixels.getIntY());
                                this.f18848b = geoPointLl2mc;
                                bVarA = new com.baidu.platform.comapi.map.b.a.b(point.x, point.y);
                            }
                        } else {
                            android.graphics.Point pointGesturesCenter = this.f18840a.getPointGesturesCenter();
                            if (pointGesturesCenter == null) {
                                return;
                            } else {
                                bVarA = new com.baidu.platform.comapi.map.b.a.b(pointGesturesCenter.x, pointGesturesCenter.y);
                            }
                        }
                        if (bVarA == null) {
                            return;
                        }
                        this.f18848b = mapView.getProjection().fromPixels((int) bVarA.f18821a, (int) bVarA.f18822b);
                        return;
                    }
                    MapController mapController3 = this.f18840a;
                    if (mapController3 == null || mapController3.getPointGesturesCenter() == null) {
                        MapController mapController4 = this.f18840a;
                        if (mapController4 == null || mapController4.getLatLngGesturesCenter() == null) {
                            bVarA2 = this.f18854i.c.a();
                        } else {
                            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18840a.getLatLngGesturesCenter());
                            if (geoPointLl2mc2 == null || (pixels2 = this.f18840a.getMapView().getProjection().toPixels(geoPointLl2mc2, null)) == null) {
                                return;
                            }
                            android.graphics.Point point2 = new android.graphics.Point(pixels2.getIntX(), pixels2.getIntY());
                            this.f18848b = geoPointLl2mc2;
                            bVarA2 = new com.baidu.platform.comapi.map.b.a.b(point2.x, point2.y);
                        }
                    } else {
                        android.graphics.Point pointGesturesCenter2 = this.f18840a.getPointGesturesCenter();
                        if (pointGesturesCenter2 == null) {
                            return;
                        }
                        this.f18848b = mapView.getProjection().fromPixels(pointGesturesCenter2.x, pointGesturesCenter2.y);
                        bVarA2 = new com.baidu.platform.comapi.map.b.a.b(pointGesturesCenter2.x, pointGesturesCenter2.y);
                    }
                    if (bVarA2 == null) {
                        return;
                    }
                    mapStatus.centerPtX = this.f18848b.getLongitude();
                    mapStatus.centerPtY = this.f18848b.getLatitude();
                    mapStatus.xOffset = (float) (bVarA2.f18821a - ((double) (((this.f18840a.getScreenWidth() / 2) + mapStatus.winRound.left) + mapStatus.xScreenOffset)));
                    mapStatus.yOffset = ((float) (bVarA2.f18822b - ((double) (((this.f18840a.getScreenHeight() / 2) + mapStatus.winRound.top) + mapStatus.yScreenOffset)))) * (-1.0f);
                }
            }
        }
    }

    private void c(MapStatus mapStatus) {
        com.baidu.platform.comapi.map.b.a.b bVar = this.f18854i;
        double dAbs = Math.abs(new com.baidu.platform.comapi.map.b.a.c(new com.baidu.platform.comapi.map.b.a.C0106a(bVar.f18832b.f18819a, bVar.c.f18819a), this.f18854i.f18832b).f18823a);
        com.baidu.platform.comapi.map.b.a.b bVar2 = this.f18854i;
        double dAbs2 = Math.abs(new com.baidu.platform.comapi.map.b.a.c(new com.baidu.platform.comapi.map.b.a.C0106a(bVar2.f18832b.f18820b, bVar2.c.f18820b), this.f18854i.f18832b).f18823a);
        double d10 = this.k;
        if (d10 == 0.0d || d10 * this.f18852g.f18824b >= 0.0d) {
            if (this.j) {
                mapStatus.rotation = (int) ((((double) this.c) + this.f18851f.f18823a) % 360.0d);
            } else {
                double d11 = this.f18852g.f18824b;
                boolean z10 = false;
                boolean z11 = (d11 < 1.0d && dAbs > 60.0d) || (d11 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d12 = this.f18852g.f18824b;
                if ((d12 > 1.0d && dAbs2 > 60.0d) || (d12 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d)) {
                    z10 = true;
                }
                if (z11 || z10) {
                    if (Math.abs(this.f18851f.f18823a) > (MapController.isCompass ? 30 : 10)) {
                        this.j = true;
                        this.f18840a.getGestureMonitor().c();
                        this.c = (int) (((double) this.c) - this.f18851f.f18823a);
                        if (MapController.isCompass) {
                            this.f18855l = true;
                            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.a());
                        }
                    }
                }
            }
            this.k = this.f18852g.f18824b;
        }
    }

    @Override // com.baidu.platform.comapi.map.b.b.a
    public void a(com.baidu.platform.comapi.map.b.a.b bVar) {
        MapViewInterface mapView = this.f18840a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f18840a.getMapStatus();
        com.baidu.platform.comapi.map.b.a.b bVarA = bVar.f18831a.a();
        this.f18848b = mapView.getProjection().fromPixels((int) bVarA.f18821a, (int) bVarA.f18822b);
        this.f18849d = this.f18840a.getZoomLevel();
        this.c = mapStatus.rotation;
        this.k = 0.0d;
    }

    @Override // com.baidu.platform.comapi.map.b.b.a
    public void a(com.baidu.platform.comapi.map.b.a.b bVar, MotionEvent motionEvent) {
        this.f18854i = bVar;
        this.f18851f = new com.baidu.platform.comapi.map.b.a.c(bVar.f18831a, bVar.c);
        this.f18852g = new com.baidu.platform.comapi.map.b.a.c(bVar.f18832b, bVar.c);
        List<ak> listeners = this.f18840a.getListeners();
        if (listeners != null) {
            x mapStatusInner = this.f18840a.getMapStatusInner();
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y6 = motionEvent.getY(1) - motionEvent.getY(0);
            android.graphics.Point point = new android.graphics.Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            android.graphics.Point point2 = new android.graphics.Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y6));
            for (int i3 = 0; i3 < listeners.size(); i3++) {
                ak akVar = listeners.get(i3);
                if (akVar != null && akVar.a(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        MapStatus mapStatus = this.f18840a.getMapStatus();
        if (this.f18840a.isEnableZoom()) {
            a(mapStatus);
        }
        if (this.f18840a.is3DGestureEnable() && this.f18840a.getMapControlMode() != MapController.MapControlMode.STREET) {
            if (mapStatus.overlooking == 0 && this.f18840a.isCanTouchMove()) {
                b(mapStatus);
            }
            c(mapStatus);
        }
        this.f18840a.setMapStatus(mapStatus);
        if (this.f18840a.isNaviMode() && this.f18840a.getNaviMapViewListener() != null) {
            this.f18840a.getNaviMapViewListener().onAction(520, null);
        }
        this.f18840a.mapStatusChangeStart();
        if (this.f18850e.size() >= 10) {
            this.f18850e.poll();
        }
        this.f18850e.offer(this.f18852g);
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.d());
        this.f18856m = System.currentTimeMillis();
    }

    private void a(MapStatus mapStatus) {
        float fLog = this.f18849d + ((float) (Math.log(this.f18851f.f18824b) / Math.log(2.0d)));
        mapStatus.level = fLog;
        if (fLog < 4.0f) {
            fLog = 4.0f;
        }
        mapStatus.level = fLog;
        if (fLog > 21.0f) {
            fLog = 21.0f;
        }
        mapStatus.level = fLog;
    }

    @Override // com.baidu.platform.comapi.map.b.b.a
    public void a(com.baidu.platform.comapi.map.b.a.b bVar, Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d> pair) {
        double d10;
        double latitude;
        MapViewInterface mapView = this.f18840a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f18840a.getMapStatus();
        int x = (int) bVar.f18833d.getX();
        int y6 = (int) bVar.f18833d.getY();
        if (x < 0) {
            x = 0;
        }
        if (y6 < 0) {
            y6 = 0;
        }
        GeoPoint geoPointFromPixels = mapView.getProjection().fromPixels((int) ((this.f18840a.getScreenWidth() / 2) + mapStatus.winRound.left + mapStatus.xScreenOffset), (int) ((this.f18840a.getScreenHeight() / 2) + mapStatus.winRound.top + mapStatus.yScreenOffset));
        if (geoPointFromPixels != null) {
            double longitude = geoPointFromPixels.getLongitude();
            latitude = geoPointFromPixels.getLatitude();
            d10 = longitude;
        } else {
            d10 = 0.0d;
            latitude = 0.0d;
        }
        this.f18840a.MapMsgProc(5, 1, (y6 << 16) | x, 0, 0, d10, latitude, 0.0d, 0.0d);
        this.f18840a.getGestureMonitor().a(this.f18840a.getZoomLevel());
        if (System.currentTimeMillis() - this.f18856m <= 100) {
            MapController mapController = this.f18840a;
            if (mapController.mIsInertialAnimation && mapController.isEnableZoom()) {
                a(this.f18840a.getMapStatus(), bVar, pair);
            }
        }
    }

    private int a() {
        if (!this.j) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f18850e);
        if (linkedList.size() < 2) {
            return 0;
        }
        int i3 = (int) (((com.baidu.platform.comapi.map.b.a.c) linkedList.get(linkedList.size() - 2)).f18823a * 8.0d);
        if (i3 >= 180) {
            return 179;
        }
        if (i3 <= -180) {
            return -179;
        }
        return i3;
    }

    private void a(MapStatus mapStatus, int i3) {
        if (i3 != 0) {
            mapStatus.rotation = (mapStatus.rotation + i3) % 360;
            this.f18840a.setMapStatusWithAnimation(mapStatus, 600);
        }
    }

    public void a(MapStatus mapStatus, com.baidu.platform.comapi.map.b.a.b bVar, Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d> pair) {
        if (pair != null) {
            int iA = a();
            Object obj = pair.first;
            double d10 = ((com.baidu.platform.comapi.map.b.a.d) obj).f18825a;
            Object obj2 = pair.second;
            if (d10 * ((com.baidu.platform.comapi.map.b.a.d) obj2).f18825a > 0.0d && ((com.baidu.platform.comapi.map.b.a.d) obj).f18826b * ((com.baidu.platform.comapi.map.b.a.d) obj2).f18826b > 0.0d) {
                a(mapStatus, iA);
                return;
            }
            double d11 = 1.0d;
            if (Math.abs(((com.baidu.platform.comapi.map.b.a.d) obj).f18825a - ((com.baidu.platform.comapi.map.b.a.d) obj2).f18825a) >= 1.0d && Math.abs(((com.baidu.platform.comapi.map.b.a.d) pair.first).f18826b - ((com.baidu.platform.comapi.map.b.a.d) pair.second).f18826b) >= 1.0d) {
                double dAbs = Math.abs(new com.baidu.platform.comapi.map.b.a.c(new com.baidu.platform.comapi.map.b.a.C0106a(bVar.f18832b.f18819a, bVar.c.f18819a), bVar.f18832b).f18823a);
                double dAbs2 = Math.abs(new com.baidu.platform.comapi.map.b.a.c(new com.baidu.platform.comapi.map.b.a.C0106a(bVar.f18832b.f18820b, bVar.c.f18820b), bVar.f18832b).f18823a);
                double d12 = this.k;
                if (d12 != 0.0d && d12 * this.f18852g.f18824b < 0.0d) {
                    a(mapStatus, iA);
                    return;
                }
                Object obj3 = pair.first;
                double d13 = ((com.baidu.platform.comapi.map.b.a.d) obj3).f18825a * ((com.baidu.platform.comapi.map.b.a.d) obj3).f18825a;
                Object obj4 = pair.second;
                float fSqrt = ((float) Math.sqrt((((com.baidu.platform.comapi.map.b.a.d) obj4).f18826b * ((com.baidu.platform.comapi.map.b.a.d) obj4).f18826b) + (((com.baidu.platform.comapi.map.b.a.d) obj3).f18826b * ((com.baidu.platform.comapi.map.b.a.d) obj3).f18826b) + (((com.baidu.platform.comapi.map.b.a.d) obj4).f18825a * ((com.baidu.platform.comapi.map.b.a.d) obj4).f18825a) + d13)) * 2.0f;
                if (fSqrt > (SysOSUtil.getInstance().getDensityDPI() * 100) / 320) {
                    mapStatus.hasAnimation = 1;
                    mapStatus.animationTime = 600;
                    com.baidu.platform.comapi.map.b.a.c cVar = null;
                    com.baidu.platform.comapi.map.b.a.c cVar2 = null;
                    int i3 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < this.f18850e.size()) {
                        com.baidu.platform.comapi.map.b.a.c cVarPoll = this.f18850e.poll();
                        double d14 = d11;
                        if (cVarPoll != null) {
                            com.baidu.platform.comapi.map.b.a.c cVar3 = cVar;
                            if (this.f18850e.isEmpty() && Math.abs(cVarPoll.f18824b - d14) < 0.01d) {
                                a(mapStatus, iA);
                                return;
                            } else if (cVarPoll.f18824b > d14) {
                                i11++;
                                cVar2 = cVarPoll;
                                cVar = cVar3;
                            } else {
                                i3++;
                                cVar = cVarPoll;
                            }
                        }
                        i10++;
                        d11 = d14;
                    }
                    double d15 = d11;
                    com.baidu.platform.comapi.map.b.a.c cVar4 = i11 >= i3 ? cVar2 : cVar;
                    if (cVar4 != null && Math.abs(cVar4.f18824b - d15) < 0.01d) {
                        a(mapStatus, iA);
                        return;
                    }
                    double d16 = cVar4.f18824b;
                    boolean z10 = (d16 < d15 && dAbs > 60.0d) || (d16 > d15 && Math.abs(dAbs - 180.0d) > 60.0d);
                    double d17 = cVar4.f18824b;
                    boolean z11 = (d17 > d15 && dAbs2 > 60.0d) || (d17 < d15 && Math.abs(dAbs2 - 180.0d) > 60.0d);
                    if (z10 || z11) {
                        if (Math.abs(this.f18851f.f18823a) > (MapController.isCompass ? 30 : 15)) {
                            a(mapStatus, iA);
                            return;
                        }
                    }
                    this.f18853h = cVar4.f18824b > d15;
                    float densityDPI = fSqrt / (800000 / SysOSUtil.getInstance().getDensityDPI());
                    float f10 = densityDPI > 2.0f ? 2.0f : densityDPI;
                    if (!this.f18853h) {
                        mapStatus.level -= f10;
                    } else {
                        mapStatus.level += f10;
                    }
                    float f11 = mapStatus.level;
                    if (f11 < 4.0f) {
                        f11 = 4.0f;
                    }
                    mapStatus.level = f11;
                    if (f11 > 21.0f) {
                        f11 = 21.0f;
                    }
                    mapStatus.level = f11;
                    if (iA != 0) {
                        mapStatus.rotation = (mapStatus.rotation + iA) % 360;
                    }
                    this.f18840a.setMapStatus(mapStatus);
                    this.f18840a.mIsAnimating = true;
                    return;
                }
                return;
            }
            a(mapStatus, iA);
        }
    }
}
