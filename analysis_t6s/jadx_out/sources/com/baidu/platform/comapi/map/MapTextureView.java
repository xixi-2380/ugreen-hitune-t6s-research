package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.MapBound;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.facebook.react.uimanager.ViewProps;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MapTextureView extends h implements MapRenderModeChangeListener, MapViewInterface, aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.baidu.mapsdkplatform.comapi.map.d f18740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected MapController f18741b;
    protected ae c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected l f18742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected o f18743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f18744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f18745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected List<Overlay> f18746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ab f18747i;
    protected al j;
    protected GestureDetector k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<BmLayer> f18748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f18749m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            GeoPoint geoPointFromPixels;
            super.onLongPress(motionEvent);
            MapController mapController = MapTextureView.this.f18741b;
            if (mapController == null || mapController.getBaseMap() == null) {
                return;
            }
            MapController mapController2 = MapTextureView.this.f18741b;
            if (mapController2.mIsMapLoadFinish) {
                String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), MapTextureView.this.f18741b.nearlyRadius);
                if (strGetNearlyObjID == null || strGetNearlyObjID.equals("")) {
                    MapTextureView mapTextureView = MapTextureView.this;
                    if (mapTextureView.f18741b.mListeners != null) {
                        geoPointFromPixels = mapTextureView.getProjection() != null ? MapTextureView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                        if (geoPointFromPixels == null) {
                            return;
                        }
                        for (ak akVar : MapTextureView.this.f18741b.mListeners) {
                            if (akVar != null) {
                                akVar.c(geoPointFromPixels);
                            }
                        }
                        return;
                    }
                    return;
                }
                MapTextureView mapTextureView2 = MapTextureView.this;
                if (mapTextureView2.f18741b.mListeners != null) {
                    geoPointFromPixels = mapTextureView2.getProjection() != null ? MapTextureView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                    for (ak akVar2 : MapTextureView.this.f18741b.mListeners) {
                        if (akVar2 != null) {
                            if (akVar2.b(strGetNearlyObjID)) {
                                MapTextureView.this.f18741b.mHasMapObjDraging = true;
                            } else if (geoPointFromPixels != null) {
                                akVar2.c(geoPointFromPixels);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface c {
        void a(int i3);
    }

    public MapTextureView(Context context) {
        super(context);
        this.f18741b = null;
        this.c = null;
        this.f18742d = null;
        this.f18743e = null;
        this.f18748l = new ArrayList();
        this.f18746h = new ArrayList();
        a(context);
    }

    private void a(Context context) {
        setEGLContextClientVersion(2);
        this.j = new al();
        this.k = new GestureDetector(context, this.j);
        this.j.a(new b());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayer(BmLayer bmLayer) {
        return a(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayerBelow(Overlay overlay, BmLayer bmLayer) {
        return overlay != null ? a(overlay.mLayerID, bmLayer) : a(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addOverlay(Overlay overlay) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || (mapController = this.f18741b) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        if (overlay instanceof InnerOverlay) {
            InnerOverlay innerOverlay = (InnerOverlay) overlay;
            if (innerOverlay.mBaseMap == null) {
                innerOverlay.mBaseMap = getController().getBaseMap();
            }
            if (!innerOverlay.addedToMapView()) {
                return false;
            }
            this.f18746h.add(overlay);
            this.c.a(innerOverlay);
            return true;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            long jAddLayer = baseMap.AddLayer(itemizedOverlay.getUpdateType(), 0, MapController.ITEM_LAYER_TAG);
            overlay.mLayerID = jAddLayer;
            if (jAddLayer == 0) {
                return false;
            }
            this.f18746h.add(overlay);
            itemizedOverlay.a();
            baseMap.SetLayersClickable(overlay.mLayerID, true);
            baseMap.ShowLayers(overlay.mLayerID, true);
            baseMap.UpdateLayers(overlay.mLayerID);
            return true;
        }
        return false;
    }

    public void animateTo(MapStatus mapStatus, int i3) {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i3);
        }
    }

    public void attachBaseMapController(MapController mapController) {
        o oVar = new o(this, this);
        this.f18743e = oVar;
        this.f18741b = mapController;
        oVar.a(mapController.getBaseMap());
        setEGLContextFactory(new a());
        setRenderer(this.f18743e);
        setRenderMode(0);
        this.f18743e.a(true);
        ae aeVar = new ae(this.f18741b.getBaseMap());
        this.c = aeVar;
        this.f18741b.setOverlayMapCallBack(aeVar);
        this.f18741b.setMapViewInterface(this);
        b();
        this.f18741b.setMapRenderModeChangeListener(this);
        this.f18742d = new l(this.f18741b);
        this.j.a(this.f18741b);
    }

    public void b() {
        MapController mapController = this.f18741b;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        c();
    }

    public void c() {
        MapController mapController = this.f18741b;
        if (mapController == null || mapController.getBaseMap() == null || this.c == null) {
            return;
        }
        this.f18746h.clear();
        this.c.a();
    }

    public void destroyForMultiViews() {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            mapController.unInitForMultiTextureView();
            this.f18741b = null;
        }
        ae aeVar = this.c;
        if (aeVar != null) {
            aeVar.a();
            this.c = null;
        }
        this.f18742d = null;
    }

    public void doCaptureMapView(com.baidu.platform.comapi.map.c cVar, int i3, int i10, Bitmap.Config config) {
        this.f18743e.a(cVar, i3, i10, config);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean enable3D() {
        return false;
    }

    public com.baidu.mapsdkplatform.comapi.map.d getBaseMap() {
        return this.f18740a;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<BmLayer> getBmlayers() {
        return this.f18748l;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapController getController() {
        return this.f18741b;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getCurrentMapStatus() {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            return mapController.getCurrentMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getCurrentZoomLevel() {
        MapController mapController = this.f18741b;
        return mapController != null ? mapController.getCurrentZoomLevel() : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.GeoBound getGeoRound() {
        MapController mapController = this.f18741b;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().geoRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getLatitudeSpan() {
        MapStatus mapStatus = getMapStatus();
        l lVar = (l) getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = lVar.fromPixels(winRound.left, winRound.top);
        MapStatus.WinRound winRound2 = mapStatus.winRound;
        return (int) Math.abs(geoPointFromPixels.getLatitude() - lVar.fromPixels(winRound2.right - 1, winRound2.bottom - 1).getLatitude());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getLongitudeSpan() {
        MapStatus mapStatus = getMapStatus();
        l lVar = (l) getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = lVar.fromPixels(winRound.left, winRound.top);
        MapStatus.WinRound winRound2 = mapStatus.winRound;
        return (int) Math.abs(lVar.fromPixels(winRound2.right - 1, winRound2.bottom - 1).getLongitude() - geoPointFromPixels.getLongitude());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public GeoPoint getMapCenter() {
        MapController mapController = this.f18741b;
        if (mapController == null) {
            return null;
        }
        MapStatus mapStatus = mapController.getMapStatus();
        return new GeoPoint(mapStatus.centerPtY, mapStatus.centerPtX);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getMapRotation() {
        MapController mapController = this.f18741b;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().rotation;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getMapStatus() {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            return mapController.getMapStatus();
        }
        return null;
    }

    public synchronized Overlay getOverlay(int i3) {
        for (Overlay overlay : this.f18746h) {
            if (overlay.mType == i3) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<Overlay> getOverlays() {
        return this.f18746h;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getOverlooking() {
        MapController mapController = this.f18741b;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().overlooking;
    }

    public Overlay getPopupOverlay() {
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public Projection getProjection() {
        return this.f18742d;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.WinRound getWinRound() {
        MapController mapController = this.f18741b;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().winRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomLevel() {
        MapController mapController = this.f18741b;
        return mapController != null ? mapController.getZoomLevel() : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound) {
        return getZoomToBound(mapBound, this.f18744f, this.f18745g);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound, int i3, int i10) {
        if (this.f18741b == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ViewProps.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt(ViewProps.BOTTOM, mapBound.leftBottomPt.getIntY());
        bundle.putInt(ViewProps.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt(ViewProps.TOP, mapBound.rightTopPt.getIntY());
        return this.f18741b.getZoomToBoundF(bundle);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isBaseIndoorMap() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isSatellite() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isStreetRoad() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isTraffic() {
        return false;
    }

    public void listenMapRenderMessage(c cVar) {
        this.f18749m = cVar;
    }

    public void onDestroy() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.f18740a;
        if (dVar != null) {
            List<ak> list = dVar.f18198h;
            if (list != null) {
                for (ak akVar : list) {
                    if (akVar != null) {
                        akVar.d();
                    }
                }
            }
            this.f18740a.L();
            this.f18740a = null;
        }
        this.f18741b.unInit();
        this.f18741b = null;
        this.c.a();
        this.c = null;
        this.f18742d = null;
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onMapRenderModeChange(int i3) {
        ab abVar;
        c cVar = this.f18749m;
        if (cVar != null) {
            cVar.a(i3);
        }
        if (i3 == 1) {
            requestRender();
            return;
        }
        if (i3 == 0) {
            if (getRenderMode() != 0) {
                setRenderMode(0);
            }
        } else {
            if (i3 != 2 || (abVar = this.f18747i) == null) {
                return;
            }
            abVar.a();
        }
    }

    @Override // com.baidu.platform.comapi.map.h
    public void onPause() {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            mapController.getBaseMap().OnPause();
        }
        super.onPause();
    }

    public void onRecycle() {
        MapController mapController = this.f18741b;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f18741b.getBaseMap().ResetImageRes();
    }

    @Override // com.baidu.platform.comapi.map.h
    public void onResume() {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            mapController.getBaseMap().OnResume();
        }
        super.onResume();
    }

    @Override // com.baidu.platform.comapi.map.h, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i10) {
        super.onSurfaceTextureAvailable(surfaceTexture, i3, i10);
        this.f18744f = i3;
        this.f18745g = i10;
        MapController mapController = this.f18741b;
        if (mapController != null) {
            if (mapController.getMapViewSurfaceListener() != null) {
                this.f18741b.getMapViewSurfaceListener().onSurfaceChanged(i3, i10);
            }
            MapStatus mapStatus = getMapStatus();
            MapStatus.WinRound winRound = mapStatus.winRound;
            this.f18744f = Math.abs(winRound.right - winRound.left);
            MapStatus.WinRound winRound2 = mapStatus.winRound;
            this.f18745g = Math.abs(winRound2.bottom - winRound2.top);
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.f18740a;
        if (dVar != null) {
            dVar.a(this.f18744f, this.f18745g);
        }
    }

    @Override // com.baidu.platform.comapi.map.h, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureDestroyed(surfaceTexture);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.h, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i10) {
        super.onSurfaceTextureSizeChanged(surfaceTexture, i3, i10);
        this.f18744f = i3;
        this.f18745g = i10;
        o oVar = this.f18743e;
        oVar.f18991a = i3;
        oVar.f18992b = i10;
        oVar.c = 0;
        if (this.f18741b != null) {
            MapStatus mapStatus = getMapStatus();
            MapStatus.WinRound winRound = mapStatus.winRound;
            winRound.left = 0;
            winRound.top = 0;
            winRound.bottom = i10;
            winRound.right = i3;
            this.f18741b.setMapStatusWithAnimation(mapStatus, 4, 0);
            if (this.f18741b.getMapViewSurfaceListener() != null) {
                this.f18741b.getMapViewSurfaceListener().onSurfaceChanged(i3, i10);
            }
            MapStatus mapStatus2 = getMapStatus();
            MapStatus.WinRound winRound2 = mapStatus2.winRound;
            int iAbs = Math.abs(winRound2.right - winRound2.left);
            MapStatus.WinRound winRound3 = mapStatus2.winRound;
            int iAbs2 = Math.abs(winRound3.bottom - winRound3.top);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b bVarA = com.baidu.mapsdkplatform.comapi.commonutils.b.a();
                StringBuilder sbL = androidx.media3.common.d.l(iAbs, iAbs2, "MapTextureView winRoundWidth = ", ";winRoundHeight = ", ";mWidth = ");
                sbL.append(this.f18744f);
                sbL.append(";mHeight = ");
                sbL.append(this.f18745g);
                bVarA.a(sbL.toString());
            }
            if (iAbs > 0 && iAbs2 > 0) {
                this.f18744f = iAbs;
                this.f18745g = iAbs2;
            }
            this.f18741b.setScreenSize(this.f18744f, this.f18745g);
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.f18740a;
        if (dVar != null) {
            dVar.a(this.f18744f, this.f18745g);
        }
    }

    @Override // com.baidu.platform.comapi.map.h, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // android.view.View, com.baidu.platform.comapi.map.MapViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            GestureDetector gestureDetector = this.k;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            MapController mapController = this.f18741b;
            if (mapController == null || !mapController.handleTouchEvent(motionEvent)) {
                return super.onTouchEvent(motionEvent);
            }
            return true;
        } catch (Exception unused) {
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void refresh(Overlay overlay) {
        if (overlay == null || this.f18741b == null) {
            return;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            if (itemizedOverlay.b()) {
                if (itemizedOverlay.getAllItem().size() <= 0) {
                    this.f18741b.getBaseMap().ClearLayer(overlay.mLayerID);
                    this.f18741b.getBaseMap().ShowLayers(overlay.mLayerID, false);
                    this.f18741b.getBaseMap().UpdateLayers(overlay.mLayerID);
                } else {
                    this.f18741b.getBaseMap().ShowLayers(overlay.mLayerID, true);
                    this.f18741b.getBaseMap().UpdateLayers(overlay.mLayerID);
                }
                itemizedOverlay.a(false);
            }
        }
        MapController mapController = this.f18741b;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f18741b.getBaseMap().UpdateLayers(overlay.mLayerID);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeBmLayer(BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f18741b;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.removeBmLayer(bmLayer.a());
                synchronized (this) {
                    this.f18748l.remove(bmLayer);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean removeOverlay(Overlay overlay) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || (mapController = this.f18741b) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        baseMap.ClearLayer(overlay.mLayerID);
        baseMap.ShowLayers(overlay.mLayerID, false);
        baseMap.UpdateLayers(overlay.mLayerID);
        baseMap.RemoveLayer(overlay.mLayerID);
        if (overlay instanceof ItemizedOverlay) {
            this.f18746h.remove(overlay);
        } else if (overlay instanceof InnerOverlay) {
            this.f18746h.remove(overlay);
            this.c.a(overlay);
        }
        overlay.mLayerID = 0L;
        return true;
    }

    public void setBaseMap(com.baidu.mapsdkplatform.comapi.map.d dVar) {
        this.f18740a = dVar;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapCenter(GeoPoint geoPoint) {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            this.f18741b.setMapStatus(mapStatus);
        }
    }

    public void setMapRenderStableListener(ab abVar) {
        this.f18747i = abVar;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapStatus(MapStatus mapStatus) {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            mapController.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setOverlooking(int i3) {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.overlooking = i3;
            this.f18741b.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setRotation(int i3) {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.rotation = i3;
            this.f18741b.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setTraffic(boolean z10) {
        AppBaseMap baseMap;
        MapController mapController = this.f18741b;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return;
        }
        baseMap.ShowTrafficMap(z10);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setWinRound(MapStatus.WinRound winRound) {
        MapController mapController = this.f18741b;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.winRound = winRound;
            this.f18741b.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(float f10) {
        if (this.f18741b == null) {
            return;
        }
        int i3 = getController().getFocusedBaseIndoorMapInfo() != null ? 22 : 21;
        if (f10 < 4.0f) {
            f10 = 4.0f;
        } else if (f10 > i3) {
            f10 = 21.0f;
        }
        MapStatus mapStatus = getMapStatus();
        if (mapStatus != null) {
            mapStatus.level = f10;
            animateTo(mapStatus, 300);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean switchOverlay(Overlay overlay, Overlay overlay2) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || overlay2 == null || (mapController = this.f18741b) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        return baseMap.SwitchLayer(overlay.mLayerID, overlay2.mLayerID);
    }

    public void unListenMapRenderMessage() {
        this.f18749m = null;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18751b;

        private a() {
            this.f18751b = 12440;
        }

        public void a(String str, int i3) {
            throw new RuntimeException(b(str, i3));
        }

        public String b(String str, int i3) {
            StringBuilder sbR = D0.c.r(str, " failed: ");
            sbR.append(a(i3));
            return sbR.toString();
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.f18751b, 2, 12344});
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                a("eglDestroyContex", egl10.eglGetError());
            }
            MapTextureView.this.onRecycle();
        }

        private String a(int i3) {
            switch (i3) {
                case 12288:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case 12290:
                    return "EGL_BAD_ACCESS";
                case 12291:
                    return "EGL_BAD_ALLOC";
                case 12292:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case ErrorCode.SUB_ERR_SEND_TIMEOUT /* 12295 */:
                    return "EGL_BAD_CURRENT_SURFACE";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_STATUS /* 12296 */:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT /* 12298 */:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT /* 12299 */:
                    return "EGL_BAD_NATIVE_WINDOW";
                case 12300:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return b(i3);
            }
        }

        private String b(int i3) {
            return "0x" + Integer.toHexString(i3);
        }
    }

    public void doCaptureMapView(com.baidu.platform.comapi.map.c cVar, Rect rect, Bitmap.Config config) {
        if (rect != null) {
            int i3 = rect.left;
            int i10 = this.f18745g;
            int i11 = rect.bottom;
            int i12 = i10 < i11 ? 0 : i10 - i11;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i3 < 0 || i12 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.f18744f) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.f18744f);
            }
            int i13 = iWidth;
            if (iHeight > this.f18745g) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.f18745g);
            }
            int i14 = iHeight;
            if (i3 > SysOSUtil.getScreenSizeX() || i12 > SysOSUtil.getScreenSizeY()) {
                return;
            }
            this.f18743e.a(cVar, i3, i12, i13, i14, config);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound, int i3, int i10) {
        if (this.f18741b == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ViewProps.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt(ViewProps.BOTTOM, mapBound.leftBottomPt.getIntY());
        bundle.putInt(ViewProps.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt(ViewProps.TOP, mapBound.rightTopPt.getIntY());
        return this.f18741b.getZoomToBound(bundle, i3, i10);
    }

    private synchronized boolean a(long j, BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f18741b;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                synchronized (this) {
                    if (this.f18748l.contains(bmLayer)) {
                        return false;
                    }
                    this.f18748l.add(bmLayer);
                    return baseMap.addBmLayerBelow(j, bmLayer.a(), 1, 0);
                }
            }
        }
        return false;
    }

    public synchronized Overlay getOverlay(Class<?> cls) {
        for (Overlay overlay : this.f18746h) {
            if (overlay.getClass() == cls) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(int i3) {
        setZoomLevel(i3);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound) {
        return getZoomToBoundF(mapBound, this.f18744f, this.f18745g);
    }

    public MapTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18741b = null;
        this.c = null;
        this.f18742d = null;
        this.f18743e = null;
        this.f18748l = new ArrayList();
        this.f18746h = new ArrayList();
        a(context);
    }

    public MapTextureView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f18741b = null;
        this.c = null;
        this.f18742d = null;
        this.f18743e = null;
        this.f18748l = new ArrayList();
        this.f18746h = new ArrayList();
        a(context);
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onRequestRender() {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void saveScreenToLocal(String str) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setBaseIndoorMap(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setGeoRound(MapStatus.GeoBound geoBound) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapTo2D(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setSatellite(boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setStreetRoad(boolean z10) {
    }
}
