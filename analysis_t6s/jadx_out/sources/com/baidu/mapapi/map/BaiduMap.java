package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.opengles.GL10;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BaiduMap {
    public static final int MAP_TYPE_NONE = 3;
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;
    public static final float REAL_MAX_ZOOM_LEVEL = 21.0f;
    public static final float REAL_MIN_ZOOM_LEVEL = 4.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17328e = "BaiduMap";
    public static int mapStatusReason = 256;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private OnMarkerDragListener f17330B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private OnMyLocationClickListener f17331C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private SnapshotReadyCallback f17332D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private OnMapDrawFrameCallback f17333E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private OnBaseIndoorMapListener f17334F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private OnMapRenderValidDataListener f17335G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private OnHeatMapDrawFrameCallBack f17336H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private OnSynchronizationListener f17337I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private TileOverlay f17338J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private HeatMap f17339K;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Map<String, InfoWindow> f17342N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Map<InfoWindow, Marker> f17343O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Marker f17344P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private MyLocationData f17345Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private MyLocationConfiguration f17346R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private OnLocationModeChangeListener f17347S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f17348T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f17349U;
    private boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f17350W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Point f17351X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.a.c f17353Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MapView f17354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextureMapView f17355b;
    WearMapView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.baidu.mapsdkplatform.comapi.map.w f17356d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Projection f17357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private UiSettings f17358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MapSurfaceView f17359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MapTextureView f17360i;
    private com.baidu.mapsdkplatform.comapi.map.d j;
    private List<Overlay> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Marker> f17361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<Marker> f17362m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<InfoWindow> f17363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Overlay.a f17364o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InfoWindow.a f17365p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private OnMapStatusChangeListener f17366q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OnMapTouchListener f17367r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private onMapGestureListener f17368s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private OnMapClickListener f17369t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private OnMapLoadedCallback f17370u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private OnMapRenderCallback f17371v;
    private OnMapDoubleClickListener w;
    private OnMapLongClickListener x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CopyOnWriteArrayList<OnMarkerClickListener> f17372y = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CopyOnWriteArrayList<OnPolylineClickListener> f17373z = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private CopyOnWriteArrayList<OnMultiPointClickListener> f17329A = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Lock f17340L = new ReentrantLock();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Lock f17341M = new ReentrantLock();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private volatile boolean f17352Y = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnBaseIndoorMapListener {
        void onBaseIndoorMapMode(boolean z10, MapBaseIndoorMapInfo mapBaseIndoorMapInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnHeatMapDrawFrameCallBack {
        void frameIndex(int i3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnLocationModeChangeListener {
        void onLocationModeChange(MyLocationConfiguration.LocationMode locationMode);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);

        void onMapPoiClick(MapPoi mapPoi);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapDoubleClickListener {
        void onMapDoubleClick(LatLng latLng);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapDrawFrameCallback {
        void onMapDrawFrame(MapStatus mapStatus);

        @Deprecated
        void onMapDrawFrame(GL10 gl10, MapStatus mapStatus);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapRenderCallback {
        void onMapRenderFinished();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapRenderValidDataListener {
        void onMapRenderValidData(boolean z10, int i3, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapStatusChangeListener {
        public static final int REASON_API_ANIMATION = 2;
        public static final int REASON_DEVELOPER_ANIMATION = 3;
        public static final int REASON_GESTURE = 1;

        void onMapStatusChange(MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus, int i3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMapTouchListener {
        void onTouch(MotionEvent motionEvent);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMultiPointClickListener {
        boolean onMultiPointClick(MultiPoint multiPoint, MultiPointItem multiPointItem);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnMyLocationClickListener {
        boolean onMyLocationClick();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnPolylineClickListener {
        boolean onPolylineClick(Polyline polyline);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnSynchronizationListener {
        void onMapStatusChangeReason(int i3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface onMapGestureListener {
        boolean onMapDoubleTouch(Point point, MapStatus mapStatus);

        boolean onMapFling(MotionEvent motionEvent, float f10, float f11, MapStatus mapStatus);

        boolean onMapKneading(Point point, Point point2, MapStatus mapStatus);

        boolean onMapOverLooking(Point point, Point point2, MapStatus mapStatus);

        boolean onMapScroll(Point point, Point point2, MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        boolean onMapTwoClick(Point point, Point point2, MapStatus mapStatus);
    }

    public BaiduMap(Context context, MapTextureView mapTextureView, com.baidu.mapsdkplatform.comapi.map.v vVar) {
        this.f17360i = mapTextureView;
        com.baidu.mapsdkplatform.comapi.map.d dVar = new com.baidu.mapsdkplatform.comapi.map.d(context, mapTextureView, vVar, (String) null, 0);
        this.j = dVar;
        mapTextureView.setBaseMap(dVar);
        this.f17356d = com.baidu.mapsdkplatform.comapi.map.w.TextureView;
        d();
    }

    public void addHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.j == null) {
            return;
        }
        this.f17340L.lock();
        try {
            HeatMap heatMap2 = this.f17339K;
            if (heatMap != heatMap2) {
                if (heatMap2 != null) {
                    heatMap2.b();
                    this.f17339K.c();
                    this.f17339K.f17458a = null;
                    this.j.q();
                }
                this.f17339K = heatMap;
                heatMap.f17458a = this;
                Bundle bundle = heatMap.toBundle();
                this.j.r(true);
                this.j.h(bundle);
                HashMap map = new HashMap();
                HeatMap heatMap3 = this.f17339K;
                if (heatMap3 != null) {
                    map.put("H", Integer.valueOf(heatMap3.getMaxHigh()));
                    map.put("I", Integer.valueOf(this.f17339K.isInitAnimation() ? 1 : 0));
                    map.put("F", Integer.valueOf(this.f17339K.isFrameAnimation() ? 1 : 0));
                }
                com.baidu.platform.comapi.a.h.a().a("B", "H", "0", map);
            }
        } finally {
            this.f17340L.unlock();
        }
    }

    public final Overlay addOverlay(OverlayOptions overlayOptions) {
        if (overlayOptions == null || this.f17352Y) {
            return null;
        }
        Overlay overlayA = overlayOptions.a();
        overlayA.listener = this.f17364o;
        if (overlayA instanceof Marker) {
            Marker marker = (Marker) overlayA;
            marker.f17575B = this.f17365p;
            ArrayList<BitmapDescriptor> arrayList = marker.f17596t;
            if (arrayList != null && arrayList.size() != 0) {
                this.f17361l.add(marker);
                com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
                if (dVar != null) {
                    dVar.c(true);
                }
            }
            this.f17362m.add(marker);
            InfoWindow infoWindow = marker.f17574A;
            if (infoWindow != null) {
                showInfoWindow(infoWindow, false);
            }
        }
        Bundle bundle = new Bundle();
        overlayA.a(bundle);
        if (this.j != null && !this.f17352Y) {
            this.j.c(bundle);
        }
        this.k.add(overlayA);
        return overlayA;
    }

    public final List<Overlay> addOverlays(List<OverlayOptions> list) {
        if (list == null || this.f17352Y) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i3 = size / 400;
        int i10 = 0;
        while (i10 < i3 + 1) {
            Bundle[] bundleArr = new Bundle[i3 == 0 ? size : i10 == i3 ? size - (i3 * 400) : 400];
            for (int i11 = 0; i11 < 400; i11++) {
                int i12 = (i10 * 400) + i11;
                if (i12 >= size) {
                    break;
                }
                if (this.f17352Y) {
                    return null;
                }
                OverlayOptions overlayOptions = list.get(i12);
                if (overlayOptions != null) {
                    Bundle bundle = new Bundle();
                    Overlay overlayA = overlayOptions.a();
                    overlayA.listener = this.f17364o;
                    if (overlayA instanceof Marker) {
                        Marker marker = (Marker) overlayA;
                        marker.f17575B = this.f17365p;
                        ArrayList<BitmapDescriptor> arrayList2 = marker.f17596t;
                        if (arrayList2 != null && arrayList2.size() != 0) {
                            this.f17361l.add(marker);
                            com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
                            if (dVar != null) {
                                dVar.c(true);
                            }
                        }
                        this.f17362m.add(marker);
                    }
                    this.k.add(overlayA);
                    arrayList.add(overlayA);
                    overlayA.a(bundle);
                    com.baidu.mapsdkplatform.comapi.map.d dVar2 = this.j;
                    if (dVar2 != null) {
                        dVar2.g(bundle);
                        this.j.d(bundle);
                    }
                    bundleArr[i11] = bundle;
                }
            }
            com.baidu.mapsdkplatform.comapi.map.d dVar3 = this.j;
            if (dVar3 != null) {
                dVar3.a(bundleArr);
            }
            i10++;
        }
        return arrayList;
    }

    public TileOverlay addTileLayer(TileOverlayOptions tileOverlayOptions) {
        if (tileOverlayOptions == null) {
            return null;
        }
        TileOverlay tileOverlay = this.f17338J;
        if (tileOverlay != null) {
            tileOverlay.b();
            this.f17338J.f17783a = null;
        }
        HashMap map = new HashMap();
        map.put("T", Integer.valueOf(tileOverlayOptions.datasource));
        com.baidu.platform.comapi.a.h.a().a("B", "T", "0", map);
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null || !dVar.a(tileOverlayOptions.a())) {
            return null;
        }
        TileOverlay tileOverlayA = tileOverlayOptions.a(this);
        this.f17338J = tileOverlayA;
        return tileOverlayA;
    }

    public final TraceOverlay addTraceOverlay(TraceOptions traceOptions, TraceAnimationListener traceAnimationListener) {
        if (traceOptions == null) {
            return null;
        }
        com.baidu.platform.comapi.a.h.a().a("B", "TO", "0", null);
        com.baidu.mapsdkplatform.comapi.map.a.c cVar = this.f17353Z;
        if (cVar == null || cVar.d()) {
            com.baidu.mapsdkplatform.comapi.map.w wVar = this.f17356d;
            if (wVar == com.baidu.mapsdkplatform.comapi.map.w.GLSurfaceView) {
                this.f17353Z = new com.baidu.mapsdkplatform.comapi.map.a.c(this.f17359h);
            } else {
                if (wVar != com.baidu.mapsdkplatform.comapi.map.w.TextureView) {
                    return null;
                }
                this.f17353Z = new com.baidu.mapsdkplatform.comapi.map.a.c(this.f17360i);
            }
            this.f17353Z.a();
        }
        this.f17353Z.a(traceAnimationListener);
        return this.f17353Z.a(traceOptions);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate, int i3) {
        if (mapStatusUpdate == null || i3 <= 0) {
            return;
        }
        com.baidu.mapsdkplatform.comapi.map.x xVarA = a(mapStatusUpdate);
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        mapStatusReason |= 256;
        if (this.f17350W) {
            dVar.a(xVarA, i3);
        } else {
            dVar.a(xVarA);
        }
    }

    public void changeLocationLayerOrder(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.f(z10);
    }

    public void cleanCache(int i3) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.a(i3);
    }

    public final void clear() {
        if (this.f17352Y) {
            return;
        }
        this.k.clear();
        this.f17361l.clear();
        this.f17362m.clear();
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.c(false);
            this.j.n();
        }
        hideInfoWindow();
    }

    public List<InfoWindow> getAllInfoWindows() {
        return this.f17363n;
    }

    public final Point getCompassPosition() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            return a(dVar.h());
        }
        return null;
    }

    public MapBaseIndoorMapInfo getFocusedBaseIndoorMapInfo() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return null;
        }
        return dVar.r();
    }

    public final int getFontSizeLevel() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            return dVar.G();
        }
        return 1;
    }

    public MapSurfaceView getGLMapView() {
        return this.f17359h;
    }

    public OnHeatMapDrawFrameCallBack getHeatMapDrawFrameCallBack() {
        return this.f17336H;
    }

    @Deprecated
    public final MyLocationConfiguration getLocationConfigeration() {
        return getLocationConfiguration();
    }

    public final MyLocationConfiguration getLocationConfiguration() {
        return this.f17346R;
    }

    public final MyLocationData getLocationData() {
        return this.f17345Q;
    }

    public final String getMapApprovalNumber() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        return dVar == null ? "" : dVar.O();
    }

    public final String getMapCopyrightInfo() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        return dVar == null ? "" : dVar.Q();
    }

    public MapLanguage getMapLanguage() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return MapLanguage.CHINESE;
        }
        return MapLanguage.values()[dVar.R()];
    }

    public final String getMapMappingQualificationInfo() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        return dVar == null ? "" : dVar.P();
    }

    public final MapStatus getMapStatus() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return null;
        }
        return MapStatus.a(dVar.D());
    }

    public final LatLngBounds getMapStatusLimit() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return null;
        }
        return dVar.E();
    }

    public MapTextureView getMapTextureView() {
        return this.f17360i;
    }

    public final int getMapType() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return 1;
        }
        if (dVar.l()) {
            return this.j.k() ? 2 : 1;
        }
        return 3;
    }

    public List<Marker> getMarkersInBounds(LatLngBounds latLngBounds) {
        if (getMapStatus() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f17362m.size() == 0) {
            return null;
        }
        for (Marker marker : this.f17362m) {
            if (latLngBounds.contains(marker.getPosition())) {
                arrayList.add(marker);
            }
        }
        return arrayList;
    }

    public final float getMaxZoomLevel() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        return dVar == null ? CropImageView.DEFAULT_ASPECT_RATIO : dVar.b();
    }

    public final float getMinZoomLevel() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        return dVar == null ? CropImageView.DEFAULT_ASPECT_RATIO : dVar.f18194b;
    }

    public LatLngBounds getOverlayLatLngBounds(OverlayOptions overlayOptions) {
        if (overlayOptions == null || this.j == null) {
            return null;
        }
        Overlay overlayA = overlayOptions.a();
        Bundle bundle = new Bundle();
        overlayA.a(bundle);
        return this.j.b(bundle);
    }

    public boolean getPoiTagEnable(PoiTagType poiTagType) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            return dVar.a(poiTagType);
        }
        return false;
    }

    public final Projection getProjection() {
        return this.f17357f;
    }

    public float[] getProjectionMatrix() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return null;
        }
        return dVar.M();
    }

    public final UiSettings getUiSettings() {
        return this.f17358g;
    }

    public float[] getViewMatrix() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return null;
        }
        return dVar.N();
    }

    public float getZoomToBound(int i3, int i10, int i11, int i12, int i13, int i14) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        return dVar == null ? CropImageView.DEFAULT_ASPECT_RATIO : dVar.a(i3, i10, i11, i12, i13, i14);
    }

    @Deprecated
    public MapSurfaceView getmGLMapView() {
        return this.f17359h;
    }

    public void hideInfoWindow() {
        View view;
        MapView mapView;
        Collection<InfoWindow> collectionValues = this.f17342N.values();
        if (!collectionValues.isEmpty()) {
            for (InfoWindow infoWindow : collectionValues) {
                if (infoWindow != null && (view = infoWindow.c) != null) {
                    int i3 = b.f17850b[this.f17356d.ordinal()];
                    if (i3 == 1) {
                        TextureMapView textureMapView = this.f17355b;
                        if (textureMapView != null) {
                            textureMapView.removeView(view);
                        }
                    } else if (i3 == 2 && (mapView = this.f17354a) != null) {
                        mapView.removeView(view);
                    }
                }
            }
        }
        for (Overlay overlay : this.k) {
            Set<String> setKeySet = this.f17342N.keySet();
            String str = overlay.f17646G;
            if ((overlay instanceof Marker) && !setKeySet.isEmpty() && setKeySet.contains(str)) {
                overlay.remove();
            }
        }
        this.f17342N.clear();
        this.f17343O.clear();
        this.f17363n.clear();
    }

    public void hideSDKLayer() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.c();
    }

    public final boolean isBaiduHeatMapEnabled() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.i();
    }

    public boolean isBaseIndoorMapMode() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.s();
    }

    public final boolean isBuildingsEnabled() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.m();
    }

    public final boolean isMyLocationEnabled() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.u();
    }

    public final boolean isShowMapPoi() {
        return this.f17348T;
    }

    public final boolean isSupportBaiduHeatMap() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.j();
    }

    public final boolean isTrafficEnabled() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.g();
    }

    public final void removeMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (this.f17372y.contains(onMarkerClickListener)) {
            this.f17372y.remove(onMarkerClickListener);
        }
    }

    public void removeOverLays(List<Overlay> list) {
        com.baidu.mapsdkplatform.comapi.map.d dVar;
        if (list == null || this.f17352Y) {
            return;
        }
        int size = list.size();
        int i3 = size / 400;
        int i10 = 0;
        while (i10 < i3 + 1) {
            Bundle[] bundleArr = new Bundle[i3 == 0 ? size : i10 == i3 ? size - (i3 * 400) : 400];
            for (int i11 = 0; i11 < 400; i11++) {
                int i12 = (i10 * 400) + i11;
                if (i12 >= size) {
                    break;
                }
                if (this.f17352Y) {
                    return;
                }
                Overlay overlay = list.get(i12);
                if (overlay != null) {
                    Bundle bundleA = overlay.a();
                    com.baidu.mapsdkplatform.comapi.map.d dVar2 = this.j;
                    if (dVar2 != null) {
                        dVar2.g(bundleA);
                    }
                    bundleArr[i11] = bundleA;
                    List<Marker> list2 = this.f17362m;
                    if (list2 != null && list2.contains(overlay)) {
                        this.f17362m.remove(overlay);
                    }
                    if (this.f17361l.contains(overlay)) {
                        Marker marker = (Marker) overlay;
                        if (marker.f17596t != null) {
                            this.f17361l.remove(marker);
                            if (this.f17361l.size() == 0 && (dVar = this.j) != null) {
                                dVar.c(false);
                            }
                        }
                    }
                }
            }
            com.baidu.mapsdkplatform.comapi.map.d dVar3 = this.j;
            if (dVar3 != null) {
                dVar3.b(bundleArr);
            }
            i10++;
        }
        this.k.removeAll(list);
    }

    public final void setBaiduHeatMapEnabled(boolean z10) {
        if (this.j != null) {
            com.baidu.platform.comapi.a.h.a().a("B", "H", "0", null);
            this.j.k(z10);
        }
    }

    public final void setBuildingsEnabled(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.m(z10);
        }
    }

    public void setCompassEnable(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.h(z10);
    }

    public void setCompassIcon(Bitmap bitmap) {
        if (bitmap == null) {
            throw new IllegalArgumentException("BDMapSDKException: compass's icon can not be null");
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.a(bitmap);
    }

    public void setCompassPosition(Point point) {
        if (this.j == null) {
            return;
        }
        if (this.j.a(new Point(point.x, point.y))) {
            this.f17351X = point;
        }
    }

    @Deprecated
    public boolean setCustomTrafficColor(String str, String str2, String str3, String str4) {
        if (this.j == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
                return true;
            }
            this.j.a(Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), false);
            return true;
        }
        if (str.matches("^#[0-9a-fA-F]{8}$") && str2.matches("^#[0-9a-fA-F]{8}$") && str3.matches("^#[0-9a-fA-F]{8}$") && str4.matches("^#[0-9a-fA-F]{8}$")) {
            this.j.a(Color.parseColor(str), Color.parseColor(str2), Color.parseColor(str3), Color.parseColor(str4), true);
            return true;
        }
        Log.e(f17328e, "the string of the input customTrafficColor is error");
        return false;
    }

    public void setDEMEnable(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.b(z10);
        }
    }

    public final void setFontSizeLevel(int i3) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.d(i3);
        }
    }

    public void setHeatMapFrameAnimationIndex(int i3) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.c(i3);
    }

    public final void setIndoorEnable(boolean z10) {
        if (this.j != null) {
            com.baidu.platform.comapi.a.h.a().a("B", "C", "3", null);
            this.V = z10;
            this.j.o(z10);
        }
        OnBaseIndoorMapListener onBaseIndoorMapListener = this.f17334F;
        if (onBaseIndoorMapListener == null || z10) {
            return;
        }
        onBaseIndoorMapListener.onBaseIndoorMapMode(false, null);
    }

    public void setLayerClickable(MapLayer mapLayer, boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.a(mapLayer, z10);
    }

    public void setMapBackgroundColor(int i3) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.b(i3);
    }

    public final void setMapLanguage(MapLanguage mapLanguage) {
        if (mapLanguage == MapLanguage.ENGLISH && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            Log.e("baidumapsdk", " No advanced permission to set English map");
            return;
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.e(mapLanguage.ordinal());
        }
    }

    public final void setMapStatus(MapStatusUpdate mapStatusUpdate) {
        if (mapStatusUpdate == null) {
            return;
        }
        com.baidu.mapsdkplatform.comapi.map.x xVarA = a(mapStatusUpdate);
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        mapStatusReason |= 256;
        dVar.a(xVarA);
        OnMapStatusChangeListener onMapStatusChangeListener = this.f17366q;
        if (onMapStatusChangeListener != null) {
            onMapStatusChangeListener.onMapStatusChange(getMapStatus());
        }
    }

    public final void setMapStatusLimits(LatLngBounds latLngBounds) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.a(latLngBounds);
        setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBounds));
    }

    public final void setMapType(int i3) {
        if (this.j == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("T", Integer.valueOf(i3));
        com.baidu.platform.comapi.a.h.a().a("B", "M", "4", map);
        if (i3 == 1) {
            this.j.a(false);
            this.j.B(this.f17348T);
            this.j.C(this.f17349U);
            this.j.j(true);
            this.j.o(this.V);
        } else if (i3 == 2) {
            this.j.a(true);
            this.j.B(this.f17348T);
            this.j.C(this.f17349U);
            this.j.j(true);
        } else if (i3 == 3) {
            if (this.j.B()) {
                this.j.B(false);
            }
            if (this.j.C()) {
                this.j.C(false);
            }
            this.j.j(false);
            this.j.o(false);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap setMapType type = " + i3);
        }
    }

    public final void setMaxAndMinZoomLevel(float f10, float f11) {
        com.baidu.mapsdkplatform.comapi.map.d dVar;
        if (f10 <= 21.0f && f11 >= 4.0f && f10 >= f11 && (dVar = this.j) != null) {
            dVar.a(f10, f11);
        }
    }

    @Deprecated
    public final void setMyLocationConfigeration(MyLocationConfiguration myLocationConfiguration) {
        setMyLocationConfiguration(myLocationConfiguration);
    }

    public final void setMyLocationConfiguration(MyLocationConfiguration myLocationConfiguration) {
        OnLocationModeChangeListener onLocationModeChangeListener;
        this.f17346R = myLocationConfiguration;
        a(this.f17345Q, myLocationConfiguration);
        if (myLocationConfiguration == null || !isMyLocationEnabled() || (onLocationModeChangeListener = this.f17347S) == null) {
            return;
        }
        onLocationModeChangeListener.onLocationModeChange(myLocationConfiguration.locationMode);
    }

    public final void setMyLocationData(MyLocationData myLocationData) {
        this.f17345Q = myLocationData;
        if (this.f17346R == null) {
            this.f17346R = new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, false, null);
        }
        a(myLocationData, this.f17346R);
    }

    public final void setMyLocationEnabled(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.q(z10);
        }
    }

    public final void setOnBaseIndoorMapListener(OnBaseIndoorMapListener onBaseIndoorMapListener) {
        com.baidu.platform.comapi.a.h.a().a("B", "C", "3.2", null);
        this.f17334F = onBaseIndoorMapListener;
    }

    public void setOnHeatMapDrawFrameCallBack(OnHeatMapDrawFrameCallBack onHeatMapDrawFrameCallBack) {
        this.f17336H = onHeatMapDrawFrameCallBack;
    }

    public final void setOnLocationModeChangeListener(OnLocationModeChangeListener onLocationModeChangeListener) {
        this.f17347S = onLocationModeChangeListener;
    }

    public final void setOnMapClickListener(OnMapClickListener onMapClickListener) {
        this.f17369t = onMapClickListener;
    }

    public final void setOnMapDoubleClickListener(OnMapDoubleClickListener onMapDoubleClickListener) {
        this.w = onMapDoubleClickListener;
    }

    public final void setOnMapDrawFrameCallback(OnMapDrawFrameCallback onMapDrawFrameCallback) {
        this.f17333E = onMapDrawFrameCallback;
    }

    public final void setOnMapGestureListener(onMapGestureListener onmapgesturelistener) {
        com.baidu.platform.comapi.a.h.a().a("B", "GD", "0", null);
        this.f17368s = onmapgesturelistener;
    }

    public void setOnMapLoadedCallback(OnMapLoadedCallback onMapLoadedCallback) {
        this.f17370u = onMapLoadedCallback;
    }

    public final void setOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener) {
        this.x = onMapLongClickListener;
    }

    public void setOnMapRenderCallbadk(OnMapRenderCallback onMapRenderCallback) {
        this.f17371v = onMapRenderCallback;
    }

    public final void setOnMapRenderValidDataListener(OnMapRenderValidDataListener onMapRenderValidDataListener) {
        this.f17335G = onMapRenderValidDataListener;
    }

    public final void setOnMapStatusChangeListener(OnMapStatusChangeListener onMapStatusChangeListener) {
        this.f17366q = onMapStatusChangeListener;
    }

    public final void setOnMapTouchListener(OnMapTouchListener onMapTouchListener) {
        this.f17367r = onMapTouchListener;
    }

    public final void setOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (onMarkerClickListener == null || this.f17372y.contains(onMarkerClickListener)) {
            return;
        }
        this.f17372y.add(onMarkerClickListener);
    }

    public final void setOnMarkerDragListener(OnMarkerDragListener onMarkerDragListener) {
        this.f17330B = onMarkerDragListener;
    }

    public final void setOnMultiPointClickListener(OnMultiPointClickListener onMultiPointClickListener) {
        if (onMultiPointClickListener != null) {
            this.f17329A.add(onMultiPointClickListener);
        }
    }

    public final void setOnMyLocationClickListener(OnMyLocationClickListener onMyLocationClickListener) {
        this.f17331C = onMyLocationClickListener;
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener onPolylineClickListener) {
        if (onPolylineClickListener != null) {
            this.f17373z.add(onPolylineClickListener);
        }
    }

    public final void setOnSynchronizationListener(OnSynchronizationListener onSynchronizationListener) {
        this.f17337I = onSynchronizationListener;
    }

    public void setOverlayUnderPoi(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.e(z10);
    }

    @Deprecated
    public final void setPadding(int i3, int i10, int i11, int i12) {
        setViewPadding(i3, i10, i11, i12);
    }

    public void setPixelFormatTransparent(boolean z10) {
        MapSurfaceView mapSurfaceView = this.f17359h;
        if (mapSurfaceView == null) {
            return;
        }
        if (z10) {
            mapSurfaceView.setPixelFormatTransparent(true);
        } else {
            mapSurfaceView.setPixelFormatTransparent(false);
        }
    }

    public void setPoiTagEnable(PoiTagType poiTagType, boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.a(poiTagType, z10);
        }
    }

    public final void setTrafficEnabled(boolean z10) {
        if (this.j != null) {
            com.baidu.platform.comapi.a.h.a().a("B", "C", "1", null);
            this.j.l(z10);
        }
    }

    public final void setViewPadding(int i3, int i10, int i11, int i12) {
        MapView mapView;
        if (i3 < 0 || i10 < 0 || i11 < 0 || i12 < 0 || this.j == null) {
            return;
        }
        int i13 = b.f17850b[this.f17356d.ordinal()];
        if (i13 != 1) {
            if (i13 == 2 && (mapView = this.f17354a) != null) {
                float width = ((mapView.getWidth() - i3) - i11) / this.f17354a.getWidth();
                float height = ((this.f17354a.getHeight() - i10) - i12) / this.f17354a.getHeight();
                com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
                Point point = this.f17351X;
                dVar.a(new Point((int) ((point.x * width) + i3), (int) ((point.y * height) + i10)));
                this.f17354a.setPadding(i3, i10, i11, i12);
                this.f17354a.invalidate();
                return;
            }
            return;
        }
        TextureMapView textureMapView = this.f17355b;
        if (textureMapView == null) {
            return;
        }
        float width2 = ((textureMapView.getWidth() - i3) - i11) / this.f17355b.getWidth();
        float height2 = ((this.f17355b.getHeight() - i10) - i12) / this.f17355b.getHeight();
        com.baidu.mapsdkplatform.comapi.map.d dVar2 = this.j;
        Point point2 = this.f17351X;
        dVar2.a(new Point((int) ((point2.x * width2) + i3), (int) ((point2.y * height2) + i10)));
        this.f17355b.setPadding(i3, i10, i11, i12);
        this.f17355b.invalidate();
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        showInfoWindow(infoWindow, true);
    }

    public void showInfoWindows(List<InfoWindow> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<InfoWindow> it = list.iterator();
        while (it.hasNext()) {
            showInfoWindow(it.next(), false);
        }
    }

    public final void showMapIndoorPoi(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.C(z10);
            this.f17349U = z10;
        }
    }

    public final void showMapPoi(boolean z10) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar != null) {
            dVar.B(z10);
            this.f17348T = z10;
        }
    }

    public void showOperateLayer(boolean z10) {
        if (this.j == null) {
            return;
        }
        com.baidu.platform.comapi.a.h.a().a("B", "C", "2", null);
        this.j.d(z10);
    }

    public void showSDKLayer() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.d();
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        this.f17332D = snapshotReadyCallback;
        int i3 = b.f17850b[this.f17356d.ordinal()];
        if (i3 != 1) {
            if (i3 != 2 || (mapSurfaceView = this.f17359h) == null || mapSurfaceView.getController() == null) {
                return;
            }
            this.f17359h.doCaptureMapView(new i(this), this.f17359h.getController().getScreenWidth(), this.f17359h.getController().getScreenHeight(), Bitmap.Config.ARGB_8888);
            this.f17359h.requestRender();
            return;
        }
        MapTextureView mapTextureView = this.f17360i;
        if (mapTextureView == null || mapTextureView.getController() == null) {
            return;
        }
        this.f17360i.doCaptureMapView(new h(this), this.f17360i.getController().getScreenWidth(), this.f17360i.getController().getScreenHeight(), Bitmap.Config.ARGB_8888);
        this.f17360i.requestRender();
    }

    public final void snapshotScope(Rect rect, SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        if (this.j == null) {
            return;
        }
        this.f17332D = snapshotReadyCallback;
        int i3 = b.f17850b[this.f17356d.ordinal()];
        if (i3 != 1) {
            if (i3 == 2 && (mapSurfaceView = this.f17359h) != null) {
                mapSurfaceView.doCaptureMapView(new k(this), rect, Bitmap.Config.ARGB_8888);
                this.f17359h.requestRender();
                return;
            }
            return;
        }
        MapTextureView mapTextureView = this.f17360i;
        if (mapTextureView != null) {
            mapTextureView.doCaptureMapView(new j(this), rect, Bitmap.Config.ARGB_8888);
            this.f17360i.requestRender();
        }
    }

    public void startHeatMapFrameAnimation() {
        if (this.j == null) {
            return;
        }
        com.baidu.platform.comapi.a.h.a().a("B", "H", "1", null);
        this.j.o();
    }

    public void stopHeatMapFrameAnimation() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.p();
    }

    public MapBaseIndoorMapInfo.SwitchFloorError switchBaseIndoorMapFloor(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_INFO_ERROR;
            map.put("S", switchFloorError.name());
            com.baidu.platform.comapi.a.h.a().a("B", "C", "3.1", map);
            return switchFloorError;
        }
        MapBaseIndoorMapInfo focusedBaseIndoorMapInfo = getFocusedBaseIndoorMapInfo();
        if (focusedBaseIndoorMapInfo == null) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError2 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put("S", switchFloorError2.name());
            com.baidu.platform.comapi.a.h.a().a("B", "C", "3.1", map);
            return switchFloorError2;
        }
        if (!str2.equals(focusedBaseIndoorMapInfo.f17502a)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError3 = MapBaseIndoorMapInfo.SwitchFloorError.FOCUSED_ID_ERROR;
            map.put("S", switchFloorError3.name());
            com.baidu.platform.comapi.a.h.a().a("B", "C", "3.1", map);
            return switchFloorError3;
        }
        ArrayList<String> floors = focusedBaseIndoorMapInfo.getFloors();
        if (floors == null || !floors.contains(str)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError4 = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_OVERLFLOW;
            map.put("S", switchFloorError4.name());
            com.baidu.platform.comapi.a.h.a().a("B", "C", "3.1", map);
            return switchFloorError4;
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null || !dVar.a(str, str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError5 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put("S", switchFloorError5.name());
            com.baidu.platform.comapi.a.h.a().a("B", "C", "3.1", map);
            return switchFloorError5;
        }
        MapBaseIndoorMapInfo.SwitchFloorError switchFloorError6 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_OK;
        map.put("S", switchFloorError6.name());
        com.baidu.platform.comapi.a.h.a().a("B", "C", "3.1", map);
        return switchFloorError6;
    }

    public void switchLayerOrder(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.j == null) {
            return;
        }
        com.baidu.platform.comapi.a.h.a().a("B", "C", "5", null);
        this.j.a(mapLayer, mapLayer2);
    }

    public boolean switchOverlayLayerAndNavigationLayer(boolean z10) {
        if (this.j == null) {
            return false;
        }
        com.baidu.platform.comapi.a.h.a().a("B", "C", "4", null);
        return this.j.g(z10);
    }

    private BitmapDescriptor b(InfoWindow infoWindow) {
        View view = infoWindow.c;
        if (view == null || !infoWindow.k) {
            return infoWindow.f17491b;
        }
        if (!infoWindow.f17496h) {
            return BitmapDescriptorFactory.fromView(view);
        }
        if (infoWindow.f17497i <= 0) {
            infoWindow.f17497i = SysOSUtil.getDensityDpi();
        }
        return BitmapDescriptorFactory.fromViewWithDpi(infoWindow.c, infoWindow.f17497i);
    }

    private void d() {
        this.f17352Y = false;
        this.k = new CopyOnWriteArrayList();
        this.f17361l = new CopyOnWriteArrayList();
        this.f17362m = new CopyOnWriteArrayList();
        this.f17342N = new ConcurrentHashMap();
        this.f17343O = new ConcurrentHashMap();
        this.f17363n = new CopyOnWriteArrayList();
        this.f17351X = new Point((int) (SysOSUtil.getDensity() * 40.0f), (int) (SysOSUtil.getDensity() * 40.0f));
        this.f17358g = new UiSettings(this.j);
        this.f17364o = new a(this);
        this.f17365p = new c(this);
        this.j.a(new d(this));
        this.j.a(new f(this));
        this.j.a(new g(this));
        this.f17348T = this.j.B();
        this.f17349U = this.j.C();
    }

    public void c() {
        this.f17352Y = true;
        com.baidu.mapsdkplatform.comapi.map.a.c cVar = this.f17353Z;
        if (cVar != null) {
            cVar.c();
            this.f17353Z = null;
        }
        hideInfoWindow();
    }

    public void showInfoWindow(InfoWindow infoWindow, boolean z10) {
        boolean z11;
        MapView mapView;
        Set<InfoWindow> setKeySet = this.f17343O.keySet();
        if (infoWindow == null || setKeySet.contains(infoWindow) || this.f17352Y) {
            return;
        }
        if (z10) {
            hideInfoWindow();
        }
        infoWindow.f17494f = this.f17365p;
        View view = infoWindow.c;
        if (view == null || !infoWindow.k) {
            z11 = true;
        } else {
            view.destroyDrawingCache();
            MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.f17492d).yOffset(infoWindow.f17495g).build();
            int i3 = b.f17850b[this.f17356d.ordinal()];
            if (i3 == 1) {
                TextureMapView textureMapView = this.f17355b;
                if (textureMapView != null) {
                    textureMapView.addView(view, mapViewLayoutParamsBuild);
                }
            } else if (i3 == 2 && (mapView = this.f17354a) != null) {
                mapView.addView(view, mapViewLayoutParamsBuild);
            }
            z11 = false;
        }
        BitmapDescriptor bitmapDescriptorB = b(infoWindow);
        if (bitmapDescriptorB == null) {
            return;
        }
        Overlay overlayA = new MarkerOptions().perspective(false).icon(bitmapDescriptorB).position(infoWindow.f17492d).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.f17495g).infoWindow(infoWindow).a();
        overlayA.listener = this.f17364o;
        overlayA.type = com.baidu.mapsdkplatform.comapi.map.i.popup;
        Bundle bundle = new Bundle();
        overlayA.a(bundle);
        if (infoWindow.c != null) {
            bundle.putInt("draw_with_view", 1);
        } else {
            bundle.putInt("draw_with_view", 0);
        }
        if (this.j != null && z11 && !this.f17352Y) {
            this.j.c(bundle);
            this.k.add(overlayA);
        }
        Marker marker = (Marker) overlayA;
        marker.f17575B = this.f17365p;
        this.f17342N.put(marker.f17646G, infoWindow);
        this.f17343O.put(infoWindow, marker);
        this.f17363n.add(infoWindow);
    }

    private com.baidu.mapsdkplatform.comapi.map.x a(MapStatusUpdate mapStatusUpdate) {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return null;
        }
        com.baidu.mapsdkplatform.comapi.map.x xVarD = dVar.D();
        MapStatus mapStatusA = mapStatusUpdate.a(this.j, getMapStatus());
        if (mapStatusA == null) {
            return null;
        }
        return mapStatusA.b(xVarD);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate) {
        animateMapStatus(mapStatusUpdate, 300);
    }

    public boolean b() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return false;
        }
        return dVar.f();
    }

    private final void a(MyLocationData myLocationData, MyLocationConfiguration myLocationConfiguration) {
        BaiduMap baiduMap;
        Bitmap bitmap;
        float f10;
        if (myLocationData == null || myLocationConfiguration == null || !isMyLocationEnabled()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        LatLng latLng = new LatLng(myLocationData.latitude, myLocationData.longitude);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        try {
            jSONObject.put("type", 0);
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
            jSONObject2.put("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(latLng, (int) myLocationData.accuracy));
            float f11 = myLocationData.direction;
            if (myLocationConfiguration.enableDirection) {
                f10 = f11 % 360.0f;
                if (f10 > 180.0f) {
                    f10 -= 360.0f;
                } else if (f10 < -180.0f) {
                    f10 += 360.0f;
                }
            } else {
                f10 = -1001.0f;
            }
            jSONObject2.put("direction", f10);
            jSONObject2.put("iconarrownor", "NormalLocArrow");
            jSONObject2.put("iconarrownorid", 28);
            jSONObject2.put("iconarrowfocid", 29);
            jSONObject2.put("iconarrowfoc", "FocusLocArrow");
            jSONObject2.put("lineid", myLocationConfiguration.accuracyCircleStrokeColor);
            jSONObject2.put("areaid", myLocationConfiguration.accuracyCircleFillColor);
            jSONArray.put(jSONObject2);
            if (myLocationConfiguration.locationMode == MyLocationConfiguration.LocationMode.COMPASS) {
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                jSONObject3.put("radius", 0);
                jSONObject3.put("direction", 0);
                jSONObject3.put("iconarrownor", "direction_wheel");
                jSONObject3.put("iconarrowfoc", "direction_wheel");
                jSONObject3.put("iconarrownorid", 54);
                jSONObject3.put("iconarrowfocid", 54);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("data", jSONArray);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        BitmapDescriptor bitmapDescriptor = myLocationConfiguration.customMarker;
        if (bitmapDescriptor == null || (bitmap = bitmapDescriptor.getBitmap()) == null || bitmap.isRecycled()) {
            baiduMap = this;
        } else {
            ArrayList arrayList = new ArrayList();
            OverlayLocationData overlayLocationData = new OverlayLocationData();
            overlayLocationData.setImage(bitmap);
            overlayLocationData.setImgHeight(bitmap.getHeight());
            overlayLocationData.setImgWidth(bitmap.getWidth());
            overlayLocationData.setImgName("icon");
            overlayLocationData.setRotation(myLocationConfiguration.enableDirection ? 1 : 0);
            arrayList.add(overlayLocationData);
            baiduMap = this;
            com.baidu.mapsdkplatform.comapi.map.d dVar = baiduMap.j;
            if (dVar != null) {
                dVar.a(arrayList);
            }
        }
        com.baidu.mapsdkplatform.comapi.map.d dVar2 = baiduMap.j;
        if (dVar2 != null) {
            dVar2.a(jSONObject.toString(), (Bundle) null);
        }
        int i3 = b.f17849a[myLocationConfiguration.locationMode.ordinal()];
        if (i3 == 1) {
            baiduMap.animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().rotate(myLocationData.direction).overlook(-45.0f).target(new LatLng(myLocationData.latitude, myLocationData.longitude)).targetScreen(baiduMap.getMapStatus().targetScreen).zoom(baiduMap.getMapStatus().zoom).build()));
        } else {
            if (i3 != 2) {
                return;
            }
            baiduMap.animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().target(new LatLng(myLocationData.latitude, myLocationData.longitude)).zoom(baiduMap.getMapStatus().zoom).rotate(baiduMap.getMapStatus().rotate).overlook(baiduMap.getMapStatus().overlook).targetScreen(baiduMap.getMapStatus().targetScreen).build()));
        }
    }

    public BaiduMap(Context context, MapSurfaceView mapSurfaceView, com.baidu.mapsdkplatform.comapi.map.v vVar) {
        this.f17359h = mapSurfaceView;
        com.baidu.mapsdkplatform.comapi.map.d dVar = new com.baidu.mapsdkplatform.comapi.map.d(context, mapSurfaceView, vVar, (String) null, 0);
        this.j = dVar;
        mapSurfaceView.setBaseMap(dVar);
        this.f17356d = com.baidu.mapsdkplatform.comapi.map.w.GLSurfaceView;
        d();
    }

    public void hideInfoWindow(InfoWindow infoWindow) {
        MapView mapView;
        Set<InfoWindow> setKeySet = this.f17343O.keySet();
        if (infoWindow == null || setKeySet.isEmpty() || !setKeySet.contains(infoWindow)) {
            return;
        }
        View view = infoWindow.c;
        if (view != null) {
            int i3 = b.f17850b[this.f17356d.ordinal()];
            if (i3 == 1) {
                TextureMapView textureMapView = this.f17355b;
                if (textureMapView != null) {
                    textureMapView.removeView(view);
                }
            } else if (i3 == 2 && (mapView = this.f17354a) != null) {
                mapView.removeView(view);
            }
        }
        Marker marker = this.f17343O.get(infoWindow);
        if (marker != null) {
            marker.remove();
            this.f17342N.remove(marker.f17646G);
        }
        this.f17343O.remove(infoWindow);
        this.f17363n.remove(infoWindow);
    }

    public void a(HeatMap heatMap) {
        this.f17340L.lock();
        try {
            HeatMap heatMap2 = this.f17339K;
            if (heatMap2 != null && this.j != null && heatMap == heatMap2) {
                heatMap2.b();
                this.f17339K.c();
                this.f17339K.f17458a = null;
                this.j.q();
                this.f17339K = null;
                this.j.r(false);
            }
        } finally {
            this.f17340L.unlock();
        }
    }

    public void a() {
        com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
        if (dVar == null) {
            return;
        }
        dVar.v();
    }

    private Point a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (String str2 : str.replaceAll("^\\{", "").replaceAll("\\}$", "").split(",")) {
            String[] strArrSplit = str2.replaceAll("\"", "").split(":");
            if ("x".equals(strArrSplit[0])) {
                iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
            }
            if ("y".equals(strArrSplit[0])) {
                iIntValue2 = Integer.valueOf(strArrSplit[1]).intValue();
            }
        }
        return new Point(iIntValue, iIntValue2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    public void a(InfoWindow infoWindow) {
        boolean z10;
        MapView mapView;
        if (infoWindow == null || this.f17352Y) {
            return;
        }
        Set<InfoWindow> setKeySet = this.f17343O.keySet();
        if (!setKeySet.isEmpty() && setKeySet.contains(infoWindow)) {
            View view = infoWindow.c;
            if (view == null || !infoWindow.k) {
                z10 = true;
            } else {
                view.destroyDrawingCache();
                MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.f17492d).yOffset(infoWindow.f17495g).build();
                int i3 = b.f17850b[this.f17356d.ordinal()];
                if (i3 == 1) {
                    TextureMapView textureMapView = this.f17355b;
                    if (textureMapView != null) {
                        textureMapView.addView(view, mapViewLayoutParamsBuild);
                        view.setLayoutParams(mapViewLayoutParamsBuild);
                    }
                } else if (i3 == 2 && (mapView = this.f17354a) != null) {
                    mapView.addView(view, mapViewLayoutParamsBuild);
                }
                if (infoWindow.j) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            BitmapDescriptor bitmapDescriptorB = b(infoWindow);
            Marker marker = this.f17343O.get(infoWindow);
            if (marker != null) {
                Bundle bundle = new Bundle();
                if (infoWindow.f17491b != null) {
                    marker.type = com.baidu.mapsdkplatform.comapi.map.i.popup;
                    marker.f17581b = bitmapDescriptorB;
                    if (infoWindow.c != null) {
                        bundle.putInt("draw_with_view", 1);
                    } else {
                        bundle.putInt("draw_with_view", 0);
                    }
                }
                marker.f17580a = infoWindow.f17492d;
                marker.f17587i = infoWindow.f17495g;
                marker.a(bundle);
                if (this.j == null || !z10 || this.f17352Y) {
                    return;
                }
                this.j.e(bundle);
                return;
            }
            return;
        }
        showInfoWindow(infoWindow, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i3) {
        if (i3 != 0) {
            switch (i3) {
                case 1004:
                    return "网络连接错误";
                case WebSocketProtocol.CLOSE_NO_STATUS_CODE /* 1005 */:
                    return "请求发送错误";
                case 1006:
                    return "响应数据读取失败";
                case 1007:
                    return "返回响应数据过大，数据溢出";
                case 1008:
                    return "当前网络类型有问题";
                case 1009:
                    return "数据不一致";
                case 1010:
                    return "请求取消";
                case 1011:
                    return "网络超时错误";
                case 1012:
                    return "网络连接超时";
                case 1013:
                    return "网络发送超时";
                case 1014:
                    return "网络接收超时";
                case 1015:
                    return "DNS解析错误";
                case 1016:
                    return "DNS解析超时";
                case 1017:
                    return "网络写错误";
                case 1018:
                    return "SSL握手错误";
                case 1019:
                    return "SSL握手超时";
                default:
                    return "";
            }
        }
        return "数据请求成功";
    }

    public void a(TileOverlay tileOverlay) {
        this.f17341M.lock();
        if (tileOverlay != null) {
            try {
                if (this.f17338J == tileOverlay) {
                    tileOverlay.b();
                    tileOverlay.f17783a = null;
                    com.baidu.mapsdkplatform.comapi.map.d dVar = this.j;
                    if (dVar != null) {
                        dVar.e();
                    }
                }
            } finally {
                this.f17338J = null;
                this.f17341M.unlock();
            }
        }
    }
}
