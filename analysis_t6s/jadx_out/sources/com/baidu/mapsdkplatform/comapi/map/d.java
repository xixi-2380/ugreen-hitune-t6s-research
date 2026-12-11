package com.baidu.mapsdkplatform.comapi.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MapLayer;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.PoiTagType;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.LocationOverlay;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.map.ak;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class d implements com.baidu.mapsdkplatform.comjni.a.a.a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static int f18172C = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static int f18173D = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static float f18174d = 1096.0f;
    static long j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f18175l = "d";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private l f18176A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private m f18177B;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f18178E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f18179F;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private MapController f18189P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private LocationOverlay f18190Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private com.baidu.platform.comapi.map.d f18191R;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    AppBaseMap f18199i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18200m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18201n;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ac f18209v;
    private ab w;
    private List<c> x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private HashMap<MapLayer, c> f18210y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private aa f18211z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f18193a = 21.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f18194b = 4.0f;
    public float c = 21.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18202o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18203p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18204q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18205r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18206s = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f18195e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f18196f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f18197g = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f18207t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f18208u = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f18180G = false;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f18181H = false;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f18182I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f18183J = 0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f18184K = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Queue<a> f18185L = new LinkedList();
    public MapStatusUpdate k = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f18186M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f18187N = false;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f18188O = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f18192S = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<ak> f18198h = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f18212a;

        public a(Bundle bundle) {
            this.f18212a = bundle;
        }
    }

    public d(Context context, MapTextureView mapTextureView, v vVar, String str, int i3) {
        MapController mapController = new MapController();
        this.f18189P = mapController;
        mapController.initAppBaseMap();
        a(this.f18189P);
        mapTextureView.attachBaseMapController(this.f18189P);
        this.f18199i = this.f18189P.getBaseMap();
        U();
        this.f18199i = this.f18189P.getBaseMap();
        a(vVar);
        this.f18189P.getBaseMap().SetSDKLayerCallback(this);
        this.f18189P.onResume();
    }

    private void S() {
        try {
            f18172C = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            f18173D = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("x", f18172C);
            jSONObject2.put("y", f18172C);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
            com.baidu.platform.comapi.map.d dVar = this.f18191R;
            if (dVar != null) {
                dVar.setData(jSONObject.toString());
                this.f18191R.UpdateOverlay();
            }
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    private void T() {
        if (!this.f18204q && !this.f18201n && !this.f18200m && !this.f18205r) {
            float f10 = this.c;
            this.f18193a = f10;
            MapController mapController = this.f18189P;
            if (mapController != null) {
                mapController.mMaxZoomLevel = f10;
                return;
            }
            return;
        }
        if (this.f18193a > 20.0f) {
            this.f18193a = 20.0f;
            MapController mapController2 = this.f18189P;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 20.0f;
            }
        }
        if (D().f18274a > 20.0f) {
            x xVarD = D();
            xVarD.f18274a = 20.0f;
            a(xVarD);
        }
    }

    private void U() {
        this.x = new CopyOnWriteArrayList();
        this.f18210y = new HashMap<>();
        aa aaVar = new aa();
        this.f18211z = aaVar;
        a(aaVar);
        this.f18210y.put(MapLayer.MAP_LAYER_OVERLAY, this.f18211z);
        o(false);
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(false);
        }
    }

    private void V() {
        MapController mapController = this.f18189P;
        if (mapController == null || mapController.mIsMoving) {
            return;
        }
        mapController.mIsMoving = true;
        mapController.mIsAnimating = false;
        if (this.f18198h != null) {
            x xVarD = D();
            for (int i3 = 0; i3 < this.f18198h.size(); i3++) {
                ak akVar = this.f18198h.get(i3);
                if (akVar != null) {
                    akVar.a(xVarD);
                }
            }
        }
    }

    private boolean i(Bundle bundle) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.addSDKTileData(bundle);
    }

    public void A(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setOverlookGestureEnable(z10);
        this.f18206s = z10;
    }

    public boolean B() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basepoi"));
        }
        return false;
    }

    public boolean C() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("poiindoormarklayer"));
        }
        return false;
    }

    public x D() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus();
        x xVar = new x();
        xVar.a(bundleGetMapStatus);
        return xVar;
    }

    public LatLngBounds E() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return null;
        }
        Bundle mapStatusLimits = appBaseMap.getMapStatusLimits();
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        int i3 = mapStatusLimits.getInt("maxCoorx");
        int i10 = mapStatusLimits.getInt("minCoorx");
        builder.include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("minCoory"), i3))).include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("maxCoory"), i10)));
        return builder.build();
    }

    public MapStatusUpdate F() {
        return this.k;
    }

    public int G() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return 1;
        }
        appBaseMap.getFontSizeLevel();
        return 1;
    }

    public int H() {
        return this.f18178E;
    }

    public int I() {
        return this.f18179F;
    }

    public x J() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus(false);
        x xVar = new x();
        xVar.a(bundleGetMapStatus);
        return xVar;
    }

    public double K() {
        return D().f18283m;
    }

    public float[] M() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getProjectionMatrix();
    }

    public float[] N() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getViewMatrix();
    }

    public String O() {
        return this.f18192S ? "" : "GS(2022)460号";
    }

    public String P() {
        return this.f18192S ? "" : "甲测资字11111342";
    }

    public String Q() {
        return this.f18192S ? "" : "长地万方\nMapbox\nMapKin\n樂客LocalKing PalmCit\nESO DigitalGlobal spaceview\nOSRM Copyright ©2017, Project OSRMcontributors, all rights reserved\nHERE© 2019 HERE, all rights reserved\nOpenStreetMap© OpenStreetMapContributor;(OSMF)";
    }

    public int R() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.getMapLanguage();
    }

    public void a(long j2, long j3, long j9, long j10, boolean z10) {
    }

    public float b() {
        MapController mapController = this.f18189P;
        return mapController != null ? mapController.mMaxZoomLevel : this.f18193a;
    }

    public void c(boolean z10) {
        this.f18208u = z10;
    }

    public void d() {
        if (this.f18199i == null) {
            return;
        }
        synchronized (this.x) {
            try {
                for (c cVar : this.x) {
                    if ((cVar instanceof b) || (cVar instanceof l)) {
                        this.f18199i.ShowLayers(cVar.f18169a, false);
                    } else {
                        this.f18199i.ShowLayers(cVar.f18169a, true);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f18199i.ShowTrafficMap(false);
    }

    public void e(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        if (z10) {
            if (this.f18186M) {
                return;
            }
            appBaseMap.SwitchLayer(appBaseMap.getLayerIDByTag("indoorlayer"), this.f18211z.f18169a);
            this.f18186M = true;
            return;
        }
        if (this.f18186M) {
            appBaseMap.SwitchLayer(this.f18211z.f18169a, appBaseMap.getLayerIDByTag("indoorlayer"));
            this.f18186M = false;
        }
    }

    public void f(boolean z10) {
        LocationOverlay locationOverlay;
        LocationOverlay locationOverlay2;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        if (z10) {
            if (this.f18187N || (locationOverlay2 = this.f18190Q) == null) {
                return;
            }
            appBaseMap.SwitchLayer(this.f18211z.f18169a, locationOverlay2.mLayerID);
            this.f18187N = true;
            return;
        }
        if (!this.f18187N || (locationOverlay = this.f18190Q) == null) {
            return;
        }
        appBaseMap.SwitchLayer(locationOverlay.mLayerID, this.f18211z.f18169a);
        this.f18187N = false;
    }

    public boolean g(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return false;
        }
        long layerIDByTag = appBaseMap.getLayerIDByTag("carnavinode");
        long layerIDByTag2 = this.f18199i.getLayerIDByTag(MapController.ANDROID_SDK_LAYER_TAG);
        if (layerIDByTag != 0 && layerIDByTag2 != 0) {
            if (z10) {
                if (!this.f18188O) {
                    boolean zSwitchLayer = this.f18199i.SwitchLayer(layerIDByTag, layerIDByTag2);
                    this.f18188O = true;
                    return zSwitchLayer;
                }
            } else if (this.f18188O) {
                boolean zSwitchLayer2 = this.f18199i.SwitchLayer(layerIDByTag2, layerIDByTag);
                this.f18188O = false;
                return zSwitchLayer2;
            }
        }
        return false;
    }

    public String h() {
        return null;
    }

    public boolean j() {
        return false;
    }

    public void k(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        this.f18205r = z10;
        appBaseMap.ShowHotMap(z10, 0);
    }

    public void l(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        this.f18200m = z10;
        appBaseMap.ShowTrafficMap(z10);
    }

    public void m(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setDrawHouseHeightEnable(z10);
    }

    public void n(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        this.f18202o = z10;
        if (this.f18191R == null) {
            this.f18191R = new com.baidu.platform.comapi.map.d(appBaseMap);
            MapViewInterface mapView = this.f18189P.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f18191R);
                S();
            }
        }
        this.f18199i.ShowLayers(this.f18191R.mLayerID, z10);
    }

    public void o() {
        l lVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (lVar = this.f18176A) == null) {
            return;
        }
        appBaseMap.startHeatMapFrameAnimation(lVar.f18169a);
    }

    public void p() {
        l lVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (lVar = this.f18176A) == null) {
            return;
        }
        appBaseMap.stopHeatMapFrameAnimation(lVar.f18169a);
    }

    public void q() {
        l lVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (lVar = this.f18176A) == null) {
            return;
        }
        appBaseMap.clearHeatMapLayerCache(lVar.f18169a);
        this.f18199i.UpdateLayers(this.f18176A.f18169a);
    }

    public MapBaseIndoorMapInfo r() {
        String strGetFocusedBaseIndoorMapInfo;
        String str;
        String strOptString;
        String strOptString2 = "";
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (strGetFocusedBaseIndoorMapInfo = appBaseMap.GetFocusedBaseIndoorMapInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        try {
            JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
            strOptString = jSONObject.optString("focusindoorid");
            try {
                strOptString2 = jSONObject.optString("curfloor");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        arrayList.add(jSONArrayOptJSONArray.get(i3).toString());
                    }
                }
            } catch (JSONException e10) {
                e = e10;
                str = strOptString2;
                strOptString2 = strOptString;
                e.printStackTrace();
                String str2 = str;
                strOptString = strOptString2;
                strOptString2 = str2;
            }
        } catch (JSONException e11) {
            e = e11;
            str = "";
        }
        return new MapBaseIndoorMapInfo(strOptString, strOptString2, arrayList);
    }

    public boolean s() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.IsBaseIndoorMapMode();
    }

    public boolean t() {
        return this.f18202o;
    }

    public boolean u() {
        return this.f18203p;
    }

    public void v() {
        l lVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (lVar = this.f18176A) == null) {
            return;
        }
        appBaseMap.UpdateLayers(lVar.f18169a);
    }

    public boolean w() {
        return this.f18195e;
    }

    public boolean x() {
        return this.f18196f;
    }

    public void y(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setFlingEnable(z10);
    }

    public void z(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.set3DGestureEnable(z10);
        this.f18207t = z10;
    }

    private void a(MapController mapController) {
        if (!com.baidu.platform.comapi.b.a()) {
            synchronized (com.baidu.platform.comapi.b.class) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("animation", 1);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, 12.0d);
        bundle.putDouble("centerptx", 1.295815798E7d);
        bundle.putDouble("centerpty", 4825999.74d);
        bundle.putDouble("centerptz", 0.0d);
        bundle.putInt(ViewProps.LEFT, 0);
        bundle.putInt(ViewProps.TOP, 0);
        int screenHeight = SysOSUtil.getInstance().getScreenHeight();
        bundle.putInt(ViewProps.RIGHT, SysOSUtil.getInstance().getScreenWidth());
        bundle.putInt(ViewProps.BOTTOM, screenHeight);
        bundle.putString("modulePath", SysOSUtil.getInstance().getOutputDirPath());
        bundle.putString("appSdcardPath", SysOSUtil.getInstance().getExternalFilesDir());
        bundle.putString("appCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putString("appSecondCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putInt("mapTmpMax", EnvironmentUtilities.getMapTmpStgMax());
        bundle.putInt("domTmpMax", EnvironmentUtilities.getDomTmpStgMax());
        bundle.putInt("itsTmpMax", EnvironmentUtilities.getItsTmpStgMax());
        bundle.putInt("ssgTmpMax", EnvironmentUtilities.getSsgTmpStgMax());
        mapController.initMapResources(bundle);
    }

    private boolean j(Bundle bundle) {
        AppBaseMap appBaseMap;
        if (bundle == null || (appBaseMap = this.f18199i) == null) {
            return false;
        }
        boolean zUpdateSDKTile = appBaseMap.updateSDKTile(bundle);
        if (zUpdateSDKTile) {
            i(zUpdateSDKTile);
            this.f18199i.UpdateLayers(this.f18209v.f18169a);
        }
        return zUpdateSDKTile;
    }

    public void c() {
        if (this.f18199i == null) {
            return;
        }
        synchronized (this.x) {
            try {
                Iterator<c> it = this.x.iterator();
                while (it.hasNext()) {
                    this.f18199i.ShowLayers(it.next().f18169a, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        if (this.f18191R == null) {
            this.f18191R = new com.baidu.platform.comapi.map.d(appBaseMap);
            MapViewInterface mapView = this.f18189P.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f18191R);
                S();
            }
        }
        this.f18199i.ShowLayers(this.f18191R.mLayerID, z10);
    }

    public void t(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setEnableZoom(z10);
        this.f18196f = z10;
    }

    public void u(boolean z10) {
        this.f18189P.setInertialAnimation(z10);
    }

    public void w(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setTwoTouchClickZoomEnabled(z10);
    }

    public void x(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setEnlargeCenterWithDoubleClickEnable(z10);
    }

    public void B(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basepoi"), z10);
        }
    }

    public void C(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("poiindoormarklayer"), z10);
        }
    }

    public void i(boolean z10) {
        ac acVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (acVar = this.f18209v) == null) {
            return;
        }
        appBaseMap.ShowLayers(acVar.f18169a, z10);
    }

    public boolean m() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.getDrawHouseHeightEnable();
    }

    public void o(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        if (z10) {
            this.f18193a = 22.0f;
            this.c = 22.0f;
            MapController mapController = this.f18189P;
            if (mapController != null) {
                mapController.mMaxZoomLevel = 22.0f;
            }
        } else {
            this.f18193a = 21.0f;
            this.c = 21.0f;
            MapController mapController2 = this.f18189P;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 21.0f;
            }
        }
        appBaseMap.ShowBaseIndoorMap(z10);
    }

    public void p(boolean z10) {
        if (this.f18199i != null && R() != MapLanguage.ENGLISH.ordinal()) {
            this.f18192S = z10;
            this.f18199i.setCustomStyleEnable(z10);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap setMapCustomEnable enable = " + z10);
                return;
            }
            return;
        }
        Log.e("baidumapsdk", "Opening custom map is not support after setting English map");
    }

    public void s(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setCanTouchMove(z10);
        this.f18195e = z10;
    }

    public void v(boolean z10) {
        MapController mapController = this.f18189P;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickZoom(z10);
    }

    public boolean y() {
        return this.f18207t;
    }

    public void A() {
        MapController mapController = this.f18189P;
        if (mapController == null || mapController.mIsMoving || mapController.mIsAnimating) {
            return;
        }
        mapController.mIsAnimating = true;
        if (this.f18198h == null) {
            return;
        }
        x xVarD = D();
        for (int i3 = 0; i3 < this.f18198h.size(); i3++) {
            ak akVar = this.f18198h.get(i3);
            if (akVar != null) {
                akVar.a(xVarD);
            }
        }
    }

    public void b(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(z10);
        }
    }

    public boolean k() {
        return this.f18201n;
    }

    public boolean l() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basemap"));
    }

    public void q(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        this.f18203p = z10;
        LocationOverlay locationOverlay = this.f18190Q;
        if (locationOverlay == null) {
            MapViewInterface mapView = this.f18189P.getMapView();
            if (mapView != null) {
                LocationOverlay locationOverlay2 = new LocationOverlay(this.f18199i);
                this.f18190Q = locationOverlay2;
                mapView.addOverlay(locationOverlay2);
                return;
            }
            return;
        }
        appBaseMap.ShowLayers(locationOverlay.mLayerID, z10);
    }

    public boolean z() {
        return this.f18206s;
    }

    public boolean i() {
        return this.f18205r;
    }

    public void b(int i3) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setBackgroundColor(i3);
    }

    public void j(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basemap"), z10);
    }

    public void c(Bundle bundle) {
        if (this.f18199i == null) {
            return;
        }
        g(bundle);
        d(bundle);
        this.f18199i.addOneOverlayItem(bundle);
    }

    public GeoPoint b(int i3, int i10) {
        return this.f18189P.getMapView().getProjection().fromPixels(i3, i10);
    }

    public boolean f() {
        AppBaseMap appBaseMap;
        ac acVar = this.f18209v;
        if (acVar == null || (appBaseMap = this.f18199i) == null) {
            return false;
        }
        return appBaseMap.cleanSDKTileDataCache(acVar.f18169a);
    }

    public LatLngBounds b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int i3 = bundle.getInt("type");
        String string = bundle.getString("encodedPoints");
        LatLngBounds latLngBoundsBuild = new LatLngBounds.Builder().build();
        if (string == null || string.length() <= 0 || i3 != i.prism.ordinal()) {
            return latLngBoundsBuild;
        }
        ArrayList<LatLng> arrayListA = a(string);
        if (arrayListA == null) {
            return null;
        }
        int size = arrayListA.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(arrayListA.get(i10));
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
        }
        Point point = new Point();
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(arrayListA.get(0));
        Rect rect = new Rect((int) geoPointLl2mc2.getLongitudeE6(), (int) geoPointLl2mc2.getLatitudeE6(), (int) geoPointLl2mc2.getLongitudeE6(), (int) geoPointLl2mc2.getLatitudeE6());
        for (int i11 = 1; i11 < size; i11++) {
            int i12 = (int) dArr[i11];
            point.x = i12;
            point.y = (int) dArr2[i11];
            rect.set(Math.min(rect.left, i12), Math.max(rect.top, point.y), Math.max(rect.right, point.x), Math.min(rect.bottom, point.y));
        }
        GeoPoint geoPoint = new GeoPoint(rect.bottom, rect.left);
        GeoPoint geoPoint2 = new GeoPoint(rect.top, rect.right);
        return new LatLngBounds.Builder().include(CoordUtil.mc2ll(geoPoint)).include(CoordUtil.mc2ll(geoPoint2)).build();
    }

    public void e() {
        ac acVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (acVar = this.f18209v) == null) {
            return;
        }
        appBaseMap.RemoveLayer(acVar.f18169a);
        this.x.remove(this.f18209v);
    }

    public void h(Bundle bundle) {
        l lVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (lVar = this.f18176A) == null) {
            return;
        }
        appBaseMap.initHeatMapData(lVar.f18169a, bundle);
    }

    public void n() {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ClearSDKLayer(this.f18211z.f18169a);
    }

    public void d(boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        this.f18199i.ShowLayers(appBaseMap.getLayerIDByTag("opgrid"), z10);
    }

    public void f(Bundle bundle) {
        if (this.f18199i == null) {
            return;
        }
        g(bundle);
        this.f18199i.removeOneOverlayItem(bundle);
    }

    public boolean g() {
        return this.f18200m;
    }

    public void c(int i3) {
        l lVar;
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || (lVar = this.f18176A) == null) {
            return;
        }
        appBaseMap.setHeatMapFrameAnimationIndex(lVar.f18169a, i3);
    }

    public void g(Bundle bundle) {
        if (bundle.get("param") != null) {
            Bundle bundle2 = (Bundle) bundle.get("param");
            int i3 = bundle2.getInt("type");
            if (i3 == i.ground.ordinal()) {
                bundle2.putLong("layer_addr", this.f18211z.f18169a);
                return;
            }
            if (i3 >= i.arc.ordinal()) {
                bundle2.putLong("layer_addr", this.f18211z.f18169a);
                return;
            } else if (i3 == i.popup.ordinal()) {
                bundle2.putLong("layer_addr", this.f18211z.f18169a);
                return;
            } else {
                bundle2.putLong("layer_addr", this.f18211z.f18169a);
                return;
            }
        }
        int i10 = bundle.getInt("type");
        if (i10 == i.ground.ordinal()) {
            bundle.putLong("layer_addr", this.f18211z.f18169a);
            return;
        }
        if (i10 >= i.arc.ordinal()) {
            bundle.putLong("layer_addr", this.f18211z.f18169a);
        } else if (i10 == i.popup.ordinal()) {
            bundle.putLong("layer_addr", this.f18211z.f18169a);
        } else {
            bundle.putLong("layer_addr", this.f18211z.f18169a);
        }
    }

    public void e(Bundle bundle) {
        if (this.f18199i == null) {
            return;
        }
        g(bundle);
        d(bundle);
        this.f18199i.updateOneOverlayItem(bundle);
    }

    public void d(Bundle bundle) {
        if (bundle != null && bundle.containsKey("encodedPoints") && bundle.containsKey("encodePointType") && bundle.getInt("encodePointType") == EncodePointType.BUILDINGINFO.ordinal()) {
            a(bundle, bundle.getString("encodedPoints"));
        }
    }

    public void r(boolean z10) {
        if (this.f18199i == null) {
            return;
        }
        if (this.f18176A == null) {
            l lVar = new l();
            this.f18176A = lVar;
            a(lVar);
        }
        this.f18204q = z10;
        this.f18199i.ShowLayers(this.f18176A.f18169a, z10);
    }

    public void e(int i3) {
        if (this.f18199i != null && (!this.f18192S || i3 != MapLanguage.ENGLISH.ordinal())) {
            this.f18199i.setMapLanguage(i3);
        } else {
            Log.e("baidumapsdk", "Opening English map is not supported after setting custom map");
        }
    }

    public void d(int i3) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            appBaseMap.setFontSizeLevel(i3);
        }
    }

    public void L() {
    }

    private void a(String str, String str2, long j2) {
        try {
            Class<?> cls = Class.forName(str);
            cls.getMethod(str2, Long.TYPE).invoke(cls.newInstance(), Long.valueOf(j2));
        } catch (Exception unused) {
        }
    }

    public AppBaseMap a() {
        return this.f18199i;
    }

    private void a(v vVar) {
        if (vVar == null) {
            vVar = new v();
        }
        boolean z10 = vVar.f18268f;
        this.f18206s = z10;
        this.f18207t = vVar.f18266d;
        this.f18195e = vVar.f18267e;
        this.f18196f = vVar.f18269g;
        A(z10);
        z(this.f18207t);
        s(this.f18195e);
        t(this.f18196f);
        this.f18199i.SetMapControlMode(u.DEFAULT.ordinal());
        boolean z11 = vVar.f18265b;
        this.f18202o = z11;
        if (z11) {
            if (this.f18191R == null) {
                this.f18191R = new com.baidu.platform.comapi.map.d(this.f18199i);
                MapViewInterface mapView = this.f18189P.getMapView();
                if (mapView != null) {
                    mapView.addOverlay(this.f18191R);
                    S();
                }
            }
            this.f18199i.ShowLayers(this.f18191R.mLayerID, true);
            this.f18199i.ResetImageRes();
        }
        int i3 = vVar.c;
        if (i3 == 2) {
            a(true);
        }
        if (i3 == 3) {
            if (B()) {
                B(false);
            }
            if (C()) {
                C(false);
            }
            j(false);
            o(false);
        }
    }

    public void b(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.removeOverlayItems(bundleArr);
    }

    public d(Context context, MapSurfaceView mapSurfaceView, v vVar, String str, int i3) {
        MapController mapController = new MapController();
        this.f18189P = mapController;
        mapController.initAppBaseMap();
        a(this.f18189P);
        mapSurfaceView.setMapController(this.f18189P);
        this.f18199i = this.f18189P.getBaseMap();
        a("com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap", "setId", this.f18189P.getMapId());
        U();
        a(vVar);
        this.f18189P.getBaseMap().SetSDKLayerCallback(this);
        this.f18189P.onResume();
    }

    public void b(String str, String str2) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.initCustomStyle(str, str2);
    }

    public void b(Point point) {
        MapController mapController = this.f18189P;
        if (mapController == null || point == null) {
            return;
        }
        mapController.setPointGesturesCenter(point);
    }

    public void a(int i3, int i10) {
        this.f18178E = i3;
        this.f18179F = i10;
    }

    public boolean a(Point point) {
        int i3;
        int i10;
        if (point != null && this.f18199i != null && (i3 = point.x) >= 0 && (i10 = point.y) >= 0) {
            f18172C = i3;
            f18173D = i10;
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("x", f18172C);
                jSONObject2.put("y", f18173D);
                jSONObject2.put("hidetime", 1000);
                jSONArray.put(jSONObject2);
                jSONObject.put("dataset", jSONArray);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (this.f18191R != null) {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    this.f18191R.setData(jSONObject.toString());
                }
                this.f18191R.UpdateOverlay();
                return true;
            }
        }
        return false;
    }

    public void a(Bitmap bitmap) {
        Bundle bundle;
        if (this.f18199i == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", 0);
            jSONObject2.put("x", f18172C);
            jSONObject2.put("y", f18173D);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (bitmap == null) {
            bundle = null;
        } else {
            Bundle bundle2 = new Bundle();
            Bundle bundle3 = new Bundle();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getWidth() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            bundle3.putByteArray("imgData", byteBufferAllocate.array());
            bundle3.putString("imgKey", bitmap.hashCode() + "_" + System.currentTimeMillis());
            bundle3.putInt("imgH", bitmap.getHeight());
            bundle3.putInt("imgW", bitmap.getWidth());
            bundle3.putInt("hasIcon", 1);
            bundle2.putBundle("iconData", bundle3);
            bundle = bundle2;
        }
        if (this.f18191R != null) {
            if (!TextUtils.isEmpty(jSONObject.toString())) {
                this.f18191R.setData(jSONObject.toString());
            }
            if (bundle != null) {
                this.f18191R.setParam(bundle);
            }
            this.f18191R.UpdateOverlay();
        }
    }

    public void a(boolean z10) {
        if (this.f18199i == null) {
            return;
        }
        this.f18201n = z10;
        T();
        this.f18199i.ShowSatelliteMap(this.f18201n);
        MapController mapController = this.f18189P;
        if (mapController != null) {
            if (z10) {
                mapController.setMapTheme(2, new Bundle());
            } else {
                mapController.setMapTheme(1, new Bundle());
            }
        }
    }

    public void a(float f10, float f11) {
        this.f18193a = f10;
        this.c = f10;
        this.f18194b = f11;
        MapController mapController = this.f18189P;
        if (mapController != null) {
            mapController.setMaxAndMinZoomLevel(f10, f11);
        }
        if (this.f18199i != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("maxLevel", (int) f10);
            bundle.putInt("minLevel", (int) f11);
            this.f18199i.setMaxAndMinZoomLevel(bundle);
        }
    }

    public void a(PoiTagType poiTagType, boolean z10) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            appBaseMap.setPoiTagEnable(poiTagType.ordinal(), z10);
        }
    }

    public boolean a(PoiTagType poiTagType) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap != null) {
            return appBaseMap.getPoiTagEnable(poiTagType.ordinal());
        }
        return false;
    }

    private void a(c cVar) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        cVar.f18169a = appBaseMap.AddLayer(cVar.c, cVar.f18171d, cVar.f18170b);
        synchronized (this.x) {
            this.x.add(cVar);
        }
    }

    public void a(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.f18199i == null) {
            return;
        }
        long jA = a(mapLayer);
        long jA2 = a(mapLayer2);
        if (jA == -1 || jA2 == -1) {
            return;
        }
        this.f18199i.SwitchLayer(jA, jA2);
    }

    public void a(MapLayer mapLayer, boolean z10) {
        if (this.f18199i == null) {
            return;
        }
        long jA = a(mapLayer);
        if (jA == -1) {
            return;
        }
        this.f18199i.SetLayersClickable(jA, z10);
    }

    private long a(MapLayer mapLayer) {
        if (this.f18199i == null) {
            return -1L;
        }
        int i3 = e.f18213a[mapLayer.ordinal()];
        if (i3 == 1) {
            LocationOverlay locationOverlay = this.f18190Q;
            if (locationOverlay != null) {
                return locationOverlay.mLayerID;
            }
            return -1L;
        }
        if (i3 == 2) {
            aa aaVar = this.f18211z;
            if (aaVar != null) {
                return aaVar.f18169a;
            }
            return -1L;
        }
        if (i3 == 3) {
            return this.f18199i.getLayerIDByTag("poiindoormarklayer");
        }
        if (i3 != 4) {
            return -1L;
        }
        return this.f18199i.getLayerIDByTag("basepoi");
    }

    public void a(int i3) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.CleanCache(i3);
    }

    public boolean a(Bundle bundle) {
        if (this.f18199i == null) {
            return false;
        }
        ac acVar = new ac();
        this.f18209v = acVar;
        long jAddLayer = this.f18199i.AddLayer(acVar.c, acVar.f18171d, acVar.f18170b);
        if (jAddLayer != 0) {
            this.f18209v.f18169a = jAddLayer;
            synchronized (this.x) {
                this.x.add(this.f18209v);
            }
            bundle.putLong("sdktileaddr", jAddLayer);
            if (i(bundle) && j(bundle)) {
                return true;
            }
        }
        return false;
    }

    public void a(ab abVar) {
        this.w = abVar;
    }

    public Point a(GeoPoint geoPoint) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f18189P.getMapView().getProjection().toPixels(geoPoint, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    public Point a(GeoPoint geoPoint, int i3) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f18189P.getMapView().getProjection().toPixels(geoPoint, i3, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    public void a(Bundle bundle, String str) {
        ArrayList<LatLng> arrayListA;
        if (bundle == null || str == null || str.length() <= 0 || (arrayListA = a(str)) == null) {
            return;
        }
        int size = arrayListA.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(arrayListA.get(i3));
            dArr[i3] = geoPointLl2mc.getLongitudeE6();
            dArr2[i3] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(arrayListA.get(0));
        bundle.putDouble("location_x", geoPointLl2mc2.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc2.getLatitudeE6());
        if (bundle.getInt("has_dotted_stroke") == 1) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc2.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc2.getLatitudeE6());
        }
    }

    public ArrayList<LatLng> a(String str) {
        return new y().a(str);
    }

    public void a(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null || bundleArr == null) {
            return;
        }
        appBaseMap.addOverlayItems(bundleArr, bundleArr.length);
    }

    public boolean a(String str, String str2) {
        AppBaseMap appBaseMap = this.f18199i;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.SwitchBaseIndoorMapFloor(str, str2);
    }

    public float a(int i3, int i10, int i11, int i12, int i13, int i14) {
        if (!this.f18189P.mIsMapLoadFinish) {
            return 12.0f;
        }
        if (this.f18199i == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ViewProps.LEFT, i3);
        bundle.putInt(ViewProps.RIGHT, i11);
        bundle.putInt(ViewProps.BOTTOM, i12);
        bundle.putInt(ViewProps.TOP, i10);
        bundle.putInt("hasHW", 1);
        bundle.putInt("width", i13);
        bundle.putInt("height", i14);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ViewProps.LEFT, 0);
        bundle2.putInt(ViewProps.BOTTOM, i14);
        bundle2.putInt(ViewProps.RIGHT, i13);
        bundle2.putInt(ViewProps.TOP, 0);
        return this.f18199i.GetFZoomToBoundF(bundle, bundle2);
    }

    public void a(List<OverlayLocationData> list) {
        LocationOverlay locationOverlay = this.f18190Q;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setLocationLayerData(list);
    }

    public void a(String str, Bundle bundle) {
        LocationOverlay locationOverlay = this.f18190Q;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setData(str);
        this.f18190Q.setParam(bundle);
        this.f18190Q.UpdateOverlay();
    }

    public void a(LatLng latLng) {
        MapController mapController = this.f18189P;
        if (mapController == null || latLng == null) {
            return;
        }
        mapController.setLatLngGesturesCenter(latLng);
    }

    public void a(ak akVar) {
        if (akVar == null || this.f18198h == null) {
            return;
        }
        this.f18189P.registMapViewListener(akVar);
        this.f18198h.add(akVar);
    }

    public void a(m mVar) {
        this.f18177B = mVar;
    }

    public void a(x xVar) {
        if (this.f18199i == null || xVar == null) {
            return;
        }
        Bundle bundleA = xVar.a(this);
        bundleA.putInt("animation", 0);
        bundleA.putInt("animatime", 0);
        V();
        this.f18199i.SetMapStatus(bundleA);
    }

    public void a(x xVar, int i3) {
        if (this.f18199i == null || xVar == null) {
            return;
        }
        Bundle bundleA = xVar.a(this);
        bundleA.putInt("animation", 1);
        bundleA.putInt("animatime", i3);
        if (this.f18184K) {
            this.f18185L.add(new a(bundleA));
        } else {
            A();
            this.f18199i.SetMapStatus(bundleA);
        }
    }

    public void a(LatLngBounds latLngBounds) {
        if (latLngBounds == null || this.f18199i == null) {
            return;
        }
        LatLng latLng = latLngBounds.northeast;
        LatLng latLng2 = latLngBounds.southwest;
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc2.getLatitudeE6();
        int longitudeE7 = (int) geoPointLl2mc2.getLongitudeE6();
        int latitudeE7 = (int) geoPointLl2mc.getLatitudeE6();
        Bundle bundle = new Bundle();
        bundle.putInt("maxCoorx", longitudeE6);
        bundle.putInt("minCoory", latitudeE6);
        bundle.putInt("minCoorx", longitudeE7);
        bundle.putInt("maxCoory", latitudeE7);
        this.f18199i.setMapStatusLimits(bundle);
    }

    public void a(MapStatusUpdate mapStatusUpdate) {
        this.k = mapStatusUpdate;
    }

    @Override // com.baidu.mapsdkplatform.comjni.a.a.a, com.baidu.platform.comjni.map.basemap.a
    public int a(Bundle bundle, long j2, int i3) {
        l lVar = this.f18176A;
        if (lVar != null && j2 == lVar.f18169a && this.f18177B != null) {
            int i10 = bundle.getInt("zoom");
            bundle.putBundle("param", this.f18177B.a(bundle.getInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX), i10));
            return this.f18176A.f18299e;
        }
        ac acVar = this.f18209v;
        if (acVar == null || j2 != acVar.f18169a) {
            return 0;
        }
        bundle.putBundle("param", this.w.a(bundle.getInt("x"), bundle.getInt("y"), bundle.getInt("zoom"), null));
        return this.f18209v.f18299e;
    }

    @Override // com.baidu.mapsdkplatform.comjni.a.a.a, com.baidu.platform.comjni.map.basemap.a
    public boolean a(long j2) {
        synchronized (this.x) {
            try {
                Iterator<c> it = this.x.iterator();
                while (it.hasNext()) {
                    if (it.next().f18169a == j2) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
