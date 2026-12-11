package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.MapBound;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.facebook.react.uimanager.ViewProps;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_rcsp.constant.Command;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MapSurfaceView extends ai implements View.OnKeyListener, MapRenderModeChangeListener, MapViewInterface, aj {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final ExecutorService f18712A = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f18713s;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f18714B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f18715C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f18716D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected MapController f18717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ae f18718b;
    protected l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected o f18719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected volatile boolean f18720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f18721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected al f18722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected GestureDetector f18723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ab f18724i;
    protected com.baidu.mapsdkplatform.comapi.map.d j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile boolean f18725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f18726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f18727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f18728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LocationOverlay f18731r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f18732t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<BmLayer> f18733u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<Overlay> f18734v;
    private int w;
    private int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private HashSet<aa> f18735y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18736z;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            GeoPoint geoPointFromPixels;
            super.onLongPress(motionEvent);
            MapController mapController = MapSurfaceView.this.f18717a;
            if (mapController == null || mapController.getBaseMap() == null) {
                return;
            }
            MapController mapController2 = MapSurfaceView.this.f18717a;
            if (mapController2.mIsMapLoadFinish) {
                String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), MapSurfaceView.this.f18717a.nearlyRadius);
                if (strGetNearlyObjID == null || strGetNearlyObjID.equals("")) {
                    MapSurfaceView mapSurfaceView = MapSurfaceView.this;
                    if (mapSurfaceView.f18717a.mListeners != null) {
                        geoPointFromPixels = mapSurfaceView.getProjection() != null ? MapSurfaceView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                        if (geoPointFromPixels == null) {
                            return;
                        }
                        for (ak akVar : MapSurfaceView.this.f18717a.mListeners) {
                            if (akVar != null) {
                                akVar.c(geoPointFromPixels);
                            }
                        }
                        return;
                    }
                    return;
                }
                MapSurfaceView mapSurfaceView2 = MapSurfaceView.this;
                if (mapSurfaceView2.f18717a.mListeners != null) {
                    geoPointFromPixels = mapSurfaceView2.getProjection() != null ? MapSurfaceView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                    for (ak akVar2 : MapSurfaceView.this.f18717a.mListeners) {
                        if (akVar2 != null) {
                            if (akVar2.b(strGetNearlyObjID)) {
                                MapSurfaceView.this.f18717a.mHasMapObjDraging = true;
                            } else if (geoPointFromPixels != null) {
                                akVar2.c(geoPointFromPixels);
                            }
                        }
                    }
                }
            }
        }

        public /* synthetic */ b(MapSurfaceView mapSurfaceView, s sVar) {
            this();
        }
    }

    public MapSurfaceView(Context context) {
        super(context);
        this.f18725l = false;
        this.f18726m = false;
        this.f18727n = false;
        this.f18728o = true;
        this.f18729p = true;
        this.f18730q = true;
        this.f18717a = null;
        this.f18718b = null;
        this.c = null;
        this.f18720e = false;
        this.f18732t = true;
        this.f18733u = new ArrayList();
        this.f18734v = new ArrayList();
        this.w = 0;
        this.x = 0;
        this.f18735y = new HashSet<>();
        this.f18721f = true;
        this.f18736z = true;
        this.f18714B = 0;
        this.f18715C = 0;
        this.f18716D = 0;
        f18713s++;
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
    public synchronized boolean addOverlay(Overlay overlay) {
        if (overlay != null) {
            MapController mapController = this.f18717a;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                if (overlay instanceof an) {
                    return ((InnerOverlay) overlay).addedToMapView();
                }
                if (overlay instanceof InnerOverlay) {
                    if (((InnerOverlay) overlay).mBaseMap == null) {
                        ((InnerOverlay) overlay).mBaseMap = getController().getBaseMap();
                    }
                    if (!((InnerOverlay) overlay).addedToMapView()) {
                        return false;
                    }
                    synchronized (this) {
                        this.f18734v.add(overlay);
                        this.f18718b.a((InnerOverlay) overlay);
                    }
                    return true;
                }
                if (!(overlay instanceof ItemizedOverlay)) {
                    return false;
                }
                long jAddLayer = baseMap.AddLayer(((ItemizedOverlay) overlay).getUpdateType(), 0, MapController.ITEM_LAYER_TAG);
                overlay.mLayerID = jAddLayer;
                if (jAddLayer == 0) {
                    return false;
                }
                synchronized (this) {
                    this.f18734v.add(overlay);
                    ((ItemizedOverlay) overlay).a();
                    baseMap.SetLayersClickable(overlay.mLayerID, true);
                    baseMap.ShowLayers(overlay.mLayerID, true);
                    baseMap.UpdateLayers(overlay.mLayerID);
                }
                return true;
                throw th;
            }
        }
        return false;
    }

    public void addSimpleOnGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.f18722g.a(simpleOnGestureListener);
    }

    public void addStateListener(aa aaVar) {
        if (aaVar != null) {
            this.f18735y.add(aaVar);
        }
    }

    public void animateTo(MapStatus mapStatus, int i3) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i3);
        }
    }

    public void beginLocationLayerAnimation() {
        LocationOverlay locationOverlay = this.f18731r;
        if (locationOverlay != null) {
            locationOverlay.beginLocationLayerAnimation();
        }
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ Bitmap captureImageFromSurface(int i3, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return super.captureImageFromSurface(i3, i10, i11, i12, obj, config);
    }

    public void clearDefaultLocationLayerData(Bundle bundle) {
        this.f18731r.clearLocationLayerData(bundle);
    }

    public void doCaptureMapView(c cVar, int i3, int i10) {
        this.f18719d.a(cVar, i3, i10);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean enable3D() {
        return true;
    }

    public void forceSetTraffic(boolean z10) {
        if (this.f18717a != null) {
            this.f18725l = z10;
        }
        f18712A.submit(new t(this));
    }

    public com.baidu.mapsdkplatform.comapi.map.d getBaseMap() {
        return this.j;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<BmLayer> getBmlayers() {
        return this.f18733u;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapController getController() {
        return this.f18717a;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getCurrentMapStatus() {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            return mapController.getCurrentMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getCurrentZoomLevel() {
        MapController mapController = this.f18717a;
        return mapController != null ? mapController.getCurrentZoomLevel() : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ int getDebugFlags() {
        return super.getDebugFlags();
    }

    public LocationOverlay getDefaultLocationLay() {
        return this.f18731r;
    }

    public int getFPS() {
        return this.k.e();
    }

    public float getFZoomToBoundF(MapBound mapBound, MapBound mapBound2) {
        if (this.f18717a == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ViewProps.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt(ViewProps.BOTTOM, mapBound.leftBottomPt.getIntY());
        bundle.putInt(ViewProps.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt(ViewProps.TOP, mapBound.rightTopPt.getIntY());
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ViewProps.LEFT, mapBound2.leftBottomPt.getIntX());
        bundle2.putInt(ViewProps.BOTTOM, mapBound2.leftBottomPt.getIntY());
        bundle2.putInt(ViewProps.RIGHT, mapBound2.rightTopPt.getIntX());
        bundle2.putInt(ViewProps.TOP, mapBound2.rightTopPt.getIntY());
        return this.f18717a.GetFZoomToBoundF(bundle, bundle2);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.GeoBound getGeoRound() {
        MapController mapController = this.f18717a;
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
        MapController mapController = this.f18717a;
        if (mapController == null) {
            return null;
        }
        MapStatus mapStatus = mapController.getMapStatus();
        return new GeoPoint(mapStatus.centerPtY, mapStatus.centerPtX);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getMapRotation() {
        MapController mapController = this.f18717a;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().rotation;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getMapStatus() {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            return mapController.getMapStatus();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            return mapController.getMapViewListener();
        }
        return null;
    }

    public OnLongPressListener getOnLongPressListener() {
        return this.f18722g.a();
    }

    public synchronized Overlay getOverlay(int i3) {
        if (i3 == 21) {
            return null;
        }
        for (Overlay overlay : this.f18734v) {
            if (overlay.mType == i3) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<Overlay> getOverlays() {
        return this.f18734v;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getOverlooking() {
        MapController mapController = this.f18717a;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().overlooking;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public Projection getProjection() {
        return this.c;
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ ag getRenderControl() {
        return super.getRenderControl();
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ int getRenderMode() {
        return super.getRenderMode();
    }

    public ExecutorService getSingleThreadPool() {
        return f18712A;
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ ah.a getViewType() {
        return super.getViewType();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.WinRound getWinRound() {
        MapController mapController = this.f18717a;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().winRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomLevel() {
        MapController mapController = this.f18717a;
        return mapController != null ? mapController.getZoomLevel() : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound) {
        SysOSUtil sysOSUtil = SysOSUtil.getInstance();
        return getZoomToBound(mapBound, sysOSUtil.getScreenWidth(), sysOSUtil.getScreenHeight());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound, int i3, int i10) {
        if (this.f18717a == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ViewProps.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt(ViewProps.BOTTOM, mapBound.leftBottomPt.getIntY());
        bundle.putInt(ViewProps.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt(ViewProps.TOP, mapBound.rightTopPt.getIntY());
        return this.f18717a.getZoomToBoundF(bundle);
    }

    public boolean inRangeOfView(float f10, float f11) {
        float f12 = 0;
        return f10 >= f12 && f10 <= ((float) this.w) && f11 >= f12 && f11 <= ((float) this.x);
    }

    public synchronized boolean insertOverlay(Overlay overlay, int i3) {
        MapController mapController;
        try {
            if ((overlay instanceof InnerOverlay) && (mapController = this.f18717a) != null) {
                if (((InnerOverlay) overlay).mBaseMap == null) {
                    ((InnerOverlay) overlay).mBaseMap = mapController.getBaseMap();
                }
                this.f18734v.add(overlay);
                this.f18718b.a((InnerOverlay) overlay);
            }
        } catch (Throwable th) {
            throw th;
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isBaseIndoorMap() {
        return this.f18728o;
    }

    public boolean isPredictTraffic() {
        return this.f18714B > 0 || this.f18715C > 0 || this.f18716D > 0;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isSatellite() {
        return this.f18726m;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isStreetRoad() {
        return this.f18727n;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isTraffic() {
        return this.f18725l;
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
    }

    public void onBackground() {
        if (this.f18730q) {
            return;
        }
        MapController mapController = this.f18717a;
        if (mapController != null && mapController.getBaseMap() != null) {
            this.f18717a.getBaseMap().OnBackground();
        }
        this.f18730q = true;
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.onDetachedFromWindow();
    }

    public void onForeground() {
        if (this.f18730q) {
            MapController mapController = this.f18717a;
            if (mapController != null && mapController.getBaseMap() != null) {
                this.f18717a.getBaseMap().OnForeground();
            }
            this.f18730q = false;
            if (this.k.b() == ah.a.VULKAN) {
                o oVar = this.f18719d;
                if (oVar != null) {
                    oVar.a();
                }
                super.onResume();
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (this != view || keyEvent.getAction() != 0) {
            return false;
        }
        switch (i3) {
            case 19:
                this.f18717a.scrollBy(0, -50);
                return true;
            case 20:
                this.f18717a.scrollBy(0, 50);
                return true;
            case 21:
                this.f18717a.scrollBy(-50, 0);
                return true;
            case 22:
                this.f18717a.scrollBy(50, 0);
                return true;
            default:
                return false;
        }
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onMapRenderModeChange(int i3) {
        ab abVar;
        if (i3 == 1) {
            requestRender();
            return;
        }
        if (i3 == 0) {
            if (getRenderMode() != 0) {
                setRenderMode(0);
            }
        } else {
            if (i3 != 2 || (abVar = this.f18724i) == null) {
                return;
            }
            abVar.a();
        }
    }

    @Override // com.baidu.platform.comapi.map.ai
    public void onPause() {
        if (this.f18729p) {
            return;
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap onPause");
        }
        o oVar = this.f18719d;
        if (oVar != null) {
            oVar.b();
        }
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.onPause();
        }
        Iterator<aa> it = this.f18735y.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        super.onPause();
        this.f18729p = true;
    }

    public void onRecycle() {
        MapController mapController = this.f18717a;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f18717a.getBaseMap().ResetImageRes();
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onRequestRender() {
        requestRender();
    }

    @Override // com.baidu.platform.comapi.map.ai
    public void onResume() {
        if (this.f18729p) {
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap onResume isInited = " + this.f18720e);
            }
            if (this.f18720e) {
                o oVar = this.f18719d;
                if (oVar != null) {
                    oVar.a();
                }
                MapController mapController = this.f18717a;
                if (mapController != null) {
                    mapController.onResume();
                }
                Iterator<aa> it = this.f18735y.iterator();
                while (it.hasNext()) {
                    it.next().b(this);
                }
                setRenderMode(1);
                super.onResume();
                this.f18729p = false;
            }
        }
    }

    @Override // android.view.View, com.baidu.platform.comapi.map.MapViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MapStatus mapStatus = getMapStatus();
        int pointerCount = motionEvent.getPointerCount();
        for (int i3 = 0; i3 < pointerCount; i3++) {
            int x = (int) motionEvent.getX(i3);
            int y6 = (int) motionEvent.getY(i3);
            if (mapStatus != null) {
                MapStatus.WinRound winRound = mapStatus.winRound;
                if (x >= winRound.left && x <= winRound.right && y6 >= winRound.top && y6 <= winRound.bottom) {
                }
            }
            return false;
        }
        try {
            GestureDetector gestureDetector = this.f18723h;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            MapController mapController = this.f18717a;
            if (mapController == null || !mapController.handleTouchEvent(motionEvent)) {
                return super.onTouchEvent(motionEvent);
            }
            return true;
        } catch (Exception unused) {
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ void queueEvent(Runnable runnable) {
        super.queueEvent(runnable);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void refresh(Overlay overlay) {
        if (overlay == null || this.f18717a == null) {
            return;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            if (itemizedOverlay.b()) {
                if (itemizedOverlay.getAllItem().size() <= 0) {
                    this.f18717a.getBaseMap().ClearLayer(overlay.mLayerID);
                    this.f18717a.getBaseMap().ShowLayers(overlay.mLayerID, false);
                    this.f18717a.getBaseMap().UpdateLayers(overlay.mLayerID);
                } else {
                    this.f18717a.getBaseMap().ShowLayers(overlay.mLayerID, true);
                    this.f18717a.getBaseMap().UpdateLayers(overlay.mLayerID);
                }
                itemizedOverlay.a(false);
            }
        }
        MapController mapController = this.f18717a;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f18717a.getBaseMap().UpdateLayers(overlay.mLayerID);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeBmLayer(BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f18717a;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.removeBmLayer(bmLayer.a());
                synchronized (this) {
                    this.f18733u.remove(bmLayer);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeOverlay(Overlay overlay) {
        if (overlay != null) {
            MapController mapController = this.f18717a;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.ClearLayer(overlay.mLayerID);
                baseMap.ShowLayers(overlay.mLayerID, false);
                baseMap.UpdateLayers(overlay.mLayerID);
                baseMap.RemoveLayer(overlay.mLayerID);
                synchronized (this) {
                    try {
                        if (overlay instanceof ItemizedOverlay) {
                            this.f18734v.remove(overlay);
                        } else if (overlay instanceof InnerOverlay) {
                            this.f18734v.remove(overlay);
                            this.f18718b.a(overlay);
                        }
                        overlay.mLayerID = 0L;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void removeSimpleOnGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.f18722g.b(simpleOnGestureListener);
    }

    public void removeStateListener(aa aaVar) {
        if (aaVar != null) {
            this.f18735y.remove(aaVar);
        }
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ void requestRender() {
        super.requestRender();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void saveScreenToLocal(String str) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.saveScreenToLocal(str);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setBaseIndoorMap(boolean z10) {
        if (this.f18717a != null) {
            this.f18728o = z10;
        }
        f18712A.submit(new w(this, z10));
    }

    public void setBaseMap(com.baidu.mapsdkplatform.comapi.map.d dVar) {
        this.j = dVar;
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ void setDebugFlags(int i3) {
        super.setDebugFlags(i3);
    }

    public void setDefaultLocationLayerData(List<OverlayLocationData> list) {
        this.f18731r.setLocationLayerData(list);
    }

    public void setFPS(int i3) {
        this.k.a(i3);
    }

    public void setFirstFrameListener(e eVar) {
        o oVar = this.f18719d;
        if (oVar != null) {
            oVar.a(eVar);
        }
    }

    public boolean setItsPreTime(int i3, int i10, int i11) {
        AppBaseMap baseMap;
        if (this.f18714B == i3 && this.f18715C == i10 && this.f18716D == i11) {
            return true;
        }
        MapController mapController = this.f18717a;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        this.f18714B = i3;
        this.f18715C = i10;
        this.f18716D = i11;
        return baseMap.SetItsPreTime(i3, i10, i11);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapCenter(GeoPoint geoPoint) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            this.f18717a.setMapStatus(mapStatus);
        }
    }

    public void setMapController(MapController mapController) {
        if (this.f18717a != null) {
            return;
        }
        this.f18717a = mapController;
        this.f18719d.a(mapController.getBaseMap());
        this.f18719d.a(true);
        ae aeVar = new ae(this.f18717a.getBaseMap());
        this.f18718b = aeVar;
        this.f18717a.setOverlayMapCallBack(aeVar);
        this.f18717a.setMapViewInterface(this);
        b();
        this.f18717a.setMapRenderModeChangeListener(this);
        this.f18720e = true;
        this.c = new l(this.f18717a);
        this.f18722g.a(this.f18717a);
    }

    public void setMapRenderStableListener(ab abVar) {
        this.f18724i = abVar;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapStatus(MapStatus mapStatus) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.setMapStatus(mapStatus);
        }
    }

    public void setOnLongPressListener(OnLongPressListener onLongPressListener) {
        this.f18722g.a(onLongPressListener);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setOverlooking(int i3) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.overlooking = i3;
            this.f18717a.setMapStatus(mapStatus);
        }
    }

    public void setPixelFormatTransparent(boolean z10) {
        if (z10) {
            getHolder().setFormat(-3);
        } else {
            getHolder().setFormat(-1);
        }
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ void setRenderMode(int i3) {
        super.setRenderMode(i3);
    }

    @Override // com.baidu.platform.comapi.map.ai
    public /* bridge */ /* synthetic */ void setRenderer(ap apVar) {
        super.setRenderer(apVar);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setRotation(int i3) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.rotation = i3;
            this.f18717a.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setSatellite(boolean z10) {
        if (this.f18717a != null) {
            this.f18726m = z10;
        }
        f18712A.submit(new s(this));
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setStreetRoad(boolean z10) {
        if (this.f18717a != null) {
            this.f18727n = z10;
        }
        f18712A.submit(new v(this));
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setTraffic(boolean z10) {
        if (this.f18725l == z10) {
            return;
        }
        if (this.f18717a != null) {
            this.f18725l = z10;
        }
        f18712A.submit(new u(this));
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setWinRound(MapStatus.WinRound winRound) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.winRound = winRound;
            this.f18717a.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(float f10) {
        if (this.f18717a == null) {
            return;
        }
        int i3 = getController().getFocusedBaseIndoorMapInfo() != null ? 22 : 21;
        if (f10 < 4.0f) {
            f10 = 4.0f;
        } else {
            float f11 = i3;
            if (f10 > f11) {
                f10 = f11;
            }
        }
        MapStatus mapStatus = getMapStatus();
        if (mapStatus != null) {
            mapStatus.level = f10;
            animateTo(mapStatus, 300);
        }
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        o oVar = this.f18719d;
        if (oVar != null) {
            oVar.f18991a = i10;
            oVar.f18992b = i11;
            oVar.c = 0;
        }
        this.w = i10;
        this.x = i11;
        super.surfaceChanged(surfaceHolder, i3, i10, i11);
        if (this.f18717a != null) {
            MapStatus mapStatus = getMapStatus();
            if (mapStatus != null) {
                MapStatus.WinRound winRound = mapStatus.winRound;
                winRound.left = 0;
                winRound.top = 0;
                winRound.bottom = i11;
                winRound.right = i10;
                if (this.f18732t) {
                    this.f18732t = false;
                    this.f18717a.setMapStatusWithAnimation(mapStatus, 4, 0);
                } else {
                    this.f18717a.setMapStatus(mapStatus, false);
                }
                if (this.f18717a.getMapViewSurfaceListener() != null) {
                    this.f18717a.getMapViewSurfaceListener().onSurfaceChanged(i10, i11);
                }
            }
            MapStatus mapStatus2 = getMapStatus();
            MapStatus.WinRound winRound2 = mapStatus2.winRound;
            int iAbs = Math.abs(winRound2.right - winRound2.left);
            MapStatus.WinRound winRound3 = mapStatus2.winRound;
            int iAbs2 = Math.abs(winRound3.bottom - winRound3.top);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b bVarA = com.baidu.mapsdkplatform.comapi.commonutils.b.a();
                StringBuilder sbL = androidx.media3.common.d.l(iAbs, iAbs2, "MapSurfaceView winRoundWidth = ", ";winRoundHeight = ", ";mWidth = ");
                sbL.append(this.w);
                sbL.append(";mHeight = ");
                sbL.append(this.x);
                bVarA.a(sbL.toString());
            }
            if (iAbs > 0 && iAbs2 > 0) {
                this.w = iAbs;
                this.x = iAbs2;
            }
            this.f18717a.setScreenSize(this.w, this.x);
            if (this.f18717a.isNaviMode() && this.f18717a.getNaviMapViewListener() != null) {
                this.f18717a.getNaviMapViewListener().resizeScreen(i10, i11);
            }
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.a(this.w, this.x);
        }
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.surfaceCreated(surfaceHolder);
        if (surfaceHolder == null || surfaceHolder.getSurface().isValid()) {
            return;
        }
        surfaceDestroyed(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.surfaceDestroyed(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceHolder.Callback2
    @Deprecated
    public /* bridge */ /* synthetic */ void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        super.surfaceRedrawNeeded(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.ai, android.view.SurfaceHolder.Callback2
    @TargetApi(26)
    public /* bridge */ /* synthetic */ void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        super.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean switchOverlay(Overlay overlay, Overlay overlay2) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || overlay2 == null || (mapController = this.f18717a) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        return baseMap.SwitchLayer(overlay.mLayerID, overlay2.mLayerID);
    }

    public void unInit() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            List<ak> list = dVar.f18198h;
            if (list != null) {
                for (ak akVar : list) {
                    if (akVar != null) {
                        akVar.d();
                    }
                }
            }
            this.j.L();
            this.j = null;
        }
        this.f18717a.unInit();
        this.f18717a = null;
        this.f18718b.a();
        this.f18718b = null;
        this.c = null;
        this.f18719d = null;
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap surfaceView unInit");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements f.InterfaceC0108f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18738b;

        private a() {
            this.f18738b = 12440;
        }

        @Override // com.baidu.platform.comapi.map.f.InterfaceC0108f
        public EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.f18738b, 2, 12344});
        }

        public String b(String str, int i3) {
            StringBuilder sbR = D0.c.r(str, " failed: ");
            sbR.append(a(i3));
            return sbR.toString();
        }

        public /* synthetic */ a(MapSurfaceView mapSurfaceView, s sVar) {
            this();
        }

        @Override // com.baidu.platform.comapi.map.f.InterfaceC0108f
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                Log.e("MapContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                a("eglDestroyContex", egl10.eglGetError());
            }
            MapSurfaceView.this.onRecycle();
        }

        public void a(String str, int i3) {
            throw new RuntimeException(b(str, i3));
        }

        private String b(int i3) {
            return "0x" + Integer.toHexString(i3);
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
    }

    @Override // com.baidu.platform.comapi.map.ai
    public ag a(ah.a aVar, boolean z10, Context context) {
        ag agVarA = super.a(aVar, z10, context);
        if (agVarA instanceof f) {
            f fVar = (f) agVarA;
            if (this.f18736z) {
                fVar.a(new a(this, null));
            }
        }
        return agVarA;
    }

    public void b() {
        MapController mapController = this.f18717a;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        a();
    }

    public void doCaptureMapView(c cVar, int i3, int i10, Bitmap.Config config) {
        this.f18719d.a(cVar, i3, i10, config);
    }

    public void animateTo(MapStatus mapStatus, int i3, int i10) {
        MapController mapController = this.f18717a;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i3, i10);
        }
    }

    public void doCaptureMapView(c cVar, Rect rect, Bitmap.Config config) {
        if (rect != null) {
            int i3 = rect.left;
            int i10 = this.x;
            int i11 = rect.bottom;
            int i12 = i10 < i11 ? 0 : i10 - i11;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i3 < 0 || i12 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.w) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.w);
            }
            int i13 = iWidth;
            if (iHeight > this.x) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.x);
            }
            int i14 = iHeight;
            if (i3 > com.baidu.mapapi.common.SysOSUtil.getScreenSizeX() || i12 > com.baidu.mapapi.common.SysOSUtil.getScreenSizeY()) {
                return;
            }
            this.f18719d.a(cVar, i3, i12, i13, i14, config);
            requestRender();
        }
    }

    public void saveScreenToLocal(String str, Rect rect) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null || dVar.a() == null) {
            return;
        }
        String string = null;
        if (rect != null) {
            int i3 = rect.left;
            int i10 = this.x;
            int i11 = rect.bottom;
            int i12 = i10 < i11 ? 0 : i10 - i11;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i3 < 0 || i12 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.w) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.w);
            }
            if (iHeight > this.x) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.x);
            }
            if (i3 <= com.baidu.mapapi.common.SysOSUtil.getScreenSizeX() && i12 <= com.baidu.mapapi.common.SysOSUtil.getScreenSizeY()) {
                if (iWidth != 0 && iHeight != 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("x", i3);
                        jSONObject.put("y", i12);
                        jSONObject.put("width", iWidth);
                        jSONObject.put("height", iHeight);
                        string = jSONObject.toString();
                    } catch (Exception unused) {
                    }
                }
                this.j.a().SaveScreenToLocal(str, string);
                return;
            }
            this.j.a().SaveScreenToLocal(str, null);
            return;
        }
        this.j.a().SaveScreenToLocal(str, null);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound, int i3, int i10) {
        if (this.f18717a == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ViewProps.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt(ViewProps.BOTTOM, mapBound.leftBottomPt.getIntY());
        bundle.putInt(ViewProps.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt(ViewProps.TOP, mapBound.rightTopPt.getIntY());
        return this.f18717a.getZoomToBound(bundle, i3, i10);
    }

    public synchronized Overlay getOverlay(Class<?> cls) {
        for (Overlay overlay : this.f18734v) {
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

    @Override // com.baidu.platform.comapi.map.ai
    public void a(Context context, ah.a aVar, boolean z10) {
        super.a(context, aVar, z10);
        setBackgroundColor(Color.rgb(244, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 240));
        setPixelFormatTransparent(false);
        this.f18722g = new al();
        this.f18723h = new GestureDetector(context, this.f18722g);
        o oVar = new o((WeakReference<MapSurfaceView>) new WeakReference(this), this);
        this.f18719d = oVar;
        setRenderer(oVar);
        setRenderMode(1);
        this.f18722g.a(new b(this, null));
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap surfaceView initView");
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound) {
        SysOSUtil sysOSUtil = SysOSUtil.getInstance();
        return getZoomToBoundF(mapBound, sysOSUtil.getScreenWidth(), sysOSUtil.getScreenHeight());
    }

    public void a() {
        MapController mapController = this.f18717a;
        if (mapController == null || mapController.getBaseMap() == null || this.f18718b == null) {
            return;
        }
        this.f18734v.clear();
        this.f18718b.a();
    }

    public MapSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18725l = false;
        this.f18726m = false;
        this.f18727n = false;
        this.f18728o = true;
        this.f18729p = true;
        this.f18730q = true;
        this.f18717a = null;
        this.f18718b = null;
        this.c = null;
        this.f18720e = false;
        this.f18732t = true;
        this.f18733u = new ArrayList();
        this.f18734v = new ArrayList();
        this.w = 0;
        this.x = 0;
        this.f18735y = new HashSet<>();
        this.f18721f = true;
        this.f18736z = true;
        this.f18714B = 0;
        this.f18715C = 0;
        this.f18716D = 0;
        f18713s++;
    }

    private synchronized boolean a(long j, BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f18717a;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                synchronized (this) {
                    if (this.f18733u.contains(bmLayer)) {
                        return false;
                    }
                    this.f18733u.add(bmLayer);
                    return baseMap.addBmLayerBelow(j, bmLayer.a(), 1, 0);
                }
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setGeoRound(MapStatus.GeoBound geoBound) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapTo2D(boolean z10) {
    }

    public MapSurfaceView(Context context, ah.a aVar) {
        super(context, aVar);
        this.f18725l = false;
        this.f18726m = false;
        this.f18727n = false;
        this.f18728o = true;
        this.f18729p = true;
        this.f18730q = true;
        this.f18717a = null;
        this.f18718b = null;
        this.c = null;
        this.f18720e = false;
        this.f18732t = true;
        this.f18733u = new ArrayList();
        this.f18734v = new ArrayList();
        this.w = 0;
        this.x = 0;
        this.f18735y = new HashSet<>();
        this.f18721f = true;
        this.f18736z = true;
        this.f18714B = 0;
        this.f18715C = 0;
        this.f18716D = 0;
        f18713s++;
    }

    public MapSurfaceView(Context context, ah.a aVar, boolean z10) {
        super(context, aVar, z10);
        this.f18725l = false;
        this.f18726m = false;
        this.f18727n = false;
        this.f18728o = true;
        this.f18729p = true;
        this.f18730q = true;
        this.f18717a = null;
        this.f18718b = null;
        this.c = null;
        this.f18720e = false;
        this.f18732t = true;
        this.f18733u = new ArrayList();
        this.f18734v = new ArrayList();
        this.w = 0;
        this.x = 0;
        this.f18735y = new HashSet<>();
        this.f18721f = true;
        this.f18736z = true;
        this.f18714B = 0;
        this.f18715C = 0;
        this.f18716D = 0;
        f18713s++;
    }

    public MapSurfaceView(Context context, boolean z10) {
        super(context, z10);
        this.f18725l = false;
        this.f18726m = false;
        this.f18727n = false;
        this.f18728o = true;
        this.f18729p = true;
        this.f18730q = true;
        this.f18717a = null;
        this.f18718b = null;
        this.c = null;
        this.f18720e = false;
        this.f18732t = true;
        this.f18733u = new ArrayList();
        this.f18734v = new ArrayList();
        this.w = 0;
        this.x = 0;
        this.f18735y = new HashSet<>();
        this.f18721f = true;
        this.f18736z = true;
        this.f18714B = 0;
        this.f18715C = 0;
        this.f18716D = 0;
        f18713s++;
    }
}
