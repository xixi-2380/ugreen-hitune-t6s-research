package com.baidu.platform.comapi.map;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.facebook.react.uimanager.ViewProps;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.tencent.bugly.BuglyStrategy;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MapController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static boolean f18644A = true;
    public static final String ANDROID_SDK_LAYER_TAG = "android_sdk";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static float f18645B = 0.0f;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static float f18646C = 0.0f;
    public static final String CITY_AREA_TAG = "cityarea";
    public static final String COMPASS_LAYER_TAG = "compass";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static boolean f18647D = false;
    public static final String DEFAULT_LAYER_TAG = "default";
    public static final String DYNAMIC_MAP_LAYER_TAG = "dynamicmap";
    public static final String FOOTSURFACE_LAYER_TAG = "footsurface";
    public static final String HEATMAP_LAYER_TAG = "heatmap";
    public static final String ITEM_LAYER_TAG = "item";
    public static final String ITSROUTE_LAYER_TAG = "itsroute";
    public static final String LOCAL_LIMIT_MAP_LAYER_TAG = "dynamiclimit";
    public static final String LOCATION_LAYER_TAG = "location";
    public static final int MSG_LONGLINK_CONNECT = 1;
    public static final int MSG_LONGLINK_DISCONNECT = 2;
    public static final String POISON_LAYER_TAG = "poison";
    public static final String POPUP_LAYER_TAG = "popup";
    public static final String RTPOPUP_LAYER_TAG = "rtpopup";
    public static final String RT_POPUP_LAYER_TAG = "rtpopup";
    public static final String SHARELOCATION_BUBBLE = "smshare";
    public static final String STREETPOPUP_LAYER_TAG = "streetpopup";
    public static final String STREETROUTE_LAYER_TAG = "streetroute";

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static long f18648U = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static List<AppBaseMap> f18649Z = new ArrayList();
    public static boolean isCompass = false;
    private static final String k = "MapController";
    public static boolean mLocIconOnScreen = true;
    public static boolean m_registered_SENSOR_ORIENTATION;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f18662Q;
    private long aa;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    SoftReference<MapViewInterface> f18679i;
    NaviMapViewListener j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.baidu.platform.comapi.map.b.d f18680l;
    public boolean mHasMapObjDraging;
    public boolean mIsMapLoadFinish;
    public boolean mIsMapLoadStart;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MapFirstFrameCallback f18686r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Point f18688t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private LatLng f18689u;
    private Handler x;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18681m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18682n = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18669a = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18683o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18684p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18685q = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18687s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AppBaseMap f18690v = null;
    private long w = 0;
    public int nearlyRadius = 20;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f18650E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f18651F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f18652G = false;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f18653H = false;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private a f18654I = new a();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f18655J = true;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f18656K = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f18657L = true;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f18658M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f18659N = -1.0f;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f18660O = -1.0f;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f18661P = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f18663R = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f18664S = false;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f18665T = false;
    private boolean V = true;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f18666W = true;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f18667X = true;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f18668Y = true;
    public boolean mIsInertialAnimation = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    MapViewListener f18673b = null;
    CaptureMapListener c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    k f18674d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    am f18675e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    MapRenderModeChangeListener f18676f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    EngineMsgListener f18677g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    MapViewSurfaceListener f18678h = null;
    public float mMaxZoomLevel = 21.0f;
    public float mMinZoomLevel = 4.0f;
    public boolean mIsMoving = false;
    public boolean mIsAnimating = false;

    /* JADX INFO: renamed from: ab, reason: collision with root package name */
    private boolean f18670ab = false;
    private boolean ac = false;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private com.baidu.platform.comapi.map.b.b f18671ad = new com.baidu.platform.comapi.map.b.b(this);

    /* JADX INFO: renamed from: ae, reason: collision with root package name */
    private MapControlMode f18672ae = MapControlMode.DEFAULT;
    public List<ak> mListeners = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f18691y = SysOSUtil.getInstance().getScreenWidth();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f18692z = SysOSUtil.getInstance().getScreenHeight();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum HeatMapType {
        CITY(0),
        SCENERY(1),
        CEMETERY(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18694a;

        HeatMapType(int i3) {
            this.f18694a = i3;
        }

        public int getId() {
            return this.f18694a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum MapControlMode {
        DEFAULT(1),
        INDOOR(2),
        STREET(3),
        STREET_WAITING(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18696a;

        MapControlMode(int i3) {
            this.f18696a = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface MapFirstFrameCallback {
        void onFirstFrameDrawing(MapController mapController);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum MapLayerType {
        DEFAULT(1),
        SATELLITE(2),
        INDOOR(3),
        STREET(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18698a;

        MapLayerType(int i3) {
            this.f18698a = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum MapSceneMode {
        DEFAULT(0),
        POI(1),
        ROUTE(2),
        INTERNAL(3),
        INDOOR(7);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18700a;

        MapSceneMode(int i3) {
            this.f18700a = i3;
        }

        public int getMode() {
            return this.f18700a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum MapStyleMode {
        DEFAULT(1),
        SEARCH_POI(2),
        SEARCH_ROUTE(3),
        NAV_DAY(4),
        NAV_NIGHT(5),
        WALK_DAY(6),
        INTERNAL(7),
        INTERNAL_SPECIAL(8),
        FOOT_PRINT(9);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18702a;

        MapStyleMode(int i3) {
            this.f18702a = i3;
        }

        public int getMode() {
            return this.f18702a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum RecommendPoiScene {
        BASE(0),
        INTERNATIONAL(1);

        public int value;

        RecommendPoiScene(int i3) {
            this.value = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum RecycleMemoryLevel {
        NORMAL(0),
        FULL(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18705a;

        RecycleMemoryLevel(int i3) {
            this.f18705a = i3;
        }

        public int getLevel() {
            return this.f18705a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f18706a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f18707b = CropImageView.DEFAULT_ASPECT_RATIO;
        GeoPoint c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.baidu.platform.comapi.basestruct.Point f18708d;

        public a() {
        }

        public void a() {
            this.f18706a = false;
            this.f18707b = CropImageView.DEFAULT_ASPECT_RATIO;
            this.c = null;
            this.f18708d = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends com.baidu.platform.comapi.util.j {
        public b() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.j
        public void a(Message message) {
            boolean z10;
            NaviMapViewListener naviMapViewListener;
            NaviMapViewListener naviMapViewListener2;
            k kVar;
            CaptureMapListener captureMapListener;
            if (message.what == 4000 && (captureMapListener = MapController.this.c) != null) {
                captureMapListener.onGetCaptureMap(message.arg2 == 1);
            }
            if (message.what == 519 && (kVar = MapController.this.f18674d) != null) {
                kVar.a();
            }
            int i3 = message.what;
            if (i3 == 39) {
                if (((Long) message.obj).longValue() != MapController.this.w) {
                    return;
                }
                int i10 = message.arg1;
                if (i10 == 2) {
                    if (MapController.this.mListeners == null) {
                        return;
                    }
                    for (int i11 = 0; i11 < MapController.this.mListeners.size(); i11++) {
                        ak akVar = MapController.this.mListeners.get(i11);
                        if (akVar != null) {
                            akVar.c();
                        }
                    }
                    MapController mapController = MapController.this;
                    mapController.mIsMoving = false;
                    mapController.mIsAnimating = false;
                } else if (i10 == 100) {
                    if (MapController.this.f18664S) {
                        SoftReference<MapViewInterface> softReference = MapController.this.f18679i;
                        if (softReference == null || softReference.get() == null) {
                            return;
                        } else {
                            com.baidu.platform.comapi.util.k.b().execute(new m(this, MapController.this.getMapStatus()));
                        }
                    }
                    if (MapController.this.f18665T) {
                        MapController.this.f18665T = false;
                    }
                    MapController.this.f18651F = false;
                    MapController mapController2 = MapController.this;
                    mapController2.mIsMoving = false;
                    mapController2.mIsAnimating = false;
                    if (mapController2.getMapViewListener() != null) {
                        MapController.this.getMapViewListener().onMapAnimationFinish();
                    }
                    if (MapController.this.isNaviMode() && (naviMapViewListener = MapController.this.j) != null) {
                        naviMapViewListener.onMapAnimationFinish();
                    }
                    MapController mapController3 = MapController.this;
                    if (mapController3.mListeners != null && mapController3.f18663R) {
                        com.baidu.mapsdkplatform.comapi.map.x mapStatusInner = MapController.this.getMapStatusInner();
                        for (int i12 = 0; i12 < MapController.this.mListeners.size(); i12++) {
                            ak akVar2 = MapController.this.mListeners.get(i12);
                            if (akVar2 != null) {
                                akVar2.c(mapStatusInner);
                            }
                        }
                    }
                } else if (i10 == 200) {
                    MapController.this.mIsMoving = false;
                } else if (i10 != 300) {
                    MapRenderModeChangeListener mapRenderModeChangeListener = MapController.this.f18676f;
                    if (mapRenderModeChangeListener != null) {
                        mapRenderModeChangeListener.onMapRenderModeChange(i10);
                    }
                    if (MapController.this.isNaviMode() && (naviMapViewListener2 = MapController.this.j) != null) {
                        naviMapViewListener2.onMapRenderModeChange(message.arg1);
                    }
                } else if (MapController.this.f18686r != null) {
                    MapController.this.f18686r.onFirstFrameDrawing(MapController.this);
                }
                MapController mapController4 = MapController.this;
                if (!mapController4.mIsMapLoadFinish && mapController4.f18692z > 0 && MapController.this.f18691y > 0 && MapController.this.getMapView() != null && MapController.this.getMapView().getProjection() != null && MapController.this.getMapView().getProjection().fromPixels(0, 0) != null) {
                    MapController.this.mIsMapLoadFinish = true;
                    com.baidu.platform.comapi.util.k.a(new n(this), 0L);
                }
                if (MapController.this.mListeners != null) {
                    for (int i13 = 0; i13 < MapController.this.mListeners.size(); i13++) {
                        ak akVar3 = MapController.this.mListeners.get(i13);
                        if (akVar3 != null) {
                            akVar3.a();
                        }
                    }
                }
            } else if (i3 == 41) {
                if (((Long) message.obj).longValue() != MapController.this.w) {
                    return;
                }
                MapController mapController5 = MapController.this;
                if (mapController5.mListeners == null) {
                    return;
                }
                if (mapController5.mIsMoving || mapController5.mIsAnimating) {
                    com.baidu.mapsdkplatform.comapi.map.x mapStatusInner2 = mapController5.getMapStatusInner();
                    for (int i14 = 0; i14 < MapController.this.mListeners.size(); i14++) {
                        ak akVar4 = MapController.this.mListeners.get(i14);
                        if (akVar4 != null) {
                            akVar4.b(mapStatusInner2);
                        }
                    }
                }
            } else if (i3 == 2082) {
                int i15 = message.arg1;
                if (i15 == 1003) {
                    z10 = true;
                    i15 = 0;
                } else {
                    z10 = false;
                }
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("onMapRenderValidFrame isValid = " + z10 + "; errorCode = " + i15);
                }
                if (MapController.this.mListeners != null) {
                    for (int i16 = 0; i16 < MapController.this.mListeners.size(); i16++) {
                        ak akVar5 = MapController.this.mListeners.get(i16);
                        if (akVar5 != null) {
                            akVar5.a(z10, i15);
                        }
                    }
                }
            }
            if (message.what == 512) {
                int i17 = message.arg1;
                if (MapController.this.getMapViewListener() != null) {
                    MapController.this.getMapViewListener().onClickedPopup(i17);
                }
            }
            if (message.what == 50) {
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("EngineMeassage IndoorMap msg.what = " + message.what + "; msg.arg1 = " + message.arg1);
                }
                MapController mapController6 = MapController.this;
                EngineMsgListener engineMsgListener = mapController6.f18677g;
                if (engineMsgListener != null) {
                    int i18 = message.arg1;
                    if (i18 == 1) {
                        MapController.this.f18677g.onEnterIndoorMapMode(mapController6.getFocusedBaseIndoorMapInfo());
                    } else if (i18 == 0) {
                        engineMsgListener.onExitIndoorMapMode();
                    }
                }
                MapController mapController7 = MapController.this;
                if (mapController7.mListeners == null) {
                    return;
                }
                IndoorMapInfo focusedBaseIndoorMapInfo = mapController7.getFocusedBaseIndoorMapInfo();
                for (int i19 = 0; i19 < MapController.this.mListeners.size(); i19++) {
                    ak akVar6 = MapController.this.mListeners.get(i19);
                    if (akVar6 != null) {
                        int i20 = message.arg1;
                        if (i20 == 0) {
                            akVar6.a(false);
                            MapController.this.mMaxZoomLevel = 21.0f;
                        } else if (i20 == 1) {
                            if (MapController.this.getMapStatus().level < 18.0f || focusedBaseIndoorMapInfo == null) {
                                akVar6.a(false);
                                MapController.this.mMaxZoomLevel = 21.0f;
                            } else {
                                akVar6.a(true);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            }
                        }
                    }
                }
            }
            if (message.what == 51) {
                MapController.this.setNetStatus(message.arg1);
            }
            if (message.what == 65301) {
                MapController mapController8 = MapController.this;
                if (mapController8.f18677g != null) {
                    int i21 = message.arg1;
                    if (i21 == 1) {
                        mapController8.getMapBarData();
                    } else if (i21 == 0) {
                        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a());
                    }
                }
            }
        }
    }

    public MapController() {
        this.x = null;
        this.x = new b();
        c();
    }

    public static native int CleanAfterDBClick(long j, float f10, float f11);

    public static int GetAdaptKeyCode(int i3) {
        switch (i3) {
            case 19:
                return 17;
            case 20:
                return 19;
            case 21:
                return 16;
            case 22:
                return 18;
            default:
                return 0;
        }
    }

    public static native int MapProc(long j, int i3, int i10, int i11, int i12, int i13, double d10, double d11, double d12, double d13);

    public static int getScaleDis(int i3) {
        switch (i3) {
            case 1:
                return 10000000;
            case 2:
                return 5000000;
            case 3:
                return 2000000;
            case 4:
                return 1000000;
            case 5:
                return 500000;
            case 6:
                return 200000;
            case 7:
                return BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
            case 8:
                return 50000;
            case 9:
                return ErrorCode.ERROR_IVW_ENGINE_UNINI;
            case 10:
                return BluetoothConstant.RECEIVE_OTA_CMD_TIMEOUT;
            case 11:
                return LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return 200;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return !a() ? CropImageView.DEFAULT_ASPECT_RATIO : this.f18690v.GetFZoomToBoundF(bundle, bundle2);
    }

    public int MapMsgProc(int i3, int i10, int i11) {
        return MapMsgProc(i3, i10, i11, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public void SetStyleMode(int i3) {
        setMapScene(i3);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f18690v.addOneOverlayItem(bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (a()) {
            this.f18690v.AddStreetCustomMarker(bundle, bitmap);
        }
    }

    public void animateTo(GeoPoint geoPoint, int i3) {
        if (a()) {
            MapStatus mapStatus = getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            setMapStatusWithAnimation(mapStatus, i3);
        }
    }

    public boolean cleanCache(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.f18690v;
        return appBaseMap != null && appBaseMap.CleanCache(mapLayerType.f18698a);
    }

    public void clearUniversalLayer() {
        if (a()) {
            this.f18690v.clearUniversalLayer();
        }
    }

    public boolean createByDuplicateAppBaseMap(long j) {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f18690v = appBaseMap;
        if (!appBaseMap.CreateByDuplicate(j)) {
            this.f18690v = null;
            this.w = 0L;
            return false;
        }
        this.ac = true;
        this.w = this.f18690v.GetId();
        List<AppBaseMap> list = f18649Z;
        if (list != null) {
            list.add(this.f18690v);
        }
        return true;
    }

    public void enablePOIAnimation(boolean z10) {
        if (a()) {
            this.f18690v.enablePOIAnimation(z10);
        }
    }

    public void forceSetMapScene(int i3) {
        this.f18683o = i3;
        if (a()) {
            this.f18690v.setMapScene(this.f18683o);
        }
    }

    public boolean forceSetMapThemeScene(int i3, int i10, Bundle bundle) {
        this.f18684p = i3;
        this.f18683o = i10;
        if (a()) {
            return this.f18690v.setMapThemeScene(i3, i10, bundle);
        }
        return false;
    }

    public float getAdapterZoomUnitsEx() {
        return !a() ? CropImageView.DEFAULT_ASPECT_RATIO : this.f18690v.GetAdapterZoomUnitsEx();
    }

    public AppBaseMap getBaseMap() {
        return this.f18690v;
    }

    public int getCacheSize(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.f18690v;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.GetCacheSize(mapLayerType.f18698a);
    }

    public CaptureMapListener getCaptureMapListener() {
        return this.c;
    }

    public String getCityInfoByID(int i3) {
        AppBaseMap appBaseMap = this.f18690v;
        if (appBaseMap != null) {
            return appBaseMap.GetCityInfoByID(i3);
        }
        return null;
    }

    public MapStatus getCurrentMapStatus() {
        return a(false);
    }

    public float getCurrentZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.f18690v;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus(false)) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public IndoorMapInfo getFocusedBaseIndoorMapInfo() {
        String[] strArr;
        int[] iArr;
        if (!a()) {
            return null;
        }
        String strGetFocusedBaseIndoorMapInfo = this.f18690v.GetFocusedBaseIndoorMapInfo();
        if (!TextUtils.isEmpty(strGetFocusedBaseIndoorMapInfo)) {
            try {
                JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
                String strOptString = jSONObject.optString("focusindoorid");
                String strOptString2 = jSONObject.optString("curfloor");
                int iOptInt = jSONObject.optInt("idrtype");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    strArr = new String[jSONArrayOptJSONArray.length()];
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i3));
                    }
                    arrayList.toArray(strArr);
                } else {
                    strArr = null;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("floorattribute");
                if (jSONArrayOptJSONArray2 != null) {
                    iArr = new int[jSONArrayOptJSONArray2.length()];
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray2.length(); i10++) {
                        iArr[i10] = jSONArrayOptJSONArray2.optInt(i10);
                    }
                } else {
                    iArr = null;
                }
                return new IndoorMapInfo(strOptString, strOptString2, strArr, iArr, iOptInt, jSONObject.optInt("idrguide"), jSONObject.optString("idrsearch"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public com.baidu.platform.comapi.map.b.d getGestureMonitor() {
        if (this.f18680l == null) {
            this.f18680l = new com.baidu.platform.comapi.map.b.d(this);
        }
        return this.f18680l;
    }

    public Bundle getGestureOptInfoForLog() {
        Bundle bundle = null;
        if (!this.f18654I.f18706a) {
            return null;
        }
        MapStatus mapStatus = getMapStatus();
        int intX = this.f18654I.f18708d.getIntX();
        int intY = this.f18654I.f18708d.getIntY();
        double dSqrt = Math.sqrt((intY * intY) + (intX * intX));
        boolean z10 = false;
        boolean z11 = dSqrt > 100.0d;
        float f10 = this.f18654I.f18707b;
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && Math.abs(mapStatus.level - f10) >= 0.5d) {
            z10 = true;
        }
        if (z11 || z10) {
            bundle = new Bundle();
            bundle.putDouble("pre_x", this.f18654I.c.getLongitude());
            bundle.putDouble("pre_y", this.f18654I.c.getLatitude());
            bundle.putFloat("pre_level", this.f18654I.f18707b);
        }
        this.f18654I.a();
        return bundle;
    }

    public k getHideIndoorPopupListener() {
        return this.f18674d;
    }

    public EngineMsgListener getIndoorMapListener() {
        return this.f18677g;
    }

    public LatLng getLatLngGesturesCenter() {
        return this.f18689u;
    }

    public List<ak> getListeners() {
        return this.mListeners;
    }

    public boolean getMapBarData() {
        if (!a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        this.f18690v.getMapBarData(bundle);
        byte[] byteArray = new byte[0];
        String string = bundle.containsKey("uid") ? bundle.getString("uid") : null;
        String string2 = bundle.containsKey("searchbound") ? bundle.getString("searchbound") : null;
        String string3 = bundle.containsKey("curfloor") ? bundle.getString("curfloor") : null;
        if (bundle.containsKey("barinfo")) {
            byteArray = bundle.getByteArray("barinfo");
        }
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b(string, string2, string3, byteArray));
        return true;
    }

    public boolean getMapBarShowData() {
        if (!a()) {
            return false;
        }
        return this.f18690v.getMapBarData(new Bundle());
    }

    public boolean getMapClickEnable() {
        return this.f18650E;
    }

    public MapControlMode getMapControlMode() {
        return this.f18672ae;
    }

    public long getMapId() {
        return this.w;
    }

    public MapRenderModeChangeListener getMapRenderModeChangeListener() {
        return this.f18676f;
    }

    public int getMapScene() {
        if (a()) {
            return this.f18690v.getMapScene();
        }
        return 0;
    }

    public MapStatus getMapStatus() {
        return a(true);
    }

    public com.baidu.mapsdkplatform.comapi.map.x getMapStatusInner() {
        if (!a()) {
            return null;
        }
        Bundle bundleGetMapStatus = this.f18690v.GetMapStatus();
        com.baidu.mapsdkplatform.comapi.map.x xVar = new com.baidu.mapsdkplatform.comapi.map.x();
        xVar.a(bundleGetMapStatus);
        return xVar;
    }

    public int getMapTheme() {
        if (a()) {
            return this.f18690v.getMapTheme();
        }
        return 0;
    }

    public MapViewInterface getMapView() {
        SoftReference<MapViewInterface> softReference = this.f18679i;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        return this.f18673b;
    }

    public MapViewSurfaceListener getMapViewSurfaceListener() {
        return this.f18678h;
    }

    public NaviMapViewListener getNaviMapViewListener() {
        return this.j;
    }

    public Point getPointGesturesCenter() {
        return this.f18688t;
    }

    public String getProjectionPt(String str) {
        if (a()) {
            return this.f18690v.getProjectionPt(str);
        }
        return null;
    }

    public int getScaleLevel(int i3, int i10) {
        if (a()) {
            return this.f18690v.getScaleLevel(i3, i10);
        }
        return 0;
    }

    public int getSceneLayerScene() {
        return this.f18683o;
    }

    public int getSceneLayerTheme() {
        return this.f18684p;
    }

    public int getScreenHeight() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i3 = winRound.bottom - winRound.top;
        this.f18692z = i3;
        return i3;
    }

    public int getScreenWidth() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i3 = winRound.right - winRound.left;
        this.f18691y = i3;
        return i3;
    }

    public am getStreetArrowClickListener() {
        return this.f18675e;
    }

    public int getVMPMapCityCode() {
        if (this.f18690v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.f18690v.GetVMPMapCityInfo(bundle);
        return bundle.getInt(TmpConstant.PAYLOAD_CODE);
    }

    public int getVMPMapCityItsInfo() {
        if (this.f18690v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "its");
        this.f18690v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public int getVMPMapCityLevel() {
        if (this.f18690v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.f18690v.GetVMPMapCityInfo(bundle);
        return bundle.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public int getVMPMapCitySatInfo() {
        if (this.f18690v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "sat");
        this.f18690v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public float getZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.f18690v;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus()) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public float getZoomToBound(Bundle bundle, int i3, int i10) {
        return !a() ? CropImageView.DEFAULT_ASPECT_RATIO : this.f18690v.GetZoomToBound(bundle, i3, i10);
    }

    public float getZoomToBoundF(Bundle bundle) {
        return !a() ? CropImageView.DEFAULT_ASPECT_RATIO : this.f18690v.GetZoomToBoundF(bundle);
    }

    public double getZoomUnitsInMeter() {
        Bundle bundleGetMapStatus;
        AppBaseMap baseMap = getBaseMap();
        if (baseMap != null && (bundleGetMapStatus = baseMap.GetMapStatus()) != null) {
            double d10 = bundleGetMapStatus.getFloat("adapterZoomUnits");
            if (d10 > 1.0E-4d) {
                return d10;
            }
        }
        return Math.pow(2.0d, 18.0f - getZoomLevel());
    }

    public void handleClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public void handleDoubleClickZoom(MotionEvent motionEvent) {
        if (System.currentTimeMillis() - this.f18662Q < 100) {
            return;
        }
        mapStatusChangeStart();
        this.mIsAnimating = true;
        float y6 = motionEvent.getY();
        float f10 = this.f18660O - y6;
        MapMsgProc(8193, 3, (int) ((f10 / (getScreenHeight() / 9.0f)) * 10000.0f));
        this.f18661P = f10;
        this.f18660O = y6;
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.d());
        if (!isNaviMode() || getNaviMapViewListener() == null) {
            return;
        }
        getNaviMapViewListener().onAction(521, null);
    }

    public void handleDoubleDownClick(MotionEvent motionEvent) {
        this.f18656K = true;
        this.f18659N = motionEvent.getX();
        this.f18660O = motionEvent.getY();
        this.f18662Q = System.currentTimeMillis();
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.d());
    }

    public void handleDoubleTouch(MotionEvent motionEvent) {
        SoftReference<MapViewInterface> softReference;
        GeoPoint geoPointFromPixels;
        float latitudeE6;
        NaviMapViewListener naviMapViewListener;
        if (System.currentTimeMillis() - this.f18662Q > 150) {
            return;
        }
        if (isNaviMode() && (naviMapViewListener = this.j) != null) {
            naviMapViewListener.onAction(513, motionEvent);
            return;
        }
        if (!this.f18655J || (softReference = this.f18679i) == null || softReference.get() == null || this.f18679i.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        float x = motionEvent.getX() - ((getScreenWidth() / 2) + mapStatus.winRound.left);
        float y6 = (motionEvent.getY() - ((getScreenHeight() / 2) + mapStatus.winRound.top)) * (-1.0f);
        boolean z10 = isCompass;
        float longitudeE6 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (z10 || this.f18658M) {
            geoPointFromPixels = this.f18679i.get().getProjection().fromPixels((getScreenWidth() / 2) + mapStatus.winRound.left, (getScreenHeight() / 2) + mapStatus.winRound.top);
            x = 0.0f;
            y6 = 0.0f;
        } else if (this.f18688t != null) {
            Projection projection = this.f18679i.get().getProjection();
            Point point = this.f18688t;
            geoPointFromPixels = projection.fromPixels(point.x, point.y);
        } else {
            LatLng latLng = this.f18689u;
            geoPointFromPixels = latLng != null ? CoordUtil.ll2mc(latLng) : this.f18679i.get().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            latitudeE6 = 0.0f;
        }
        this.f18664S = true;
        Point point2 = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        if (geoPointFromPixels != null && this.mListeners != null) {
            for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                ak akVar = this.mListeners.get(i3);
                if (akVar != null) {
                    akVar.b(geoPointFromPixels);
                    if (akVar.a(point2, getMapStatusInner())) {
                        return;
                    }
                }
            }
        }
        getGestureMonitor().b(this.f18679i.get().getZoomLevel() + 1.0f);
        mapStatusChangeStart();
        MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f18692z / 2) << 16) | (this.f18691y / 2), 0, 0, longitudeE6, latitudeE6, x, y6);
        f18648U = System.currentTimeMillis();
        procGestureForLog(false, null);
    }

    @SuppressLint({"FloatMath"})
    public boolean handleFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (!f18644A || !this.f18668Y || !this.f18682n) {
            return false;
        }
        float fSqrt = (float) (((double) (((float) Math.sqrt((f11 * f11) + (f10 * f10))) / (SysOSUtil.getInstance().getDensityDPI() / 310.0f))) * 1.3d);
        if (getMapControlMode() != MapControlMode.STREET && fSqrt < 300.0f) {
            this.f18651F = false;
            return false;
        }
        this.f18651F = true;
        if (this.mListeners != null) {
            com.baidu.mapsdkplatform.comapi.map.x mapStatusInner = getMapStatusInner();
            for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                ak akVar = this.mListeners.get(i3);
                if (akVar != null && akVar.a(motionEvent2, f10, f11, mapStatusInner)) {
                    this.f18670ab = false;
                    return false;
                }
            }
        }
        getGestureMonitor().a();
        mapStatusChangeStart();
        MapMsgProc(34, (int) fSqrt, (((int) motionEvent2.getY()) << 16) | ((int) motionEvent2.getX()));
        if (getMapViewListener() != null) {
            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.c());
        }
        this.f18670ab = false;
        if (this.mListeners != null) {
            for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                ak akVar2 = this.mListeners.get(i10);
                if (akVar2 != null) {
                    akVar2.a(motionEvent2);
                }
            }
        }
        return true;
    }

    public boolean handleKeyEvent(int i3, KeyEvent keyEvent) {
        int iGetAdaptKeyCode = GetAdaptKeyCode(i3);
        if (iGetAdaptKeyCode == 0) {
            return false;
        }
        MapMsgProc(1, iGetAdaptKeyCode, 0);
        return true;
    }

    public void handleLongClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONLONGCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public int handleMapModeGet() {
        return MapMsgProc(4113, 0, 0);
    }

    public boolean handlePopupClick(int i3, int i10) {
        return false;
    }

    public void handleRightClick() {
        MapMsgProc(UIMsg.KEvent.V_WM_RBUTTONCLICK, 0, 0);
    }

    public void handleStreetscapeDoubleTouch(MotionEvent motionEvent) {
        float longitudeE6;
        float latitudeE6;
        SoftReference<MapViewInterface> softReference = this.f18679i;
        if (softReference == null || softReference.get() == null || this.f18679i.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        Projection projection = this.f18679i.get().getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = projection.fromPixels((this.f18691y / 2) + winRound.left, (this.f18692z / 2) + winRound.top);
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            longitudeE6 = CropImageView.DEFAULT_ASPECT_RATIO;
            latitudeE6 = 0.0f;
        }
        MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f18692z / 2) << 16) | (this.f18691y / 2), 0, 0, longitudeE6, latitudeE6, 0.0d, 0.0d);
    }

    public boolean handleTouchEvent(MotionEvent motionEvent) {
        if (!a()) {
            return false;
        }
        if (!this.f18651F) {
            this.f18671ad.a(motionEvent);
        }
        if (motionEvent.getPointerCount() == 2) {
            this.f18681m = true;
            f18644A = false;
            b();
            procGestureForLog(false, null);
        }
        if (motionEvent.getAction() != 2 && this.f18656K) {
            this.f18681m = true;
            b();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f18681m = true;
            a(motionEvent);
        } else if (action == 1) {
            f18644A = true;
            this.f18681m = true;
            handleTouchUp(motionEvent);
        } else {
            if (action != 2) {
                return false;
            }
            if (this.f18656K) {
                handleDoubleClickZoom(motionEvent);
            } else if (this.f18668Y) {
                handleTouchMove(motionEvent);
            }
        }
        if (this.mListeners != null) {
            for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                ak akVar = this.mListeners.get(i3);
                if (akVar != null) {
                    akVar.a(motionEvent);
                }
            }
        }
        return true;
    }

    public boolean handleTouchMove(MotionEvent motionEvent) {
        if (!f18644A || System.currentTimeMillis() - f18648U < 300) {
            return true;
        }
        if (this.mHasMapObjDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                        ak akVar = this.mListeners.get(i3);
                        if (akVar != null && geoPointFromPixels != null) {
                            akVar.d(geoPointFromPixels);
                        }
                    }
                }
            }
            return true;
        }
        float fAbs = Math.abs(motionEvent.getX() - f18645B);
        float fAbs2 = Math.abs(motionEvent.getY() - f18646C);
        double density = SysOSUtil.getInstance().getDensity();
        if (density > 1.5d) {
            density *= 1.5d;
        }
        float f10 = (float) density;
        if (f18647D && fAbs / f10 <= 3.0f && fAbs2 / f10 <= 3.0f) {
            return true;
        }
        f18647D = false;
        if (isCompass) {
            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.a());
        }
        procGestureForLog(true, new com.baidu.platform.comapi.basestruct.Point(fAbs, fAbs2));
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        float x8 = f18645B - motionEvent.getX();
        float y10 = f18646C - motionEvent.getY();
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x8), (int) (motionEvent.getRawY() + y10));
        if (x < 0) {
            x = 0;
        }
        if (y6 < 0) {
            y6 = 0;
        }
        if (this.mListeners != null) {
            com.baidu.mapsdkplatform.comapi.map.x mapStatusInner = getMapStatusInner();
            for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                ak akVar2 = this.mListeners.get(i10);
                if (akVar2 != null && akVar2.b(point2, point, mapStatusInner)) {
                    this.f18651F = false;
                    this.f18687s = true;
                    this.f18670ab = true;
                    return false;
                }
            }
        }
        if (this.f18681m) {
            getGestureMonitor().b();
            this.f18681m = false;
        }
        mapStatusChangeStart();
        MapMsgProc(3, 0, (y6 << 16) | x);
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.b(false, true));
        this.f18651F = false;
        this.f18687s = true;
        this.f18670ab = true;
        return false;
    }

    public boolean handleTouchSingleClick(MotionEvent motionEvent) {
        NaviMapViewListener naviMapViewListener;
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        d(x, y6);
        if (e(x, y6) || handlePopupClick(x, y6) || c(x, y6) || a(1, x, y6)) {
            return true;
        }
        if (this.f18650E && b(x, y6)) {
            return true;
        }
        if (isNaviMode() && (naviMapViewListener = this.j) != null) {
            naviMapViewListener.onAction(514, motionEvent);
        }
        if (getMapViewListener() == null) {
            return false;
        }
        getMapViewListener().onClickedBackground((int) motionEvent.getX(), (int) motionEvent.getY());
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9 A[SYNTHETIC] */
    public boolean handleTouchUp(MotionEvent motionEvent) {
        int i3;
        ak akVar;
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (x < 0) {
            x = 0;
        }
        if (y6 < 0) {
            y6 = 0;
        }
        if (this.mHasMapObjDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(x, y6);
                for (int i10 = 0; i10 < this.mListeners.size(); i10++) {
                    ak akVar2 = this.mListeners.get(i10);
                    if (akVar2 != null && geoPointFromPixels != null) {
                        akVar2.e(geoPointFromPixels);
                    }
                }
            }
            this.mHasMapObjDraging = false;
            return true;
        }
        if (f18644A) {
            MapMsgProc(5, 0, x | (y6 << 16));
        }
        if (!this.f18651F && getMapViewListener() != null) {
            getMapViewListener().onMapAnimationFinish();
        }
        if (!this.f18651F && isNaviMode() && getNaviMapViewListener() != null) {
            getNaviMapViewListener().onMapAnimationFinish();
        }
        boolean z10 = motionEvent.getEventTime() - this.aa < 300 && Math.abs(motionEvent.getX() - f18645B) < 10.0f && Math.abs(motionEvent.getY() - f18646C) < 10.0f;
        com.baidu.mapsdkplatform.comapi.map.x mapStatusInner = getMapStatusInner();
        if (!this.f18651F) {
            if (!z10) {
                float f10 = mapStatusInner.f18274a;
                if (f10 >= this.mMaxZoomLevel || f10 <= this.mMinZoomLevel) {
                    if (this.f18670ab) {
                        if (!this.f18664S && !this.f18665T && !this.mIsAnimating && this.mListeners != null) {
                            for (i3 = 0; i3 < this.mListeners.size(); i3++) {
                                akVar = this.mListeners.get(i3);
                                if (akVar != null) {
                                    akVar.c(mapStatusInner);
                                }
                            }
                            this.mIsMoving = false;
                        }
                    }
                } else if (!this.f18664S) {
                    while (i3 < this.mListeners.size()) {
                        akVar = this.mListeners.get(i3);
                        if (akVar != null) {
                            akVar.c(mapStatusInner);
                        }
                    }
                    this.mIsMoving = false;
                }
            } else if (this.f18670ab) {
                if (!this.f18664S) {
                    while (i3 < this.mListeners.size()) {
                        akVar = this.mListeners.get(i3);
                        if (akVar != null) {
                            akVar.c(mapStatusInner);
                        }
                    }
                    this.mIsMoving = false;
                }
            }
        }
        this.f18670ab = false;
        this.f18651F = false;
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.b(true, false));
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a.c());
        return true;
    }

    public boolean handleTrackballEvent(MotionEvent motionEvent) {
        int i3;
        if (!a()) {
            return false;
        }
        if (motionEvent.getAction() == 2) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (rawX > CropImageView.DEFAULT_ASPECT_RATIO) {
                i3 = 18;
            } else {
                i3 = rawX < CropImageView.DEFAULT_ASPECT_RATIO ? 16 : 0;
            }
            if (rawY > CropImageView.DEFAULT_ASPECT_RATIO) {
                i3 = 19;
            } else if (rawY < CropImageView.DEFAULT_ASPECT_RATIO) {
                i3 = 17;
            }
            if (i3 == 0) {
                return false;
            }
            MapMsgProc(1, i3, 0);
        }
        return true;
    }

    public boolean handleZoomTo(int i3) {
        if (i3 == 0) {
            MapMsgProc(4097, -1, 0);
        } else if (i3 == 1) {
            MapMsgProc(4096, -1, 0);
        }
        return false;
    }

    public boolean importMapTheme(int i3) {
        if (a()) {
            return this.f18690v.importMapTheme(i3);
        }
        return false;
    }

    public void initAppBaseMap() {
        if (f18649Z.size() == 0) {
            initBaseMap();
        } else {
            createByDuplicateAppBaseMap(f18649Z.get(0).GetId());
        }
    }

    public void initBaseMap() {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f18690v = appBaseMap;
        appBaseMap.Create();
        this.w = this.f18690v.GetId();
        List<AppBaseMap> list = f18649Z;
        if (list != null) {
            list.add(this.f18690v);
        }
    }

    public void initMapResources(Bundle bundle) {
        if (this.f18652G || bundle == null || this.f18690v == null) {
            return;
        }
        boolean z10 = SysOSUtil.getInstance().getDensityDPI() >= 180;
        this.nearlyRadius = (SysOSUtil.getInstance().getDensityDPI() * 25) / 240;
        String string = bundle.getString("modulePath");
        String string2 = bundle.getString("appSdcardPath");
        String string3 = bundle.getString("appCachePath");
        String string4 = bundle.getString("appSecondCachePath");
        String string5 = bundle.getString("engineErrorPath");
        int i3 = bundle.getInt("mapTmpMax");
        int i10 = bundle.getInt("domTmpMax");
        int i11 = bundle.getInt("itsTmpMax");
        int i12 = bundle.getInt("ssgTmpMax");
        String str = z10 ? "/h/" : "/l/";
        String strM = androidx.compose.foundation.text.o.m(string, "/cfg");
        String strM2 = androidx.compose.foundation.text.o.m(string2, "/vmp");
        String strM3 = androidx.compose.foundation.text.o.m(strM, "/a/");
        String strM4 = androidx.compose.foundation.text.o.m(strM, "/a/");
        String strM5 = androidx.compose.foundation.text.o.m(strM2, str);
        String strM6 = androidx.compose.foundation.text.o.m(strM2, str);
        String strM7 = androidx.compose.foundation.text.o.m(string3, "/tmp/");
        String strM8 = androidx.compose.foundation.text.o.m(string4, "/tmp/");
        Bundle bundle2 = new Bundle();
        bundle2.putString("cfgdataroot", strM3);
        bundle2.putString("vmpdataroot", strM5);
        bundle2.putString("tmpdataroot", strM7);
        bundle2.putString("tmpdatapast", strM8);
        bundle2.putString("importroot", strM6);
        bundle2.putString("stylerespath", strM4);
        if (string5 != null && string5.length() > 0) {
            bundle2.putString("engineerrorpath", string5);
        }
        if (this.f18691y <= 0 || this.f18692z <= 0) {
            this.f18691y = SysOSUtil.getInstance().getScreenWidth();
            this.f18692z = SysOSUtil.getInstance().getScreenWidth();
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("MapControl init screenWidth: " + this.f18691y + "; screenHeight: " + this.f18692z);
        }
        bundle2.putInt("cx", this.f18691y);
        bundle2.putInt("cy", this.f18692z);
        bundle2.putInt("ndpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putFloat("fdpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putInt("maptmpmax", i3);
        bundle2.putInt("domtmpmax", i10);
        bundle2.putInt("itstmpmax", i11);
        bundle2.putInt("ssgtmpmax", i12);
        bundle2.putInt("pathchange", 0);
        if (bundle.containsKey("maptheme")) {
            bundle2.putInt("maptheme", bundle.getInt("maptheme"));
        }
        if (bundle.containsKey("mapscene")) {
            bundle2.putInt("mapscene", bundle.getInt("mapscene"));
        }
        if (bundle.containsKey("fontsizelevel")) {
            bundle2.putInt("fontsizelevel", bundle.getInt("fontsizelevel"));
        }
        if (!com.baidu.platform.comapi.b.f()) {
            com.baidu.platform.comapi.b.e();
        }
        if (this.f18690v.initWithOptions(bundle2, false)) {
            this.f18690v.SetMapStatus(bundle);
            this.f18652G = true;
            return;
        }
        Log.e(k, "MapControl init fail!");
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("MapControl init fail");
        }
        HashMap map = new HashMap();
        map.put("E", "0");
        com.baidu.platform.comapi.a.h.a().a("B", "M", "0.2", map);
    }

    public boolean is3DGestureEnable() {
        return this.V;
    }

    public boolean isBaseIndoorMapMode() {
        if (a()) {
            return this.f18690v.IsBaseIndoorMapMode();
        }
        return false;
    }

    public boolean isCanTouchMove() {
        return this.f18668Y;
    }

    public boolean isDoubleClickZoom() {
        return this.f18655J;
    }

    public boolean isDuplicate() {
        return this.ac;
    }

    public boolean isEnableDMoveZoom() {
        return this.f18656K;
    }

    public boolean isEnableIndoor3D() {
        if (a()) {
            return this.f18690v.isEnableIndoor3D();
        }
        return true;
    }

    public boolean isEnableZoom() {
        return this.f18667X;
    }

    public boolean isEnlargeCenterWithDoubleClickEnabled() {
        return this.f18658M;
    }

    public boolean isFlingEnabled() {
        return this.f18682n;
    }

    public boolean isInFocusBarBorder(GeoPoint geoPoint, double d10) {
        return a() && geoPoint != null && this.f18690v.IsPointInFocusBarBorder(geoPoint.getLongitude(), geoPoint.getLatitude(), d10);
    }

    public boolean isInFocusIndoorBuilding(GeoPoint geoPoint) {
        return a() && geoPoint != null && this.f18690v.IsPointInFocusIDRBorder(geoPoint.getLongitude(), geoPoint.getLatitude());
    }

    public boolean isMapAnimationRunning() {
        if (a()) {
            return this.f18690v.isAnimationRunning();
        }
        return false;
    }

    public boolean isMovedMap() {
        return this.f18687s;
    }

    public boolean isNaviMode() {
        if (a()) {
            return this.f18690v.isNaviMode();
        }
        return false;
    }

    public boolean isOverlookGestureEnable() {
        return this.f18666W;
    }

    public boolean isPressedOnPopup(int i3, int i10) {
        return false;
    }

    public boolean isStreetArrowShown() {
        if (a()) {
            return this.f18690v.IsStreetArrowShown();
        }
        return false;
    }

    public boolean isStreetCustomMarkerShown() {
        if (a()) {
            return this.f18690v.IsStreetCustomMarkerShown();
        }
        return false;
    }

    public boolean isStreetPOIMarkerShown() {
        if (a()) {
            return this.f18690v.IsStreetPOIMarkerShown();
        }
        return false;
    }

    public boolean isStreetRoadClickable() {
        if (a()) {
            return this.f18690v.IsStreetRoadClickable();
        }
        return false;
    }

    public boolean isTwoTouchClickZoomEnabled() {
        return this.f18657L;
    }

    public void mapStatusChangeStart() {
        if (this.mIsMoving) {
            return;
        }
        this.mIsMoving = true;
        this.mIsAnimating = false;
        if (this.mListeners != null) {
            com.baidu.mapsdkplatform.comapi.map.x mapStatusInner = getMapStatusInner();
            for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                ak akVar = this.mListeners.get(i3);
                if (akVar != null) {
                    akVar.a(mapStatusInner);
                }
            }
        }
    }

    public void onPause() {
        if (a()) {
            this.f18690v.OnPause();
        }
    }

    public void onResume() {
        if (a()) {
            this.f18690v.OnResume();
        }
    }

    public void procGestureForLog(boolean z10, com.baidu.platform.comapi.basestruct.Point point) {
        if (!this.f18654I.f18706a) {
            MapStatus mapStatus = getMapStatus();
            a aVar = this.f18654I;
            aVar.f18706a = true;
            aVar.f18707b = mapStatus.level;
            aVar.c = new GeoPoint(mapStatus.centerPtX, mapStatus.centerPtY);
            this.f18654I.f18708d = new com.baidu.platform.comapi.basestruct.Point(0, 0);
        }
        if (z10) {
            int iAbs = Math.abs(point.getIntX());
            int iAbs2 = Math.abs(point.getIntY());
            com.baidu.platform.comapi.basestruct.Point point2 = this.f18654I.f18708d;
            point2.setIntX(point2.getIntX() + iAbs);
            com.baidu.platform.comapi.basestruct.Point point3 = this.f18654I.f18708d;
            point3.setIntY(point3.getIntY() + iAbs2);
        }
    }

    public void recycleMemory(RecycleMemoryLevel recycleMemoryLevel) {
        if (a()) {
            this.f18690v.recycleMemory(recycleMemoryLevel.getLevel());
        }
    }

    public void registMapViewListener(ak akVar) {
        List<ak> list;
        if (akVar == null || (list = this.mListeners) == null) {
            return;
        }
        list.add(akVar);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f18690v.removeOneOverlayItem(bundle);
    }

    public void removeStreetAllCustomMarker() {
        if (a()) {
            this.f18690v.RemoveStreetAllCustomMarker();
        }
    }

    public void removeStreetCustomMarker(String str) {
        if (a()) {
            this.f18690v.RemoveStreetCustomMaker(str);
        }
    }

    public void saveScreenToLocal(String str, int i3, int i10, int i11, int i12) {
        if (!a() || TextUtils.isEmpty(str)) {
            return;
        }
        String string = null;
        if (i11 != 0 && i12 != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", i3);
                jSONObject.put("y", i10);
                jSONObject.put("width", i11);
                jSONObject.put("height", i12);
                string = jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        this.f18690v.SaveScreenToLocal(str, string);
    }

    public void scrollBy(int i3, int i10) {
        if (i3 == 0 && i10 == 0) {
            return;
        }
        MapStatus.WinRound winRound = getMapStatus().winRound;
        a((this.f18691y / 2) + winRound.left + i3, (this.f18692z / 2) + winRound.top + i10);
    }

    public void set3DGestureEnable(boolean z10) {
        this.V = z10;
    }

    public void setActingTwoClickZoom(boolean z10) {
        this.f18665T = z10;
    }

    public void setAllStreetCustomMarkerVisibility(boolean z10) {
        if (a()) {
            this.f18690v.SetAllStreetCustomMarkerVisibility(z10);
        }
    }

    public void setCanTouchMove(boolean z10) {
        this.f18668Y = z10;
    }

    public void setCaptureMapListener(CaptureMapListener captureMapListener) {
        this.c = captureMapListener;
    }

    public void setDoubleClickZoom(boolean z10) {
        this.f18655J = z10;
    }

    public void setEnableIndoor3D(boolean z10) {
        if (a()) {
            this.f18690v.setEnableIndoor3D(z10);
        }
    }

    public void setEnableZoom(boolean z10) {
        this.f18667X = z10;
    }

    public void setEngineMsgListener(EngineMsgListener engineMsgListener) {
        this.f18677g = engineMsgListener;
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z10) {
        this.f18658M = z10;
    }

    public void setFlingEnable(boolean z10) {
        this.f18682n = z10;
    }

    public void setHideIndoorPopupListener(k kVar) {
        this.f18674d = kVar;
    }

    public void setInertialAnimation(boolean z10) {
        this.mIsInertialAnimation = z10;
        this.f18664S = z10;
        this.f18665T = z10;
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f18689u = latLng;
    }

    public boolean setLayerSceneMode(long j, MapSceneMode mapSceneMode) {
        if (a()) {
            return this.f18690v.SetLayerSceneMode(j, mapSceneMode.getMode());
        }
        return false;
    }

    public void setMapClickEnable(boolean z10) {
        this.f18650E = z10;
    }

    public int setMapControlMode(MapControlMode mapControlMode) {
        if (!a()) {
            return -1;
        }
        this.f18672ae = mapControlMode;
        return this.f18690v.SetMapControlMode(mapControlMode.f18696a);
    }

    public void setMapFirstFrameCallback(MapFirstFrameCallback mapFirstFrameCallback) {
        this.f18686r = mapFirstFrameCallback;
    }

    public void setMapRenderModeChangeListener(MapRenderModeChangeListener mapRenderModeChangeListener) {
        this.f18676f = mapRenderModeChangeListener;
    }

    public void setMapScene(int i3) {
        if (i3 == getMapScene()) {
            return;
        }
        this.f18683o = i3;
        if (a()) {
            this.f18690v.setMapScene(this.f18683o);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatus(MapStatus mapStatus, boolean z10) {
        if (!a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(ViewProps.LEFT, mapStatus.winRound.left);
        bundle.putInt(ViewProps.RIGHT, mapStatus.winRound.right);
        bundle.putInt(ViewProps.TOP, mapStatus.winRound.top);
        bundle.putInt(ViewProps.BOTTOM, mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animation", 0);
        bundle.putInt("animatime", 0);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z10 ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        this.f18690v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i3, boolean z10) {
        if (!a() || this.f18690v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(ViewProps.LEFT, mapStatus.winRound.left);
        bundle.putInt(ViewProps.RIGHT, mapStatus.winRound.right);
        bundle.putInt(ViewProps.TOP, mapStatus.winRound.top);
        bundle.putInt(ViewProps.BOTTOM, mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", i3);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z10 ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        this.f18690v.SetMapStatus(bundle);
    }

    public boolean setMapTheme(int i3, Bundle bundle) {
        if (!a()) {
            return false;
        }
        if (this.f18690v.getMapTheme() == i3) {
            return true;
        }
        this.f18684p = i3;
        return this.f18690v.setMapTheme(i3, bundle);
    }

    public boolean setMapThemeScene(int i3, int i10, Bundle bundle) {
        if (!a()) {
            return false;
        }
        if (this.f18690v.getMapTheme() == i3 && this.f18690v.getMapScene() == i10) {
            return true;
        }
        this.f18684p = i3;
        this.f18683o = i10;
        return this.f18690v.setMapThemeScene(i3, i10, bundle);
    }

    public void setMapViewInterface(MapViewInterface mapViewInterface) {
        this.f18679i = new SoftReference<>(mapViewInterface);
    }

    public void setMapViewListener(MapViewListener mapViewListener) {
        this.f18673b = mapViewListener;
    }

    public void setMapViewSurfaceListener(MapViewSurfaceListener mapViewSurfaceListener) {
        this.f18678h = mapViewSurfaceListener;
    }

    public void setMaxAndMinZoomLevel(float f10, float f11) {
        this.mMaxZoomLevel = f10;
        this.mMinZoomLevel = f11;
    }

    public void setNaviMapViewListener(NaviMapViewListener naviMapViewListener) {
        this.j = naviMapViewListener;
    }

    public void setNetStatus(int i3) {
        EngineMsgListener engineMsgListener = this.f18677g;
        if (engineMsgListener == null) {
            return;
        }
        if (i3 == 1) {
            engineMsgListener.onLongLinkConnect();
        } else if (i3 == 2 && this.f18669a != i3) {
            engineMsgListener.onLongLinkDisConnect();
        }
        this.f18669a = i3;
    }

    public void setOverlayMapCallBack(ae aeVar) {
        AppBaseMap appBaseMap;
        if (aeVar == null || (appBaseMap = this.f18690v) == null) {
            return;
        }
        appBaseMap.SetCallback(aeVar);
    }

    public void setOverlookGestureEnable(boolean z10) {
        this.f18666W = z10;
    }

    public void setPointGesturesCenter(Point point) {
        this.f18688t = point;
    }

    public void setRecommendPOIScene(RecommendPoiScene recommendPoiScene) {
        if (a()) {
            this.f18690v.setRecommendPOIScene(recommendPoiScene.value);
        }
    }

    public void setScreenSize(int i3, int i10) {
        this.f18691y = i3;
        this.f18692z = i10;
    }

    public void setStreetArrowClickListener(am amVar) {
        this.f18675e = amVar;
    }

    public void setStreetArrowShow(boolean z10) {
        if (a()) {
            this.f18690v.SetStreetArrowShow(z10);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z10) {
        if (a()) {
            this.f18690v.SetStreetMarkerClickable(str, z10);
        }
    }

    public void setStreetRoadClickable(boolean z10) {
        if (a()) {
            this.f18690v.SetStreetRoadClickable(z10);
        }
    }

    public void setStyleMode(MapStyleMode mapStyleMode) {
        if (a()) {
            this.f18690v.SetStyleMode(mapStyleMode.getMode());
        }
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z10, String str) {
        if (a()) {
            this.f18690v.SetTargetStreetCustomMarkerVisibility(z10, str);
        }
    }

    public void setTravelMode(boolean z10) {
        this.f18685q = z10;
    }

    public void setTwoTouchClickZoomEnabled(boolean z10) {
        this.f18657L = z10;
    }

    public void setUniversalFilter(String str) {
        if (a()) {
            this.f18690v.setUniversalFilter(str);
        }
    }

    public void showBaseIndoorMap(boolean z10) {
        if (a()) {
            this.f18690v.ShowBaseIndoorMap(z10);
        }
    }

    public void showStreetPOIMarker(boolean z10) {
        if (a()) {
            this.f18690v.ShowStreetPOIMarker(z10);
        }
    }

    public void showUniversalLayer(Bundle bundle) {
        if (a()) {
            this.f18690v.showUniversalLayer(bundle);
        }
    }

    public void startIndoorAnimation() {
        if (a()) {
            this.f18690v.StartIndoorAnimation();
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        if (a()) {
            return this.f18690v.SwitchBaseIndoorMapFloor(str, str2);
        }
        return false;
    }

    public void unInit() {
        AppBaseMap appBaseMap;
        d();
        Handler handler = this.x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x = null;
        }
        List<AppBaseMap> list = f18649Z;
        if (list != null) {
            list.remove(this.f18690v);
        }
        List<ak> list2 = this.mListeners;
        if (list2 != null) {
            list2.clear();
        }
        if (this.f18652G && (appBaseMap = this.f18690v) != null) {
            appBaseMap.Release();
            this.f18690v = null;
            this.f18652G = false;
        }
        if (this.f18676f != null) {
            this.f18676f = null;
        }
    }

    public void unInitForMultiTextureView() {
        AppBaseMap appBaseMap;
        if (!this.f18652G || (appBaseMap = this.f18690v) == null) {
            return;
        }
        appBaseMap.Release();
        this.f18690v = null;
        this.f18652G = false;
    }

    public void updateDrawFPS() {
        if (a()) {
            this.f18690v.updateDrawFPS();
        }
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f18690v.updateOneOverlayItem(bundle);
    }

    private boolean e(int i3, int i10) {
        JSONObject jSONObject;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList;
        String str9 = MapBundleKey.MapObjKey.OBJ_GEO;
        String str10 = MapBundleKey.MapObjKey.OBJ_SL_INDEX;
        String str11 = "in";
        String str12 = "rotation";
        String str13 = MapBundleKey.MapObjKey.OBJ_TYPE;
        String str14 = "z";
        String str15 = "y";
        String str16 = "x";
        String str17 = "ud";
        boolean zA = a();
        String str18 = MapBundleKey.MapObjKey.OBJ_DIS;
        if (!zA || getMapViewListener() == null) {
            return false;
        }
        int i12 = this.nearlyRadius;
        String str19 = MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID;
        String strGetNearlyObjID = this.f18690v.GetNearlyObjID(-1L, i3, i10, (int) (((double) i12) * getZoomUnitsInMeter()));
        if (strGetNearlyObjID == null) {
            return false;
        }
        new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(strGetNearlyObjID).getJSONArray("dataset");
            if (((JSONObject) jSONArray.get(0)).getInt(MapBundleKey.MapObjKey.OBJ_TYPE) != 7000) {
                return false;
            }
            ArrayList arrayList2 = new ArrayList();
            int i13 = 0;
            while (i13 < jSONArray.length()) {
                try {
                    jSONObject = (JSONObject) jSONArray.get(i13);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    i11 = i13;
                    str = str13;
                } else {
                    i11 = i13;
                    int i14 = jSONObject.getInt(str13);
                    str = str13;
                    if (i14 != 26) {
                        MapObj mapObj = new MapObj();
                        String str20 = "";
                        if (jSONObject.has(str17)) {
                            mapObj.strUid = jSONObject.getString(str17);
                        } else {
                            mapObj.strUid = "";
                        }
                        mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                        if (jSONObject.has(str11)) {
                            mapObj.nIndex = jSONObject.getInt(str11);
                        } else if (jSONObject.has(str10)) {
                            mapObj.nIndex = jSONObject.getInt(str10);
                        } else {
                            mapObj.nIndex = 0;
                        }
                        if (jSONObject.has(str9)) {
                            com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(str9));
                            mapObj.geoPt.setTo(pointComplexPtToPoint == null ? 0.0d : pointComplexPtToPoint.getIntX(), pointComplexPtToPoint == null ? 0.0d : pointComplexPtToPoint.getIntY());
                        } else {
                            str17 = str17;
                            str20 = "";
                            str9 = str9;
                            str10 = str10;
                            str11 = str11;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                            }
                        }
                        if (jSONObject.has("ts")) {
                            mapObj.sltime = jSONObject.getInt("ts");
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                            mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                        }
                        if (jSONObject.has("visible")) {
                            mapObj.slvisi = jSONObject.getInt("visible");
                        }
                        mapObj.nType = i14;
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                            mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                            mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                        }
                        str2 = str19;
                        if (jSONObject.has(str2)) {
                            mapObj.ssIndoorId = jSONObject.getString(str2);
                        }
                        str3 = str17;
                        if (jSONObject.has(str3)) {
                            mapObj.ssPoiUid = jSONObject.getString(str3);
                        }
                        str18 = str18;
                        if (jSONObject.has(str18)) {
                            mapObj.offset = jSONObject.getInt(str18);
                        }
                        str4 = str16;
                        if (jSONObject.has(str4)) {
                            mapObj.geoPt.setIntX(jSONObject.getInt(str4));
                            mapObj.streetArrowCenterX = jSONObject.getDouble(str4);
                        }
                        str5 = str15;
                        if (jSONObject.has(str5)) {
                            mapObj.geoPt.setIntY(jSONObject.getInt(str5));
                            mapObj.streetArrowCenterY = jSONObject.getDouble(str5);
                        }
                        str6 = str14;
                        if (jSONObject.has(str6)) {
                            mapObj.ssZ = jSONObject.getInt(str6);
                        }
                        str7 = str12;
                        if (jSONObject.has(str7)) {
                            mapObj.ssRotation = jSONObject.getDouble(str7);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                            mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                            mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                            mapObj.dynamicSrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                        } else {
                            mapObj.dynamicSrc = -1;
                        }
                        if (jSONObject.has("ad")) {
                            mapObj.f18711ad = jSONObject.getInt("ad");
                        } else {
                            mapObj.f18711ad = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                            mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                        } else {
                            mapObj.adstyle = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                            mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            str8 = str20;
                        } else {
                            str8 = str20;
                            mapObj.qid = str8;
                        }
                        if (jSONObject.has("puid")) {
                            mapObj.puid = jSONObject.getString("puid");
                        } else {
                            mapObj.puid = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                            mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                        } else {
                            mapObj.adLog = str8;
                        }
                        if (jSONObject.has("url")) {
                            mapObj.url = jSONObject.getString("url");
                        } else {
                            mapObj.url = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                            mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                        } else {
                            mapObj.level = -1;
                        }
                        arrayList = arrayList2;
                        arrayList.add(mapObj);
                    }
                    jSONArray = jSONArray;
                    str19 = str2;
                    str16 = str4;
                    str15 = str5;
                    str14 = str6;
                    str12 = str7;
                    str13 = str;
                    str11 = str11;
                    str9 = str9;
                    str10 = str10;
                    i13 = i11 + 1;
                    arrayList2 = arrayList;
                    str17 = str3;
                }
                str3 = str17;
                arrayList = arrayList2;
                str9 = str9;
                str10 = str10;
                str11 = str11;
                str7 = str12;
                str6 = str14;
                str5 = str15;
                str4 = str16;
                str2 = str19;
                jSONArray = jSONArray;
                str19 = str2;
                str16 = str4;
                str15 = str5;
                str14 = str6;
                str12 = str7;
                str13 = str;
                str11 = str11;
                str9 = str9;
                str10 = str10;
                i13 = i11 + 1;
                arrayList2 = arrayList;
                str17 = str3;
            }
            getMapViewListener().onClickedParticleEventMapObj(arrayList2);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    public int MapMsgProc(int i3, int i10, int i11, int i12, int i13, double d10, double d11, double d12, double d13) {
        if (a()) {
            return MapProc(this.w, i3, i10, i11, i12, i13, d10, d11, d12, d13);
        }
        return -1;
    }

    private boolean a() {
        return this.f18652G && this.f18690v != null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x019c A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bc A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c9 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e2 A[Catch: JSONException -> 0x0104, TRY_ENTER, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e9 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f9 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0200 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0208 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0211  */
    /* JADX WARN: Code duplicated, block: B:129:0x021c A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:131:0x022a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0233 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:134:0x023c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0245 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0251 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0283 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0294 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02a4 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b4 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02c4 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02d4 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:163:0x02e4 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02f6 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0306 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0316 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0324 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0332 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0342 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0352 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:187:0x036d A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0388 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0398 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:196:0x03a8 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03b8 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03c8 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03d3 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03dd A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03e6 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:210:0x03f0 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:211:0x03f9 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0403 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:215:0x040c A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0416 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:219:0x041f A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0429 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0432 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:226:0x043c A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0445 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:230:0x044f A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:233:0x045f A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0468 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0472 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:238:0x047b A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0485 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:243:0x048e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0499 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:248:0x04a2 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:251:0x04ac A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:252:0x04b5 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:255:0x04bf A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:256:0x04c8 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:259:0x04d2 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:262:0x04de A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:264:0x04ff A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0505  */
    /* JADX WARN: Code duplicated, block: B:270:0x0515  */
    /* JADX WARN: Code duplicated, block: B:272:0x051a  */
    /* JADX WARN: Code duplicated, block: B:375:0x0660 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:377:0x066e A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:421:0x06f2 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:423:0x06f8 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:445:0x0760 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:447:0x0766 A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:448:0x076f A[Catch: JSONException -> 0x0104, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:450:0x0775 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:378:0x0671, B:107:0x01bc, B:109:0x01c9, B:113:0x01da, B:116:0x01e2, B:118:0x01eb, B:120:0x01f9, B:127:0x0214, B:129:0x021c, B:136:0x024c, B:143:0x027b, B:145:0x0283, B:146:0x028c, B:148:0x0294, B:149:0x029c, B:151:0x02a4, B:152:0x02ac, B:154:0x02b4, B:155:0x02bc, B:157:0x02c4, B:158:0x02cc, B:160:0x02d4, B:161:0x02dc, B:163:0x02e4, B:164:0x02ec, B:166:0x02f6, B:167:0x02fe, B:169:0x0306, B:170:0x030e, B:172:0x0316, B:173:0x031e, B:175:0x0324, B:176:0x032a, B:178:0x0332, B:179:0x033a, B:181:0x0342, B:182:0x034a, B:184:0x0352, B:185:0x0365, B:187:0x036d, B:188:0x0380, B:190:0x0388, B:191:0x0390, B:193:0x0398, B:194:0x03a0, B:196:0x03a8, B:197:0x03b0, B:199:0x03b8, B:200:0x03c0, B:202:0x03c8, B:204:0x03d5, B:206:0x03dd, B:208:0x03e8, B:210:0x03f0, B:212:0x03fb, B:214:0x0403, B:216:0x040e, B:218:0x0416, B:220:0x0421, B:222:0x0429, B:224:0x0434, B:226:0x043c, B:228:0x0447, B:230:0x044f, B:231:0x0457, B:233:0x045f, B:235:0x046a, B:237:0x0472, B:239:0x047d, B:241:0x0485, B:245:0x0491, B:247:0x0499, B:249:0x04a4, B:251:0x04ac, B:253:0x04b7, B:255:0x04bf, B:257:0x04ca, B:259:0x04d2, B:262:0x04de, B:264:0x04ff, B:377:0x066e, B:308:0x0574, B:314:0x0586, B:327:0x05ac, B:329:0x05b2, B:416:0x06dd, B:418:0x06e4, B:420:0x06ea, B:421:0x06f2, B:423:0x06f8, B:424:0x0700, B:426:0x0706, B:427:0x070e, B:429:0x0714, B:430:0x071c, B:432:0x0722, B:433:0x072a, B:435:0x0730, B:436:0x0738, B:440:0x0742, B:441:0x074a, B:442:0x0752, B:444:0x0758, B:445:0x0760, B:447:0x0766, B:448:0x076f, B:450:0x0775, B:334:0x05c5, B:336:0x05cb, B:341:0x05db, B:342:0x05de, B:344:0x05e4, B:347:0x05f2, B:349:0x05f8, B:354:0x0609, B:358:0x0616, B:360:0x061c, B:366:0x0637, B:368:0x063f, B:370:0x0645, B:371:0x064d, B:374:0x065c, B:256:0x04c8, B:252:0x04b5, B:248:0x04a2, B:238:0x047b, B:234:0x0468, B:227:0x0445, B:223:0x0432, B:219:0x041f, B:215:0x040c, B:211:0x03f9, B:207:0x03e6, B:203:0x03d3, B:135:0x0245, B:132:0x0233, B:138:0x0251, B:140:0x025d, B:142:0x0265, B:121:0x0200, B:123:0x0208, B:117:0x01e9, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:454:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:458:0x0692 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x0671 A[SYNTHETIC] */
    private boolean b(int i3, int i10) {
        int intY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i11;
        int i12;
        ArrayList arrayList8;
        JSONObject jSONObject;
        int i13;
        MapObj mapObj;
        ItsMapObj itsMapObj;
        com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint;
        double intX;
        double intY2;
        JSONObject jSONObject2;
        NaviMapViewListener naviMapViewListener;
        NaviMapViewListener naviMapViewListener2;
        if (!a()) {
            return false;
        }
        if (getMapViewListener() == null && this.j == null) {
            return false;
        }
        int zoomUnitsInMeter = (int) (getZoomUnitsInMeter() * ((double) this.nearlyRadius));
        int intX2 = i3;
        com.baidu.platform.comapi.basestruct.Point pointOnTapInterception = (!isNaviMode() || (naviMapViewListener2 = this.j) == null) ? null : naviMapViewListener2.onTapInterception(new com.baidu.platform.comapi.basestruct.Point(intX2, i10));
        if (pointOnTapInterception != null) {
            intX2 = pointOnTapInterception.getIntX();
            intY = pointOnTapInterception.getIntY();
        } else {
            intY = i10;
        }
        int i14 = intX2;
        String strGetNearlyObjID = this.f18690v.GetNearlyObjID(-1L, i14, intY, zoomUnitsInMeter);
        if (strGetNearlyObjID == null) {
            return false;
        }
        if (isNaviMode() && (naviMapViewListener = this.j) != null && naviMapViewListener.onItemClick(strGetNearlyObjID, i14, intY)) {
            return true;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(strGetNearlyObjID);
            ArrayList arrayList9 = new ArrayList();
            if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_MCAR) && (jSONObject2 = jSONObject3.getJSONObject(MapBundleKey.MapObjKey.OBJ_MCAR)) != null) {
                ArrayList arrayList10 = new ArrayList();
                MapObj mapObj2 = new MapObj();
                mapObj2.routeType = MapBundleKey.MapObjKey.OBJ_MCAR;
                if (jSONObject2.has("id")) {
                    mapObj2.routeId = jSONObject2.getInt("id");
                }
                if (jSONObject2.has("status")) {
                    mapObj2.status = jSONObject2.getInt("status");
                }
                if (jSONObject2.has("in")) {
                    mapObj2.index = jSONObject2.getInt("in");
                }
                arrayList10.add(mapObj2);
                if (getMapViewListener() != null) {
                    getMapViewListener().onClickedRouteObj(arrayList10);
                }
                return true;
            }
            JSONArray jSONArray = jSONObject3.getJSONArray("dataset");
            int i15 = ((JSONObject) jSONArray.get(0)).getInt(MapBundleKey.MapObjKey.OBJ_TYPE);
            try {
                if (i15 != 22) {
                    if (i15 == 3 || i15 == 13 || i15 == 14 || i15 == 16 || i15 == 15 || i15 == 4 || i15 == 103 || i15 == 25 || i15 == 31 || i15 == 104 || i15 == 5000 || i15 == 6018 || i15 == 6019) {
                        arrayList = new ArrayList();
                        arrayList2 = null;
                        arrayList4 = null;
                        arrayList6 = null;
                        arrayList7 = null;
                        arrayList5 = null;
                    } else {
                        if (i15 == 8 || i15 == 1 || i15 == 2) {
                            arrayList3 = new ArrayList();
                        } else if (i15 == 6) {
                            arrayList6 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList7 = null;
                            arrayList5 = null;
                        } else if (i15 == 24) {
                            arrayList7 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList5 = null;
                        } else if (i15 == 1239) {
                            arrayList3 = new ArrayList();
                        } else if (i15 == 7000) {
                            arrayList5 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList7 = null;
                        } else {
                            arrayList2 = null;
                        }
                        arrayList4 = arrayList3;
                        arrayList2 = null;
                        arrayList = null;
                        arrayList6 = null;
                        arrayList7 = null;
                        arrayList5 = null;
                    }
                    i11 = -1;
                    i12 = 0;
                    while (true) {
                        if (i12 < jSONArray.length()) {
                            jSONObject = (JSONObject) jSONArray.get(i12);
                            i13 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                            if (i13 == 26) {
                                jSONArray = jSONArray;
                                i15 = i15;
                                arrayList8 = arrayList2;
                                arrayList = arrayList;
                                arrayList4 = arrayList4;
                                arrayList6 = arrayList6;
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                            } else {
                                mapObj = new MapObj();
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                    mapObj.layer_id = (int) jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                                } else {
                                    mapObj.layer_id = 0;
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.strUid = jSONObject.getString("ud");
                                } else {
                                    mapObj.strUid = "";
                                }
                                mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                                if (jSONObject.has("in")) {
                                    mapObj.nIndex = jSONObject.getInt("in");
                                } else if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_INDEX)) {
                                    mapObj.nIndex = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX);
                                } else {
                                    mapObj.nIndex = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO)) {
                                    pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(MapBundleKey.MapObjKey.OBJ_GEO));
                                    com.baidu.platform.comapi.basestruct.Point point = mapObj.geoPt;
                                    if (pointComplexPtToPoint == null) {
                                        intX = 0.0d;
                                    } else {
                                        intX = pointComplexPtToPoint.getIntX();
                                    }
                                    if (pointComplexPtToPoint == null) {
                                        intY2 = 0.0d;
                                    } else {
                                        intY2 = pointComplexPtToPoint.getIntY();
                                    }
                                    point.setTo(intX, intY2);
                                } else {
                                    jSONArray = jSONArray;
                                    arrayList2 = arrayList2;
                                    if (!jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                        mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                        mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                        mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                        mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                        mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                    }
                                    if (jSONObject.has("ts")) {
                                        mapObj.sltime = jSONObject.getInt("ts");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                        mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                    }
                                    if (jSONObject.has("visible")) {
                                        mapObj.slvisi = jSONObject.getInt("visible");
                                    }
                                    mapObj.nType = i13;
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                        mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                        mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                        mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                    }
                                    if (jSONObject.has("ud")) {
                                        mapObj.ssPoiUid = jSONObject.getString("ud");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                        mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                        mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                    }
                                    if (jSONObject.has("x")) {
                                        mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                        mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                    }
                                    if (jSONObject.has("y")) {
                                        mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                        mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                    }
                                    if (jSONObject.has("z")) {
                                        mapObj.ssZ = jSONObject.getInt("z");
                                    }
                                    if (jSONObject.has("rotation")) {
                                        mapObj.ssRotation = jSONObject.getDouble("rotation");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                        mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                        mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                        int i16 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                        mapObj.dynamicSrc = i16;
                                        i11 = i16;
                                    } else {
                                        mapObj.dynamicSrc = -1;
                                    }
                                    if (jSONObject.has("ad")) {
                                        mapObj.f18711ad = jSONObject.getInt("ad");
                                    } else {
                                        mapObj.f18711ad = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                        mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                    } else {
                                        mapObj.adstyle = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                        mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                    } else {
                                        mapObj.qid = "";
                                    }
                                    if (jSONObject.has("puid")) {
                                        mapObj.puid = jSONObject.getString("puid");
                                    } else {
                                        mapObj.puid = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                        mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                    } else {
                                        mapObj.dysrc = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                        mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                    } else {
                                        mapObj.dystge = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                        mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                        mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                    } else {
                                        mapObj.adLog = "";
                                    }
                                    if (jSONObject.has("url")) {
                                        mapObj.url = jSONObject.getString("url");
                                    } else {
                                        mapObj.url = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                        mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                    } else {
                                        try {
                                            mapObj.style_id = 0;
                                        } catch (JSONException unused) {
                                            return false;
                                        }
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                        mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                    } else {
                                        mapObj.level = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                        mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                    } else {
                                        mapObj.clickAction = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                        mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                    } else {
                                        mapObj.exJson = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                        mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                    }
                                    if (i15 == 22) {
                                        itsMapObj = new ItsMapObj();
                                        itsMapObj.baseMapObj = mapObj;
                                        itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                        itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                        itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                        if (arrayList2 != null) {
                                            arrayList8 = arrayList2;
                                            arrayList8.add(itsMapObj);
                                        } else {
                                            arrayList8 = arrayList2;
                                        }
                                        arrayList6 = arrayList6;
                                    } else {
                                        arrayList8 = arrayList2;
                                        if (i15 == 3 && i15 != 13 && i15 != 14 && i15 != 16 && i15 != 15 && i15 != 4 && i15 != 103 && i15 != 25 && i15 != 31 && i15 != 104 && i15 != 5000 && i15 != 6018 && i15 != 6019) {
                                            if (i15 == 8 || i15 == 1 || i15 == 2) {
                                                arrayList4 = arrayList4;
                                                arrayList6 = arrayList6;
                                                arrayList7 = arrayList7;
                                                arrayList5 = arrayList5;
                                                arrayList9 = arrayList9;
                                                if (arrayList4 != null) {
                                                    arrayList4.add(mapObj);
                                                }
                                            } else {
                                                if (i15 == 6) {
                                                    arrayList6 = arrayList6;
                                                    if (arrayList6 != null) {
                                                        arrayList6.add(mapObj);
                                                    }
                                                } else {
                                                    arrayList6 = arrayList6;
                                                    if (i15 == 24) {
                                                        arrayList7 = arrayList7;
                                                        if (arrayList7 != null) {
                                                            arrayList7.add(mapObj);
                                                        }
                                                        arrayList = arrayList;
                                                        arrayList4 = arrayList4;
                                                        arrayList5 = arrayList5;
                                                    } else {
                                                        arrayList7 = arrayList7;
                                                        if (i15 == 1234 || i15 == 1236 || i15 == 2000 || i15 == 2001) {
                                                            arrayList4 = arrayList4;
                                                            arrayList9 = arrayList9;
                                                            getMapViewListener().onClickedStreetIndoorPoi(mapObj);
                                                        } else {
                                                            if (i15 != 1235) {
                                                                if (i15 == 2002) {
                                                                    if (getMapViewListener() != null) {
                                                                        getMapViewListener().onClickStreetSurface(mapObj);
                                                                    }
                                                                } else if (i15 == 1239) {
                                                                    arrayList4 = arrayList4;
                                                                    if (arrayList4 != null) {
                                                                        arrayList4.add(mapObj);
                                                                    }
                                                                    if (getMapViewListener() != null) {
                                                                        getMapViewListener().onClickedRouteLabelObj(arrayList4);
                                                                    }
                                                                } else {
                                                                    arrayList4 = arrayList4;
                                                                    if (i15 != 6000) {
                                                                        if (i15 == 7000) {
                                                                            arrayList5 = arrayList5;
                                                                            if (arrayList5 != null) {
                                                                                arrayList5.add(mapObj);
                                                                            }
                                                                        } else {
                                                                            arrayList5 = arrayList5;
                                                                            if (i15 == 6002) {
                                                                                if (getMapViewListener() != null) {
                                                                                    getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj, jSONObject.optBoolean("bchecked"));
                                                                                }
                                                                            } else if (i15 != 90909 && i15 != 90910) {
                                                                                arrayList9 = arrayList9;
                                                                                arrayList9.add(mapObj);
                                                                            } else {
                                                                                arrayList9 = arrayList9;
                                                                                if (getMapViewListener() != null) {
                                                                                    getMapViewListener().onClickSdkMapObj(i15, jSONObject);
                                                                                }
                                                                            }
                                                                        }
                                                                        arrayList = arrayList;
                                                                    } else if (getMapViewListener() != null) {
                                                                        getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj, true);
                                                                    }
                                                                }
                                                                arrayList9 = arrayList9;
                                                            } else if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickStreetArrow(mapObj);
                                                            }
                                                            arrayList4 = arrayList4;
                                                            arrayList9 = arrayList9;
                                                        }
                                                    }
                                                }
                                                arrayList9 = arrayList9;
                                            }
                                            arrayList = arrayList;
                                        } else if (arrayList != 0) {
                                            arrayList.add(mapObj);
                                        }
                                    }
                                    arrayList7 = arrayList7;
                                    arrayList5 = arrayList5;
                                    arrayList9 = arrayList9;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                    mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                    mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                }
                                if (jSONObject.has("ts")) {
                                    mapObj.sltime = jSONObject.getInt("ts");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                }
                                if (jSONObject.has("visible")) {
                                    mapObj.slvisi = jSONObject.getInt("visible");
                                }
                                mapObj.nType = i13;
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.ssPoiUid = jSONObject.getString("ud");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                }
                                if (jSONObject.has("x")) {
                                    mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                    mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                }
                                if (jSONObject.has("y")) {
                                    mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                    mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                }
                                if (jSONObject.has("z")) {
                                    mapObj.ssZ = jSONObject.getInt("z");
                                }
                                if (jSONObject.has("rotation")) {
                                    mapObj.ssRotation = jSONObject.getDouble("rotation");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                    mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                    int i17 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                    mapObj.dynamicSrc = i17;
                                    i11 = i17;
                                } else {
                                    mapObj.dynamicSrc = -1;
                                }
                                if (jSONObject.has("ad")) {
                                    mapObj.f18711ad = jSONObject.getInt("ad");
                                } else {
                                    mapObj.f18711ad = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                } else {
                                    mapObj.adstyle = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                } else {
                                    mapObj.qid = "";
                                }
                                if (jSONObject.has("puid")) {
                                    mapObj.puid = jSONObject.getString("puid");
                                } else {
                                    mapObj.puid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                } else {
                                    mapObj.dysrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                } else {
                                    mapObj.dystge = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                } else {
                                    mapObj.adLog = "";
                                }
                                if (jSONObject.has("url")) {
                                    mapObj.url = jSONObject.getString("url");
                                } else {
                                    mapObj.url = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                    mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                } else {
                                    mapObj.style_id = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                    mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                } else {
                                    mapObj.level = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                } else {
                                    mapObj.clickAction = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                } else {
                                    mapObj.exJson = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                }
                                if (i15 == 22) {
                                    itsMapObj = new ItsMapObj();
                                    itsMapObj.baseMapObj = mapObj;
                                    itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                    itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                    itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                    if (arrayList2 != null) {
                                        arrayList8 = arrayList2;
                                        arrayList8.add(itsMapObj);
                                    } else {
                                        arrayList8 = arrayList2;
                                    }
                                    arrayList6 = arrayList6;
                                } else {
                                    arrayList8 = arrayList2;
                                    if (i15 == 3) {
                                        if (arrayList != 0) {
                                            arrayList.add(mapObj);
                                        }
                                    } else if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                }
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                            }
                            i12++;
                            arrayList7 = arrayList7;
                            arrayList = arrayList;
                            arrayList4 = arrayList4;
                            arrayList5 = arrayList5;
                            arrayList6 = arrayList6;
                            i15 = i15;
                            arrayList2 = arrayList8;
                            jSONArray = jSONArray;
                        } else {
                            i15 = i15;
                            arrayList8 = arrayList2;
                            arrayList4 = arrayList4;
                            arrayList6 = arrayList6;
                        }
                        ArrayList arrayList11 = arrayList;
                        int i18 = i11;
                        if (i15 != 1 || i15 == 2) {
                            if (getMapViewListener() != null) {
                                getMapViewListener().onClickedRouteObj(arrayList4);
                            }
                        } else if (i15 == 3 || i15 == 4) {
                            if (getMapViewListener() != null) {
                                getMapViewListener().onClickedPoiObj(arrayList11);
                            }
                        } else if (i15 != 6) {
                            if (i15 != 8) {
                                if (i15 == 25 || i15 == 31) {
                                    if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedPoiObj(arrayList11);
                                    }
                                } else if (i15 != 5000) {
                                    if (i15 != 7000) {
                                        if (i15 != 22) {
                                            if (i15 != 23) {
                                                if (i15 == 103 || i15 == 104) {
                                                    if (getMapViewListener() != null) {
                                                        getMapViewListener().onClickedPoiObj(arrayList11);
                                                    }
                                                } else if (i15 != 6018 && i15 != 6019) {
                                                    if (i15 == 6060 || i15 == 6061) {
                                                        if (getMapViewListener() != null) {
                                                            getMapViewListener().onClickedMapObj(arrayList9);
                                                        }
                                                    } else {
                                                        switch (i15) {
                                                            case 13:
                                                            case 14:
                                                            case 15:
                                                            case 16:
                                                                if (getMapViewListener() != null) {
                                                                    getMapViewListener().onClickedPoiObj(arrayList11);
                                                                }
                                                                break;
                                                            case 17:
                                                            case 18:
                                                            case 19:
                                                                if (getMapViewListener() != null) {
                                                                    getMapViewListener().onClickedMapObj(arrayList9);
                                                                }
                                                                break;
                                                            case 20:
                                                                if (getMapViewListener() != null) {
                                                                    getMapViewListener().onClickedStreetPopup(strGetNearlyObjID);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                } else if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedUniversalLayerPoiEventMapObj(arrayList11);
                                                }
                                            } else if (getMapViewListener() != null) {
                                                getMapViewListener().onClickedMapObj(arrayList9);
                                            }
                                        } else if (getMapViewListener() != null) {
                                            getMapViewListener().onClickedItsMapObj(arrayList8);
                                        }
                                    } else if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedParticleEventMapObj(arrayList5);
                                    }
                                } else if (getMapViewListener() != null) {
                                    if (i18 == 27) {
                                        getMapViewListener().onClickPolymericMapObj(arrayList11);
                                    } else {
                                        getMapViewListener().onClickedPoiObj(arrayList11);
                                    }
                                }
                            } else if (getMapViewListener() != null) {
                                getMapViewListener().onClickedRouteObj(arrayList4);
                            }
                        } else if (getMapViewListener() != null) {
                            getMapViewListener().onClickedMapObj(arrayList6);
                        }
                        return true;
                    }
                }
                arrayList2 = new ArrayList();
                arrayList = null;
                arrayList4 = null;
                arrayList6 = null;
                arrayList7 = null;
                arrayList5 = null;
                i11 = -1;
                i12 = 0;
                while (true) {
                    if (i12 < jSONArray.length()) {
                        jSONObject = (JSONObject) jSONArray.get(i12);
                        i13 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                        if (i13 == 26) {
                            jSONArray = jSONArray;
                            i15 = i15;
                            arrayList8 = arrayList2;
                            arrayList = arrayList;
                            arrayList4 = arrayList4;
                            arrayList6 = arrayList6;
                            arrayList7 = arrayList7;
                            arrayList5 = arrayList5;
                        } else {
                            mapObj = new MapObj();
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                mapObj.layer_id = (int) jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                            } else {
                                mapObj.layer_id = 0;
                            }
                            if (jSONObject.has("ud")) {
                                mapObj.strUid = jSONObject.getString("ud");
                            } else {
                                mapObj.strUid = "";
                            }
                            mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                            if (jSONObject.has("in")) {
                                mapObj.nIndex = jSONObject.getInt("in");
                            } else if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_INDEX)) {
                                mapObj.nIndex = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX);
                            } else {
                                mapObj.nIndex = 0;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO)) {
                                pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(MapBundleKey.MapObjKey.OBJ_GEO));
                                com.baidu.platform.comapi.basestruct.Point point2 = mapObj.geoPt;
                                if (pointComplexPtToPoint == null) {
                                    intX = 0.0d;
                                } else {
                                    intX = pointComplexPtToPoint.getIntX();
                                }
                                if (pointComplexPtToPoint == null) {
                                    intY2 = 0.0d;
                                } else {
                                    intY2 = pointComplexPtToPoint.getIntY();
                                }
                                point2.setTo(intX, intY2);
                            } else {
                                jSONArray = jSONArray;
                                arrayList2 = arrayList2;
                                if (!jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX)) {
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                    mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                    mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                }
                                if (jSONObject.has("ts")) {
                                    mapObj.sltime = jSONObject.getInt("ts");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                }
                                if (jSONObject.has("visible")) {
                                    mapObj.slvisi = jSONObject.getInt("visible");
                                }
                                mapObj.nType = i13;
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.ssPoiUid = jSONObject.getString("ud");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                }
                                if (jSONObject.has("x")) {
                                    mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                    mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                }
                                if (jSONObject.has("y")) {
                                    mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                    mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                }
                                if (jSONObject.has("z")) {
                                    mapObj.ssZ = jSONObject.getInt("z");
                                }
                                if (jSONObject.has("rotation")) {
                                    mapObj.ssRotation = jSONObject.getDouble("rotation");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                    mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                    int i19 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                    mapObj.dynamicSrc = i19;
                                    i11 = i19;
                                } else {
                                    mapObj.dynamicSrc = -1;
                                }
                                if (jSONObject.has("ad")) {
                                    mapObj.f18711ad = jSONObject.getInt("ad");
                                } else {
                                    mapObj.f18711ad = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                } else {
                                    mapObj.adstyle = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                } else {
                                    mapObj.qid = "";
                                }
                                if (jSONObject.has("puid")) {
                                    mapObj.puid = jSONObject.getString("puid");
                                } else {
                                    mapObj.puid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                } else {
                                    mapObj.dysrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                } else {
                                    mapObj.dystge = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                } else {
                                    mapObj.adLog = "";
                                }
                                if (jSONObject.has("url")) {
                                    mapObj.url = jSONObject.getString("url");
                                } else {
                                    mapObj.url = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                    mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                } else {
                                    mapObj.style_id = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                    mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                } else {
                                    mapObj.level = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                } else {
                                    mapObj.clickAction = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                } else {
                                    mapObj.exJson = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                }
                                if (i15 == 22) {
                                    itsMapObj = new ItsMapObj();
                                    itsMapObj.baseMapObj = mapObj;
                                    itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                    itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                    itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                    if (arrayList2 != null) {
                                        arrayList8 = arrayList2;
                                        arrayList8.add(itsMapObj);
                                    } else {
                                        arrayList8 = arrayList2;
                                    }
                                    arrayList6 = arrayList6;
                                } else {
                                    arrayList8 = arrayList2;
                                    if (i15 == 3) {
                                        if (arrayList != 0) {
                                            arrayList.add(mapObj);
                                        }
                                    } else if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                }
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                            }
                            if (jSONObject.has("ts")) {
                                mapObj.sltime = jSONObject.getInt("ts");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                            }
                            if (jSONObject.has("visible")) {
                                mapObj.slvisi = jSONObject.getInt("visible");
                            }
                            mapObj.nType = i13;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                            }
                            if (jSONObject.has("ud")) {
                                mapObj.ssPoiUid = jSONObject.getString("ud");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                            }
                            if (jSONObject.has("x")) {
                                mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                            }
                            if (jSONObject.has("y")) {
                                mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                            }
                            if (jSONObject.has("z")) {
                                mapObj.ssZ = jSONObject.getInt("z");
                            }
                            if (jSONObject.has("rotation")) {
                                mapObj.ssRotation = jSONObject.getDouble("rotation");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                int i110 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                mapObj.dynamicSrc = i110;
                                i11 = i110;
                            } else {
                                mapObj.dynamicSrc = -1;
                            }
                            if (jSONObject.has("ad")) {
                                mapObj.f18711ad = jSONObject.getInt("ad");
                            } else {
                                mapObj.f18711ad = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                            } else {
                                mapObj.adstyle = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            } else {
                                mapObj.qid = "";
                            }
                            if (jSONObject.has("puid")) {
                                mapObj.puid = jSONObject.getString("puid");
                            } else {
                                mapObj.puid = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                            } else {
                                mapObj.dysrc = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                            } else {
                                mapObj.dystge = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                            } else {
                                mapObj.adLog = "";
                            }
                            if (jSONObject.has("url")) {
                                mapObj.url = jSONObject.getString("url");
                            } else {
                                mapObj.url = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                            } else {
                                mapObj.style_id = 0;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                            } else {
                                mapObj.level = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                            } else {
                                mapObj.clickAction = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                            } else {
                                mapObj.exJson = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                            }
                            if (i15 == 22) {
                                itsMapObj = new ItsMapObj();
                                itsMapObj.baseMapObj = mapObj;
                                itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                if (arrayList2 != null) {
                                    arrayList8 = arrayList2;
                                    arrayList8.add(itsMapObj);
                                } else {
                                    arrayList8 = arrayList2;
                                }
                                arrayList6 = arrayList6;
                            } else {
                                arrayList8 = arrayList2;
                                if (i15 == 3) {
                                    if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                } else if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                            }
                            arrayList7 = arrayList7;
                            arrayList5 = arrayList5;
                            arrayList9 = arrayList9;
                        }
                        i12++;
                        arrayList7 = arrayList7;
                        arrayList = arrayList;
                        arrayList4 = arrayList4;
                        arrayList5 = arrayList5;
                        arrayList6 = arrayList6;
                        i15 = i15;
                        arrayList2 = arrayList8;
                        jSONArray = jSONArray;
                    } else {
                        i15 = i15;
                        arrayList8 = arrayList2;
                        arrayList4 = arrayList4;
                        arrayList6 = arrayList6;
                    }
                    ArrayList arrayList12 = arrayList;
                    int i111 = i11;
                    if (i15 != 1) {
                        if (getMapViewListener() != null) {
                            getMapViewListener().onClickedRouteObj(arrayList4);
                        }
                    } else if (getMapViewListener() != null) {
                        getMapViewListener().onClickedRouteObj(arrayList4);
                    }
                    return true;
                }
            } catch (JSONException unused2) {
                return false;
            }
        } catch (JSONException unused3) {
            return false;
        }
    }

    private boolean c(int i3, int i10) {
        SoftReference<MapViewInterface> softReference = this.f18679i;
        if (softReference != null && softReference.get() != null) {
            int zoomUnitsInMeter = (int) (getZoomUnitsInMeter() * ((double) this.nearlyRadius));
            MapViewInterface mapViewInterface = this.f18679i.get();
            for (int size = mapViewInterface.getBmlayers().size() - 1; size >= 0; size--) {
                if (mapViewInterface.getBmlayers().get(size).a(i3, i10, zoomUnitsInMeter)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(int i3, int i10) {
        JSONException jSONException;
        JSONObject jSONObject;
        int i11 = 0;
        if (!a()) {
            return false;
        }
        String strGetNearlyObjID = this.f18690v.GetNearlyObjID(-1L, i3, i10, this.nearlyRadius);
        if (strGetNearlyObjID != null && !strGetNearlyObjID.equals("")) {
            JSONObject jSONObject2 = null;
            try {
                jSONObject = new JSONObject(strGetNearlyObjID);
                try {
                    jSONObject.put("px", i3);
                    jSONObject.put("py", i10);
                } catch (JSONException e10) {
                    jSONException = e10;
                    jSONObject2 = jSONObject;
                    jSONException.printStackTrace();
                    jSONObject = jSONObject2;
                }
            } catch (JSONException e11) {
                jSONException = e11;
            }
            if (this.mListeners == null) {
                return true;
            }
            while (i11 < this.mListeners.size()) {
                ak akVar = this.mListeners.get(i11);
                if (jSONObject != null && akVar != null) {
                    akVar.a(jSONObject.toString());
                }
                i11++;
            }
            return true;
        }
        if (this.mListeners == null) {
            return true;
        }
        if (getMapView() == null || getMapView().getProjection() == null) {
            return false;
        }
        GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(i3, i10);
        while (i11 < this.mListeners.size()) {
            ak akVar2 = this.mListeners.get(i11);
            if (akVar2 != null) {
                akVar2.a(geoPointFromPixels);
            }
            i11++;
        }
        return true;
    }

    public void a(int i3, int i10) {
        if (a()) {
            this.f18690v.MoveToScrPoint(i3, i10);
        }
    }

    private void a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        f18645B = x;
        f18646C = y6;
        MapMsgProc(4, 0, x | (y6 << 16));
        f18647D = true;
        this.aa = motionEvent.getDownTime();
    }

    private void c() {
        MessageProxy.registerMessageHandler(4000, this.x);
        MessageProxy.registerMessageHandler(519, this.x);
        MessageProxy.registerMessageHandler(39, this.x);
        MessageProxy.registerMessageHandler(512, this.x);
        MessageProxy.registerMessageHandler(65297, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.x);
        MessageProxy.registerMessageHandler(50, this.x);
        MessageProxy.registerMessageHandler(51, this.x);
        MessageProxy.registerMessageHandler(65301, this.x);
        MessageProxy.registerMessageHandler(41, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.x);
    }

    public void saveScreenToLocal(String str) {
        saveScreenToLocal(str, 0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    private boolean a(int i3, int i10, int i11) {
        int i12;
        int i13;
        long j;
        int i14;
        GeoPoint geoPointFromPixels;
        boolean z10;
        int iOptInt;
        int i15;
        String strGetNearlyObjID;
        boolean z11 = false;
        if (!a()) {
            return false;
        }
        SoftReference<MapViewInterface> softReference = this.f18679i;
        if (softReference != null && softReference.get() != null) {
            MapViewInterface mapViewInterface = this.f18679i.get();
            long j2 = 0;
            try {
                int size = mapViewInterface.getOverlays().size() - 1;
                while (true) {
                    if (size < 0) {
                        j = j2;
                        z10 = false;
                        iOptInt = -1;
                        i15 = -1;
                        break;
                    }
                    Overlay overlay = mapViewInterface.getOverlays().get(size);
                    if (overlay.mType == 27) {
                        j = overlay.mLayerID;
                        try {
                            int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
                            AppBaseMap appBaseMap = this.f18690v;
                            if (appBaseMap == null || (strGetNearlyObjID = appBaseMap.GetNearlyObjID(j, i10, i11, zoomUnitsInMeter)) == null || strGetNearlyObjID.equals("")) {
                                j2 = j;
                            } else {
                                JSONObject jSONObject = (JSONObject) new JSONObject(strGetNearlyObjID).getJSONArray("dataset").get(0);
                                i15 = jSONObject.getInt("itemindex");
                                try {
                                    iOptInt = jSONObject.optInt("clickindex", -1);
                                    z10 = true;
                                    break;
                                } catch (JSONException unused) {
                                    i12 = i15;
                                    j2 = j;
                                    i13 = -1;
                                    j = j2;
                                    i14 = i12;
                                }
                            }
                        } catch (JSONException unused2) {
                            i12 = -1;
                        }
                        j2 = j;
                        i13 = -1;
                        j = j2;
                        i14 = i12;
                        if (i3 == 1 && getMapViewListener() != null && getMapView() != null && getMapView().getProjection() != null) {
                            geoPointFromPixels = mapViewInterface.getProjection().fromPixels(i10, i11);
                            if (i13 != -1) {
                                getMapViewListener().onClickedItem(i14, i13, geoPointFromPixels, j);
                            } else {
                                getMapViewListener().onClickedItem(i14, geoPointFromPixels, j);
                            }
                        }
                    }
                    size--;
                }
                i13 = iOptInt;
                z11 = z10;
                i14 = i15;
            } catch (JSONException unused3) {
                i12 = -1;
            }
            if (i3 == 1) {
                geoPointFromPixels = mapViewInterface.getProjection().fromPixels(i10, i11);
                if (i13 != -1) {
                    getMapViewListener().onClickedItem(i14, i13, geoPointFromPixels, j);
                } else {
                    getMapViewListener().onClickedItem(i14, geoPointFromPixels, j);
                }
            }
        }
        return z11;
    }

    private void d() {
        MessageProxy.unRegisterMessageHandler(4000, this.x);
        MessageProxy.unRegisterMessageHandler(519, this.x);
        MessageProxy.unRegisterMessageHandler(39, this.x);
        MessageProxy.unRegisterMessageHandler(512, this.x);
        MessageProxy.unRegisterMessageHandler(65297, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.x);
        MessageProxy.unRegisterMessageHandler(50, this.x);
        MessageProxy.unRegisterMessageHandler(51, this.x);
        MessageProxy.unRegisterMessageHandler(65301, this.x);
        MessageProxy.unRegisterMessageHandler(41, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.x);
    }

    public void setMapStatus(Bundle bundle) {
        if (a()) {
            this.f18690v.SetMapStatus(bundle);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatus(MapStatus mapStatus) {
        if (!a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(ViewProps.LEFT, mapStatus.winRound.left);
        bundle.putInt(ViewProps.RIGHT, mapStatus.winRound.right);
        bundle.putInt(ViewProps.TOP, mapStatus.winRound.top);
        bundle.putInt(ViewProps.BOTTOM, mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animatime", mapStatus.animationTime);
        bundle.putInt("animation", mapStatus.hasAnimation);
        bundle.putInt("animationType", mapStatus.animationType);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        mapStatusChangeStart();
        this.f18690v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i3) {
        if (!a() || this.f18690v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(ViewProps.LEFT, mapStatus.winRound.left);
        bundle.putInt(ViewProps.RIGHT, mapStatus.winRound.right);
        bundle.putInt(ViewProps.TOP, mapStatus.winRound.top);
        bundle.putInt(ViewProps.BOTTOM, mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", i3);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        mapStatusChangeStart();
        this.mIsAnimating = true;
        this.f18690v.SetMapStatus(bundle);
    }

    private MapStatus a(boolean z10) {
        if (!a()) {
            return new MapStatus();
        }
        Bundle bundleGetMapStatus = this.f18690v.GetMapStatus(z10);
        if (bundleGetMapStatus == null) {
            return new MapStatus();
        }
        MapStatus mapStatus = new MapStatus();
        mapStatus.level = (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        mapStatus.rotation = (int) bundleGetMapStatus.getDouble("rotation");
        mapStatus.overlooking = (int) bundleGetMapStatus.getDouble("overlooking");
        mapStatus.centerPtX = bundleGetMapStatus.getDouble("centerptx");
        mapStatus.centerPtY = bundleGetMapStatus.getDouble("centerpty");
        mapStatus.centerPtZ = bundleGetMapStatus.getDouble("centerptz");
        mapStatus.winRound.left = bundleGetMapStatus.getInt(ViewProps.LEFT);
        mapStatus.winRound.right = bundleGetMapStatus.getInt(ViewProps.RIGHT);
        mapStatus.winRound.top = bundleGetMapStatus.getInt(ViewProps.TOP);
        mapStatus.winRound.bottom = bundleGetMapStatus.getInt(ViewProps.BOTTOM);
        mapStatus.geoRound.left = bundleGetMapStatus.getLong("gleft");
        mapStatus.geoRound.right = bundleGetMapStatus.getLong("gright");
        mapStatus.geoRound.top = bundleGetMapStatus.getLong("gtop");
        mapStatus.geoRound.bottom = bundleGetMapStatus.getLong("gbottom");
        mapStatus.xOffset = bundleGetMapStatus.getFloat("xoffset");
        mapStatus.yOffset = bundleGetMapStatus.getFloat("yoffset");
        mapStatus.bfpp = bundleGetMapStatus.getInt("bfpp") == 1;
        mapStatus.panoId = bundleGetMapStatus.getString("panoid");
        mapStatus.streetIndicateAngle = bundleGetMapStatus.getFloat("siangle");
        mapStatus.isBirdEye = bundleGetMapStatus.getInt("isbirdeye") == 1;
        mapStatus.streetExt = bundleGetMapStatus.getInt("ssext");
        mapStatus.roadOffsetX = bundleGetMapStatus.getFloat("roadOffsetX");
        mapStatus.roadOffsetY = bundleGetMapStatus.getFloat("roadOffsetY");
        mapStatus.bOverlookSpringback = bundleGetMapStatus.getInt("boverlookback") == 1;
        mapStatus.minOverlooking = (int) bundleGetMapStatus.getFloat("minoverlook");
        mapStatus.xScreenOffset = bundleGetMapStatus.getFloat("xScreenOffset");
        mapStatus.yScreenOffset = bundleGetMapStatus.getFloat("yScreenOffset");
        MapStatus.GeoBound geoBound = mapStatus.geoRound;
        if (geoBound.left <= -20037508) {
            geoBound.left = -20037508L;
        }
        if (geoBound.right >= 20037508) {
            geoBound.right = 20037508L;
        }
        if (geoBound.top >= 20037508) {
            geoBound.top = 20037508L;
        }
        if (geoBound.bottom <= -20037508) {
            geoBound.bottom = -20037508L;
        }
        return mapStatus;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i3, int i10) {
        if (!a() || this.f18690v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("animationType", i3);
        bundle.putInt("animatime", i10);
        bundle.putInt(ViewProps.LEFT, mapStatus.winRound.left);
        bundle.putInt(ViewProps.RIGHT, mapStatus.winRound.right);
        bundle.putInt(ViewProps.TOP, mapStatus.winRound.top);
        bundle.putInt(ViewProps.BOTTOM, mapStatus.winRound.bottom);
        if (i3 != 4) {
            bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
            bundle.putDouble("rotation", mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        }
        this.f18690v.SetNewMapStatus(bundle);
    }

    private void b() {
        this.f18656K = false;
        this.f18661P = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f18659N = -1.0f;
        this.f18660O = -1.0f;
    }
}
