package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.baidu.platform.comapi.map.ae;
import com.baidu.platform.comjni.NativeComponent;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NABaseMap extends NativeComponent {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19076b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f19075a = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    private volatile boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReadWriteLock f19077d = new ReentrantReadWriteLock(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<Long> f19078e = new CopyOnWriteArraySet();

    private native boolean nativeAddBmLayerBelow(long j, long j2, long j3, int i3, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeAddItemData(long j, Bundle bundle, boolean z10);

    private native long nativeAddLayer(long j, int i3, int i10, String str);

    private native void nativeAddPopupData(long j, Bundle bundle);

    private native void nativeAddRtPopData(long j, Bundle bundle);

    private native void nativeAddStreetCustomMarker(long j, Bundle bundle, Bitmap bitmap);

    private native void nativeAttachDC(long j, long j2);

    private native boolean nativeBeginLocationLayerAnimation(long j);

    private native boolean nativeCleanCache(long j, int i3);

    private native void nativeClearHeatMapLayerCache(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeClearLayer(long j, long j2);

    private native void nativeClearLocationLayerData(long j, Bundle bundle);

    private native void nativeClearMistmapLayer(long j);

    private native void nativeClearUniversalLayer(long j);

    private native boolean nativeCloseCache(long j);

    private native void nativeCloseParticleEffect(long j, String str);

    private native long nativeCreate();

    private native long nativeCreateDuplicate(long j);

    private native int nativeDraw(long j);

    private native void nativeEnablePOIAnimation(long j, boolean z10);

    private native void nativeEntrySearchTopic(long j, int i3, String str, String str2);

    private native void nativeExitSearchTopic(long j);

    private native void nativeFocusTrafficUGCLabel(long j);

    private native String nativeGeoPt3ToScrPoint(long j, int i3, int i10, int i11);

    private native String nativeGeoPtToScrPoint(long j, int i3, int i10);

    private static native boolean nativeGet3DModelEnable(long j);

    private native float nativeGetAdapterZoomUnitsEx(long j);

    private native int nativeGetCacheSize(long j, int i3);

    private native String nativeGetCityInfoByID(long j, int i3);

    private static native boolean nativeGetDEMEnable(long j);

    private static native boolean nativeGetDrawHouseHeightEnable(long j);

    private native Bundle nativeGetDrawingMapStatus(long j);

    private native float nativeGetFZoomToBoundF(long j, Bundle bundle, Bundle bundle2);

    private native String nativeGetFocusedBaseIndoorMapInfo(long j);

    private native int nativeGetFontSizeLevel(long j);

    private static native long nativeGetLayerIDByTag(long j, String str);

    private native int nativeGetLayerPos(long j, long j2);

    private native boolean nativeGetMapBarData(long j, Bundle bundle);

    private native int nativeGetMapLanguage(long j);

    private native int nativeGetMapRenderType(long j);

    private native int nativeGetMapScene(long j);

    private native Bundle nativeGetMapStatus(long j, boolean z10);

    private static native Bundle nativeGetMapStatusLimits(long j);

    private native boolean nativeGetMapStatusLimitsLevel(long j, int[] iArr);

    private native int nativeGetMapTheme(long j);

    private native String nativeGetNearlyObjID(long j, long j2, int i3, int i10, int i11);

    private static native boolean nativeGetPoiTagEnable(long j, int i3);

    private static native void nativeGetProjectionMatrix(long j, float[] fArr);

    private native String nativeGetProjectionPt(long j, String str);

    private native int nativeGetScaleLevel(long j, int i3, int i10);

    private static native int nativeGetSkyboxStyle(long j);

    private native int nativeGetVMPMapCityInfo(long j, Bundle bundle);

    private static native void nativeGetViewMatrix(long j, float[] fArr);

    private native float nativeGetZoomToBound(long j, Bundle bundle, int i3, int i10);

    private native float nativeGetZoomToBoundF(long j, Bundle bundle);

    private native boolean nativeImportMapTheme(long j, int i3);

    private native boolean nativeInit(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeInitCustomStyle(long j, String str, String str2);

    private native void nativeInitHeatMapData(long j, long j2, Bundle bundle);

    private native int nativeInitLayerCallback(long j);

    private native boolean nativeInitWithBundle(long j, Bundle bundle, boolean z10);

    private native long nativeInsertLayerAt(long j, int i3, int i10, int i11, String str);

    private native boolean nativeIsAnimationRunning(long j);

    private native boolean nativeIsBaseIndoorMapMode(long j);

    private native boolean nativeIsEnableIndoor3D(long j);

    private native boolean nativeIsNaviMode(long j);

    private native boolean nativeIsPointInFocusBarBorder(long j, double d10, double d11, double d12);

    private native boolean nativeIsPointInFocusIDRBorder(long j, double d10, double d11);

    private native boolean nativeIsStreetArrowShown(long j);

    private native boolean nativeIsStreetCustomMarkerShown(long j);

    private native boolean nativeIsStreetPOIMarkerShown(long j);

    private native boolean nativeIsStreetRoadClickable(long j);

    private native boolean nativeLayersIsShow(long j, long j2);

    private native boolean nativeMoveLayerBelowTo(long j, long j2, int i3);

    private native void nativeMoveToScrPoint(long j, int i3, int i10);

    private native void nativeNewSetMapStatus(long j, Bundle bundle);

    private native void nativeOnBackground(long j);

    private native void nativeOnForeground(long j);

    private native String nativeOnHotcityGet(long j);

    private native void nativeOnPause(long j);

    private native boolean nativeOnRecordAdd(long j, int i3);

    private native String nativeOnRecordGetAll(long j);

    private native String nativeOnRecordGetAt(long j, int i3);

    private native boolean nativeOnRecordImport(long j, boolean z10, boolean z11);

    private native boolean nativeOnRecordReload(long j, int i3, boolean z10);

    private native boolean nativeOnRecordRemove(long j, int i3, boolean z10);

    private native boolean nativeOnRecordStart(long j, int i3, boolean z10, int i10);

    private native boolean nativeOnRecordSuspend(long j, int i3, boolean z10, int i10);

    private native void nativeOnResume(long j);

    private native String nativeOnSchcityGet(long j, String str);

    private native boolean nativeOnUsrcityMsgInterval(long j, int i3);

    private native int nativeOnWifiRecordAdd(long j, int i3);

    private native boolean nativePerformAction(long j, String str);

    private native int nativeQueryInterface(long j);

    private native void nativeRecycleMemory(long j, int i3);

    private native int nativeRelease(long j);

    private native boolean nativeRemoveBmLayer(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeRemoveItemData(long j, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeRemoveLayer(long j, long j2);

    private native void nativeRemoveStreetAllCustomMarker(long j);

    private native void nativeRemoveStreetCustomMaker(long j, String str);

    private static native void nativeRenderClearShaderCache(String str);

    private static native void nativeRenderInit(long j, int i3, int i10, Surface surface, int i11);

    private native void nativeRenderResize(long j, int i3, int i10);

    private native void nativeResetImageRes(long j);

    private native boolean nativeResumeCache(long j);

    private native boolean nativeSaveCache(long j);

    private native void nativeSaveScreenToLocal(long j, String str, String str2);

    private native String nativeScrPtToGeoPoint(long j, int i3, int i10);

    private static native void nativeSet3DModelEnable(long j, boolean z10);

    private native void nativeSetAllStreetCustomMarkerVisibility(long j, boolean z10);

    private native void nativeSetBackgroundColor(long j, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSetCustomStyleEnable(long j, boolean z10);

    private native void nativeSetCustomVMPDataRoot(long j, String str);

    private static native void nativeSetDEMEnable(long j, boolean z10);

    private native void nativeSetDpiScale(long j, float f10);

    private static native void nativeSetDrawHouseHeightEnable(long j, boolean z10);

    private native void nativeSetEnableIndoor3D(long j, boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public native String nativeSetFocus(long j, long j2, long j3, boolean z10, Bundle bundle);

    private native void nativeSetFontSizeLevel(long j, int i3);

    private native void nativeSetHeatMapFrameAnimationIndex(long j, long j2, int i3);

    private native boolean nativeSetItsPreTime(long j, int i3, int i10, int i11);

    private native boolean nativeSetLayerSceneMode(long j, long j2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSetLayersClickable(long j, long j2, boolean z10);

    private native void nativeSetLocationLayerData(long j, Bundle bundle);

    private native int nativeSetMapControlMode(long j, int i3);

    private native void nativeSetMapLanguage(long j, int i3);

    private native boolean nativeSetMapScene(long j, int i3);

    private native void nativeSetMapStatus(long j, Bundle bundle);

    private static native void nativeSetMapStatusLimits(long j, Bundle bundle);

    private native boolean nativeSetMapStatusLimitsLevel(long j, int i3, int i10);

    private native boolean nativeSetMapTheme(long j, int i3, Bundle bundle);

    private native boolean nativeSetMapThemeScene(long j, int i3, int i10, Bundle bundle);

    private static native void nativeSetMaxAndMinZoomLevel(long j, Bundle bundle);

    private native void nativeSetPoiTagEnable(long j, int i3, boolean z10);

    private native void nativeSetRecommendPOIScene(long j, int i3);

    private static native void nativeSetSkyboxStyle(long j, int i3);

    private native void nativeSetStreetArrowShow(long j, boolean z10);

    private native void nativeSetStreetMarkerClickable(long j, String str, boolean z10);

    private native void nativeSetStreetRoadClickable(long j, boolean z10);

    private native void nativeSetStyleMode(long j, int i3);

    private native void nativeSetTargetStreetCustomMarkerVisibility(long j, boolean z10, String str);

    private native boolean nativeSetTestSwitch(long j, boolean z10);

    private native void nativeSetTrafficUGCData(long j, String str);

    private native void nativeSetUniversalFilter(long j, String str);

    private native void nativeSetUseCustomVMP(long j, boolean z10);

    private native void nativeShowBaseIndoorMap(long j, boolean z10);

    private native void nativeShowFootMarkGrid(long j, boolean z10, String str);

    private native void nativeShowHotMap(long j, boolean z10, int i3);

    private native void nativeShowHotMapWithUid(long j, boolean z10, int i3, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeShowLayers(long j, long j2, boolean z10);

    private native void nativeShowMistMap(long j, boolean z10, String str);

    private native boolean nativeShowParticleEffect(long j, int i3);

    private native boolean nativeShowParticleEffectByName(long j, String str, boolean z10);

    private native boolean nativeShowParticleEffectByType(long j, int i3);

    private native void nativeShowSatelliteMap(long j, boolean z10);

    private native void nativeShowStreetPOIMarker(long j, boolean z10);

    private native void nativeShowStreetRoadMap(long j, boolean z10);

    private native void nativeShowTrafficMap(long j, boolean z10);

    private native void nativeShowTrafficUGCMap(long j, boolean z10);

    private native void nativeShowUniversalLayer(long j, Bundle bundle);

    private native void nativeStartHeatMapFrameAnimation(long j, long j2);

    private native void nativeStartIndoorAnimation(long j);

    private native void nativeStopHeatMapFrameAnimation(long j, long j2);

    private native void nativeSurfaceDestroyed(long j, Surface surface);

    private native boolean nativeSwitchBaseIndoorMapFloor(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeSwitchLayer(long j, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSyncClearLayer(long j, long j2);

    private native void nativeUnFocusTrafficUGCLabel(long j);

    private native void nativeUpdateBaseLayers(long j);

    private native void nativeUpdateDrawFPS(long j);

    private native void nativeUpdateFootMarkGrid(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeUpdateLayers(long j, long j2);

    private native String nativeworldPointToScreenPoint(long j, float f10, float f11, float f12);

    public static void renderClearShaderCache(String str) {
        nativeRenderClearShaderCache(str);
    }

    public boolean addBmLayerBelow(long j, long j2, int i3, int i10) {
        return nativeAddBmLayerBelow(this.f19076b, j, j2, i3, i10);
    }

    public void addItemData(Bundle bundle, boolean z10) {
        if (b()) {
            this.f19075a.submit(new r(this, bundle, z10));
        }
    }

    public long addLayer(int i3, int i10, String str) {
        long jNativeAddLayer = nativeAddLayer(this.f19076b, i3, i10, str);
        this.f19078e.remove(Long.valueOf(jNativeAddLayer));
        return jNativeAddLayer;
    }

    public void addOneOverlayItem(Bundle bundle) {
        if (b()) {
            this.f19075a.submit(new d(this, bundle));
        }
    }

    public void addOverlayItems(Bundle[] bundleArr, int i3) {
        if (b()) {
            this.f19075a.submit(new e(this, bundleArr, i3));
        }
    }

    public void addPopupData(Bundle bundle) {
        nativeAddPopupData(this.f19076b, bundle);
    }

    public void addRtPopData(Bundle bundle) {
        nativeAddRtPopData(this.f19076b, bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        long j = this.f19076b;
        if (j != 0) {
            nativeAddStreetCustomMarker(j, bundle, bitmap);
        }
    }

    public void beginLocationLayerAnimation() {
        nativeBeginLocationLayerAnimation(this.f19076b);
    }

    public boolean cleanCache(int i3) {
        return nativeCleanCache(this.f19076b, i3);
    }

    public void clearHeatMapLayerCache(long j) {
        long j2 = this.f19076b;
        if (j2 != 0) {
            nativeClearHeatMapLayerCache(j2, j);
        }
    }

    public void clearLayer(long j) {
        if (b()) {
            this.f19075a.submit(new p(this, j));
        }
    }

    public void clearLocationLayerData(Bundle bundle) {
        nativeClearLocationLayerData(this.f19076b, bundle);
    }

    public void clearMistmapLayer() {
        nativeClearMistmapLayer(this.f19076b);
    }

    public void clearSDKLayer(long j) {
        if (b()) {
            this.f19075a.submit(new o(this, j));
        }
    }

    public void clearUniversalLayer() {
        nativeClearUniversalLayer(this.f19076b);
    }

    public boolean closeCache() {
        return nativeCloseCache(this.f19076b);
    }

    public void closeParticleEffect(String str) {
        nativeCloseParticleEffect(this.f19076b, str);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        long jNativeCreate = nativeCreate();
        this.f19076b = jNativeCreate;
        nativeInitLayerCallback(jNativeCreate);
        return this.f19076b;
    }

    public long createByDuplicate(long j) {
        long jNativeCreateDuplicate = nativeCreateDuplicate(j);
        this.f19076b = jNativeCreateDuplicate;
        if (jNativeCreateDuplicate != 0) {
            nativeInitLayerCallback(jNativeCreateDuplicate);
        }
        return this.f19076b;
    }

    public long createDuplicate() {
        return nativeCreateDuplicate(this.f19076b);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.f19076b == 0) {
            return 0;
        }
        this.c = true;
        a();
        int iNativeRelease = nativeRelease(this.f19076b);
        this.f19076b = 0L;
        return iNativeRelease;
    }

    public int draw() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeDraw(j);
        }
        return 0;
    }

    public void enablePOIAnimation(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeEnablePOIAnimation(j, z10);
        }
    }

    public void entrySearchTopic(int i3, String str, String str2) {
        long j = this.f19076b;
        if (j != 0) {
            nativeEntrySearchTopic(j, i3, str, str2);
        }
    }

    public void exitSearchTopic() {
        long j = this.f19076b;
        if (j != 0) {
            nativeExitSearchTopic(j);
        }
    }

    public void focusTrafficUGCLabel() {
        nativeFocusTrafficUGCLabel(this.f19076b);
    }

    public String geoPt3ToScrPoint(int i3, int i10, int i11) {
        return nativeGeoPt3ToScrPoint(this.f19076b, i3, i10, i11);
    }

    public String geoPtToScrPoint(int i3, int i10) {
        return nativeGeoPtToScrPoint(this.f19076b, i3, i10);
    }

    public boolean get3DModelEnable() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGet3DModelEnable(j);
        }
        return false;
    }

    public float getAdapterZoomUnitsEx() {
        return nativeGetAdapterZoomUnitsEx(this.f19076b);
    }

    public int getCacheSize(int i3) {
        return nativeGetCacheSize(this.f19076b, i3);
    }

    public String getCityInfoByID(int i3) {
        return nativeGetCityInfoByID(this.f19076b, i3);
    }

    public boolean getDEMEnable() {
        long j = this.f19076b;
        if (j == 0) {
            return false;
        }
        nativeGetDEMEnable(j);
        return false;
    }

    public boolean getDrawHouseHeightEnable() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetDrawHouseHeightEnable(j);
        }
        return false;
    }

    public Bundle getDrawingMapStatus() {
        return nativeGetDrawingMapStatus(this.f19076b);
    }

    public float getFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return nativeGetFZoomToBoundF(this.f19076b, bundle, bundle2);
    }

    public String getFocusedBaseIndoorMapInfo() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetFocusedBaseIndoorMapInfo(j);
        }
        return null;
    }

    public int getFontSizeLevel() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetFontSizeLevel(j);
        }
        return 1;
    }

    public long getLayerIDByTag(String str) {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetLayerIDByTag(j, str);
        }
        return 0L;
    }

    public boolean getMapBarData(Bundle bundle) {
        return nativeGetMapBarData(this.f19076b, bundle);
    }

    public int getMapLanguage() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetMapLanguage(j);
        }
        return 0;
    }

    public int getMapRenderType() {
        return nativeGetMapRenderType(this.f19076b);
    }

    public int getMapScene() {
        return nativeGetMapScene(this.f19076b);
    }

    public Bundle getMapStatus(boolean z10) {
        return nativeGetMapStatus(this.f19076b, z10);
    }

    public Bundle getMapStatusLimits() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetMapStatusLimits(j);
        }
        return null;
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetMapStatusLimitsLevel(j, iArr);
        }
        return false;
    }

    public int getMapTheme() {
        return nativeGetMapTheme(this.f19076b);
    }

    public long getNativeMapPointer() {
        return this.f19076b;
    }

    public String getNearlyObjID(long j, int i3, int i10, int i11) throws Throwable {
        NABaseMap nABaseMap;
        ReadWriteLock readWriteLock;
        boolean zTryLock = false;
        try {
            zTryLock = this.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock) {
                if (a(j)) {
                    if (zTryLock) {
                        readWriteLock = this.f19077d;
                    }
                    return "";
                }
                nABaseMap = this;
                try {
                    String strNativeGetNearlyObjID = nABaseMap.nativeGetNearlyObjID(this.f19076b, j, i3, i10, i11);
                    if (zTryLock) {
                        nABaseMap.f19077d.readLock().unlock();
                    }
                    return strNativeGetNearlyObjID;
                } catch (Exception unused) {
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    if (!zTryLock) {
                        throw th2;
                    }
                    nABaseMap.f19077d.readLock().unlock();
                    throw th2;
                }
                if (zTryLock) {
                    nABaseMap.f19077d.readLock().unlock();
                }
                return "";
            }
            if (!zTryLock) {
                return "";
            }
            readWriteLock = this.f19077d;
            readWriteLock.readLock().unlock();
            return "";
        } catch (Exception unused2) {
            nABaseMap = this;
        } catch (Throwable th3) {
            th = th3;
            nABaseMap = this;
        }
    }

    public boolean getPoiTagEnable(int i3) {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetPoiTagEnable(j, i3);
        }
        return false;
    }

    public void getProjectMatrix(float[] fArr) {
        long j = this.f19076b;
        if (j != 0) {
            nativeGetProjectionMatrix(j, fArr);
        }
    }

    public String getProjectionPt(String str) {
        return nativeGetProjectionPt(this.f19076b, str);
    }

    public int getScaleLevel(int i3, int i10) {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetScaleLevel(j, i3, i10);
        }
        return -1;
    }

    public int getSkyboxStyle() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeGetSkyboxStyle(j);
        }
        return 0;
    }

    public int getVMPMapCityInfo(Bundle bundle) {
        return nativeGetVMPMapCityInfo(this.f19076b, bundle);
    }

    public void getViewMatrix(float[] fArr) {
        long j = this.f19076b;
        if (j != 0) {
            nativeGetViewMatrix(j, fArr);
        }
    }

    public float getZoomToBound(Bundle bundle, int i3, int i10) {
        return nativeGetZoomToBound(this.f19076b, bundle, i3, i10);
    }

    public float getZoomToBoundF(Bundle bundle) {
        return nativeGetZoomToBoundF(this.f19076b, bundle);
    }

    public boolean importMapTheme(int i3) {
        return nativeImportMapTheme(this.f19076b, i3);
    }

    public boolean init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11) {
        long j = this.f19076b;
        return j != 0 && nativeInit(j, str, str2, str3, str4, str5, str6, str7, i3, i10, i11, i12, i13, i14, i15, z10, z11);
    }

    public boolean initCustomStyle(String str, String str2) {
        if (!b()) {
            return false;
        }
        this.f19075a.submit(new i(this, str, str2));
        return true;
    }

    public void initHeatMapData(long j, Bundle bundle) {
        long j2 = this.f19076b;
        if (j2 != 0) {
            nativeInitHeatMapData(j2, j, bundle);
        }
    }

    public boolean initWithOptions(Bundle bundle, boolean z10) {
        long j = this.f19076b;
        return j != 0 && nativeInitWithBundle(j, bundle, z10);
    }

    public boolean isAnimationRunning() {
        return nativeIsAnimationRunning(this.f19076b);
    }

    public boolean isBaseIndoorMapMode() {
        long j = this.f19076b;
        return j != 0 && nativeIsBaseIndoorMapMode(j);
    }

    public boolean isEnableIndoor3D() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeIsEnableIndoor3D(j);
        }
        return true;
    }

    public boolean isNaviMode() {
        return nativeIsNaviMode(this.f19076b);
    }

    public boolean isPointInFocusBarBorder(double d10, double d11, double d12) {
        long j = this.f19076b;
        return j != 0 && nativeIsPointInFocusBarBorder(j, d10, d11, d12);
    }

    public boolean isPointInFocusIDRBorder(double d10, double d11) {
        long j = this.f19076b;
        return j != 0 && nativeIsPointInFocusIDRBorder(j, d10, d11);
    }

    public boolean isStreetArrowShown() {
        return nativeIsStreetArrowShown(this.f19076b);
    }

    public boolean isStreetCustomMarkerShown() {
        return nativeIsStreetCustomMarkerShown(this.f19076b);
    }

    public boolean isStreetPOIMarkerShown() {
        long j = this.f19076b;
        return j != 0 && nativeIsStreetPOIMarkerShown(j);
    }

    public boolean isStreetRoadClickable() {
        return nativeIsStreetRoadClickable(this.f19076b);
    }

    public boolean layersIsShow(long j) throws Throwable {
        boolean zTryLock;
        boolean z10 = false;
        try {
            zTryLock = this.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock) {
                try {
                    if (a(j)) {
                        if (zTryLock) {
                        }
                        return false;
                    }
                    boolean zNativeLayersIsShow = nativeLayersIsShow(this.f19076b, j);
                    if (zTryLock) {
                        this.f19077d.readLock().unlock();
                    }
                    return zNativeLayersIsShow;
                } catch (Exception unused) {
                    if (zTryLock) {
                        this.f19077d.readLock().unlock();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    z10 = zTryLock;
                    if (z10) {
                        this.f19077d.readLock().unlock();
                    }
                    throw th;
                }
            }
            if (!zTryLock) {
                return false;
            }
            this.f19077d.readLock().unlock();
            return false;
        } catch (Exception unused2) {
            zTryLock = false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean moveLayerBelowTo(long j, int i3) {
        long j2 = this.f19076b;
        if (j2 != 0) {
            return nativeMoveLayerBelowTo(j2, j, i3);
        }
        return false;
    }

    public void moveToScrPoint(int i3, int i10) {
        nativeMoveToScrPoint(this.f19076b, i3, i10);
    }

    public native void nativeAddOneOverlayItem(long j, Bundle bundle);

    public native void nativeAddOverlayItems(long j, Bundle[] bundleArr, int i3);

    public native boolean nativeAddTileOverlay(long j, Bundle bundle);

    public native boolean nativeCleanSDKTileDataCache(long j, long j2);

    public native void nativeRemoveOneOverlayItem(long j, Bundle bundle);

    public native void nativeUpdateOneOverlayItem(long j, Bundle bundle);

    public native boolean nativeUpdateSDKTile(long j, Bundle bundle);

    public void onBackground() {
        long j = this.f19076b;
        if (j != 0) {
            nativeOnBackground(j);
        }
    }

    public void onForeground() {
        long j = this.f19076b;
        if (j != 0) {
            nativeOnForeground(j);
        }
    }

    public String onHotcityGet() {
        return nativeOnHotcityGet(this.f19076b);
    }

    public void onPause() {
        long j = this.f19076b;
        if (j != 0) {
            nativeOnPause(j);
        }
    }

    public boolean onRecordAdd(int i3) {
        return nativeOnRecordAdd(this.f19076b, i3);
    }

    public String onRecordGetAll() {
        return nativeOnRecordGetAll(this.f19076b);
    }

    public String onRecordGetAt(int i3) {
        return nativeOnRecordGetAt(this.f19076b, i3);
    }

    public boolean onRecordImport(boolean z10, boolean z11) {
        return nativeOnRecordImport(this.f19076b, z10, z11);
    }

    public boolean onRecordReload(int i3, boolean z10) {
        return nativeOnRecordReload(this.f19076b, i3, z10);
    }

    public boolean onRecordRemove(int i3, boolean z10) {
        return nativeOnRecordRemove(this.f19076b, i3, z10);
    }

    public boolean onRecordStart(int i3, boolean z10, int i10) {
        return nativeOnRecordStart(this.f19076b, i3, z10, i10);
    }

    public boolean onRecordSuspend(int i3, boolean z10, int i10) {
        return nativeOnRecordSuspend(this.f19076b, i3, z10, i10);
    }

    public void onResume() {
        long j = this.f19076b;
        if (j != 0) {
            nativeOnResume(j);
        }
    }

    public String onSchcityGet(String str) {
        return nativeOnSchcityGet(this.f19076b, str);
    }

    public boolean onUsrcityMsgInterval(int i3) {
        return nativeOnUsrcityMsgInterval(this.f19076b, i3);
    }

    public int onWifiRecordAdd(int i3) {
        return nativeOnWifiRecordAdd(this.f19076b, i3);
    }

    public boolean performAction(String str) {
        return nativePerformAction(this.f19076b, str);
    }

    public void recycleMemory(int i3) {
        long j = this.f19076b;
        if (j != 0) {
            nativeRecycleMemory(j, i3);
        }
    }

    public void removeBmLayer(long j) {
        nativeRemoveBmLayer(this.f19076b, j);
    }

    public boolean removeItemData(Bundle bundle) {
        if (!b()) {
            return false;
        }
        this.f19075a.submit(new c(this, bundle));
        return true;
    }

    public void removeLayer(long j) {
        if (b()) {
            this.f19075a.submit(new m(this, j));
        }
    }

    public void removeOneOverlayItem(Bundle bundle) {
        if (b()) {
            this.f19075a.submit(new g(this, bundle));
        }
    }

    public void removeOneOverlayItems(Bundle[] bundleArr) {
        if (bundleArr == null || !b()) {
            return;
        }
        this.f19075a.submit(new h(this, bundleArr));
    }

    public void removeStreetAllCustomMarker() {
        nativeRemoveStreetAllCustomMarker(this.f19076b);
    }

    public void removeStreetCustomMaker(String str) {
        nativeRemoveStreetCustomMaker(this.f19076b, str);
    }

    public void renderInit(int i3, int i10, Surface surface, int i11) {
        long j = this.f19076b;
        if (j != 0) {
            nativeRenderInit(j, i3, i10, surface, i11);
        }
    }

    @Deprecated
    public int renderRender() {
        long j = this.f19076b;
        if (j != 0) {
            return nativeDraw(j);
        }
        return 0;
    }

    public void renderResize(int i3, int i10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeRenderResize(j, i3, i10);
        }
    }

    public void resetImageRes() {
        long j = this.f19076b;
        if (j != 0) {
            nativeResetImageRes(j);
        }
    }

    public boolean resumeCache() {
        return nativeResumeCache(this.f19076b);
    }

    public boolean saveCache() {
        try {
            return nativeSaveCache(this.f19076b);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void saveScreenToLocal(String str, String str2) {
        nativeSaveScreenToLocal(this.f19076b, str, str2);
    }

    public String scrPtToGeoPoint(int i3, int i10) {
        return nativeScrPtToGeoPoint(this.f19076b, i3, i10);
    }

    public void set3DModelEnable(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSet3DModelEnable(j, z10);
        }
    }

    public void setAllStreetCustomMarkerVisibility(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetAllStreetCustomMarkerVisibility(j, z10);
        }
    }

    public void setBackgroundColor(int i3) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetBackgroundColor(j, i3);
        }
    }

    public void setCallback(ae aeVar) {
        BaseMapCallback.setMapCallback(this.f19076b, aeVar);
    }

    public void setCustomStyleEnable(boolean z10) {
        if (b()) {
            this.f19075a.submit(new j(this, z10));
        }
    }

    public void setDEMEnable(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetDEMEnable(j, z10);
        }
    }

    public void setDpiScale(float f10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetDpiScale(j, f10);
        }
    }

    public void setDrawHouseHeightEnable(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetDrawHouseHeightEnable(j, z10);
        }
    }

    public void setEnableIndoor3D(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetEnableIndoor3D(j, z10);
        }
    }

    public void setFocus(long j, long j2, boolean z10, Bundle bundle) {
        if (b()) {
            this.f19075a.submit(new q(this, j, j2, z10, bundle));
        }
    }

    public void setFontSizeLevel(int i3) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetFontSizeLevel(j, i3);
        }
    }

    public void setHeatMapFrameAnimationIndex(long j, int i3) {
        long j2 = this.f19076b;
        if (j2 != 0) {
            nativeSetHeatMapFrameAnimationIndex(j2, j, i3);
        }
    }

    public boolean setItsPreTime(int i3, int i10, int i11) {
        return nativeSetItsPreTime(this.f19076b, i3, i10, i11);
    }

    public boolean setLayerSceneMode(long j, int i3) {
        return nativeSetLayerSceneMode(this.f19076b, j, i3);
    }

    public void setLayersClickable(long j, boolean z10) {
        if (b()) {
            this.f19075a.submit(new k(this, j, z10));
        }
    }

    public void setLocationLayerData(Bundle bundle) {
        nativeSetLocationLayerData(this.f19076b, bundle);
    }

    public int setMapControlMode(int i3) {
        return nativeSetMapControlMode(this.f19076b, i3);
    }

    public void setMapLanguage(int i3) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetMapLanguage(j, i3);
        }
    }

    public void setMapScene(int i3) {
        nativeSetMapScene(this.f19076b, i3);
    }

    public void setMapStatus(Bundle bundle) {
        nativeSetMapStatus(this.f19076b, bundle);
    }

    public void setMapStatusLimits(Bundle bundle) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetMapStatusLimits(j, bundle);
        }
    }

    public boolean setMapStatusLimitsLevel(int i3, int i10) {
        long j = this.f19076b;
        if (j != 0) {
            return nativeSetMapStatusLimitsLevel(j, i3, i10);
        }
        return false;
    }

    public boolean setMapTheme(int i3, Bundle bundle) {
        return nativeSetMapTheme(this.f19076b, i3, bundle);
    }

    public boolean setMapThemeScene(int i3, int i10, Bundle bundle) {
        return nativeSetMapThemeScene(this.f19076b, i3, i10, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetMaxAndMinZoomLevel(j, bundle);
        }
    }

    public void setNewMapStatus(Bundle bundle) {
        nativeNewSetMapStatus(this.f19076b, bundle);
    }

    public void setPoiTagEnable(int i3, boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetPoiTagEnable(j, i3, z10);
        }
    }

    public void setRecommendPOIScene(int i3) {
        nativeSetRecommendPOIScene(this.f19076b, i3);
    }

    public void setSkyboxStyle(int i3) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetSkyboxStyle(j, i3);
        }
    }

    public void setStreetArrowShow(boolean z10) {
        nativeSetStreetArrowShow(this.f19076b, z10);
    }

    public void setStreetMarkerClickable(String str, boolean z10) {
        nativeSetStreetMarkerClickable(this.f19076b, str, z10);
    }

    public void setStreetRoadClickable(boolean z10) {
        nativeSetStreetRoadClickable(this.f19076b, z10);
    }

    public void setStyleMode(int i3) {
        nativeSetStyleMode(this.f19076b, i3);
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z10, String str) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSetTargetStreetCustomMarkerVisibility(j, z10, str);
        }
    }

    public boolean setTestSwitch(boolean z10) {
        return nativeSetTestSwitch(this.f19076b, z10);
    }

    public void setTrafficUGCData(String str) {
        nativeSetTrafficUGCData(this.f19076b, str);
    }

    public void setUniversalFilter(String str) {
        nativeSetUniversalFilter(this.f19076b, str);
    }

    public void showBaseIndoorMap(boolean z10) {
        nativeShowBaseIndoorMap(this.f19076b, z10);
    }

    public void showFootMarkGrid(boolean z10, String str) {
        long j = this.f19076b;
        if (j != 0) {
            nativeShowFootMarkGrid(j, z10, str);
        }
    }

    public void showHotMap(boolean z10, int i3) {
        nativeShowHotMap(this.f19076b, z10, i3);
    }

    public void showLayers(long j, boolean z10) {
        if (b()) {
            this.f19075a.submit(new b(this, j, z10));
        }
    }

    public void showMistMap(boolean z10, String str) {
        nativeShowMistMap(this.f19076b, z10, str);
    }

    public boolean showParticleEffect(int i3) {
        return nativeShowParticleEffect(this.f19076b, i3);
    }

    public boolean showParticleEffectByName(String str, boolean z10) {
        return nativeShowParticleEffectByName(this.f19076b, str, z10);
    }

    public boolean showParticleEffectByType(int i3) {
        return nativeShowParticleEffectByType(this.f19076b, i3);
    }

    public void showSatelliteMap(boolean z10) {
        nativeShowSatelliteMap(this.f19076b, z10);
    }

    public void showStreetPOIMarker(boolean z10) {
        long j = this.f19076b;
        if (j != 0) {
            nativeShowStreetPOIMarker(j, z10);
        }
    }

    public void showStreetRoadMap(boolean z10) {
        nativeShowStreetRoadMap(this.f19076b, z10);
    }

    public void showTrafficMap(boolean z10) {
        nativeShowTrafficMap(this.f19076b, z10);
    }

    public void showTrafficUGCMap(boolean z10) {
        nativeShowTrafficUGCMap(this.f19076b, z10);
    }

    public void showUniversalLayer(Bundle bundle) {
        nativeShowUniversalLayer(this.f19076b, bundle);
    }

    public void startHeatMapFrameAnimation(long j) {
        long j2 = this.f19076b;
        if (j2 != 0) {
            nativeStartHeatMapFrameAnimation(j2, j);
        }
    }

    public void startIndoorAnimation() {
        nativeStartIndoorAnimation(this.f19076b);
    }

    public void stopHeatMapFrameAnimation(long j) {
        long j2 = this.f19076b;
        if (j2 != 0) {
            nativeStopHeatMapFrameAnimation(j2, j);
        }
    }

    public void surfaceDestroyed(Surface surface) {
        long j = this.f19076b;
        if (j != 0) {
            nativeSurfaceDestroyed(j, surface);
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        return nativeSwitchBaseIndoorMapFloor(this.f19076b, str, str2);
    }

    public boolean switchLayer(long j, long j2) {
        if (!b()) {
            return false;
        }
        this.f19075a.submit(new n(this, j, j2));
        return true;
    }

    public void unFocusTrafficUGCLabel() {
        nativeUnFocusTrafficUGCLabel(this.f19076b);
    }

    public void updateBaseLayers() {
        nativeUpdateBaseLayers(this.f19076b);
    }

    public void updateDrawFPS() {
        long j = this.f19076b;
        if (j != 0) {
            nativeUpdateDrawFPS(j);
        }
    }

    public void updateFootMarkGrid() {
        nativeUpdateFootMarkGrid(this.f19076b);
    }

    public void updateLayers(long j) {
        if (b()) {
            this.f19075a.submit(new l(this, j));
        }
    }

    public void updateOneOverlayItem(Bundle bundle) {
        if (b()) {
            this.f19075a.submit(new f(this, bundle));
        }
    }

    public String worldPointToScreenPoint(float f10, float f11, float f12) {
        return nativeworldPointToScreenPoint(this.f19076b, f10, f11, f12);
    }

    public float getZoomToBound(long j, Bundle bundle, int i3, int i10) {
        return nativeGetZoomToBound(j, bundle, i3, i10);
    }

    public void showHotMap(boolean z10, int i3, String str) {
        nativeShowHotMapWithUid(this.f19076b, z10, i3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        return (this.f19075a.isShutdown() || this.f19075a.isTerminated()) ? false : true;
    }

    private void a() {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.f19075a;
            if (threadPoolExecutor != null) {
                if (threadPoolExecutor.getQueue() != null) {
                    this.f19075a.getQueue().clear();
                }
                this.f19075a.shutdown();
                this.f19075a.awaitTermination(100L, TimeUnit.MILLISECONDS);
                this.f19075a.shutdownNow();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(long j) {
        return this.f19078e.contains(Long.valueOf(j)) && j != 0;
    }

    @Deprecated
    public void renderDone() {
    }
}
