package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AppBaseMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NABaseMap f19072b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f19071a = 0;
    private final ReadWriteLock c = new ReentrantReadWriteLock(true);

    public AppBaseMap() {
        this.f19072b = null;
        this.f19072b = new NABaseMap();
    }

    public static void renderClearShaderCache(String str) {
        NABaseMap.renderClearShaderCache(str);
    }

    public void AddItemData(Bundle bundle) {
        AddItemData(bundle, false);
    }

    public long AddLayer(int i3, int i10, String str) {
        return this.f19072b.addLayer(i3, i10, str);
    }

    public void AddPopupData(Bundle bundle) {
        this.f19072b.addPopupData(bundle);
    }

    public void AddRtPopData(Bundle bundle) {
        this.f19072b.addRtPopData(bundle);
    }

    public void AddStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (this.f19071a != 0) {
            this.f19072b.addStreetCustomMarker(bundle, bitmap);
        }
    }

    public void BeginLocationLayerAnimation() {
        this.f19072b.beginLocationLayerAnimation();
    }

    public boolean CleanCache(int i3) {
        return this.f19072b.cleanCache(i3);
    }

    public void ClearLayer(long j) {
        this.f19072b.clearLayer(j);
    }

    public void ClearLocationLayerData(Bundle bundle) {
        this.f19072b.clearLocationLayerData(bundle);
    }

    public void ClearMistmapLayer() {
        this.f19072b.clearMistmapLayer();
    }

    public void ClearSDKLayer(long j) {
        this.f19072b.clearSDKLayer(j);
    }

    public boolean CloseCache() {
        return this.f19072b.closeCache();
    }

    public boolean Create() {
        try {
            this.c.writeLock().lock();
            this.f19071a = this.f19072b.create();
            return true;
        } finally {
            this.c.writeLock().unlock();
        }
    }

    public boolean CreateByDuplicate(long j) {
        long jCreateByDuplicate = this.f19072b.createByDuplicate(j);
        this.f19071a = jCreateByDuplicate;
        return jCreateByDuplicate != 0;
    }

    public long CreateDuplicate() {
        return this.f19072b.createDuplicate();
    }

    public int Draw() {
        if (this.f19071a != 0) {
            return this.f19072b.draw();
        }
        return 0;
    }

    public String GeoPtToScrPoint(int i3, int i10) {
        return this.f19072b.geoPtToScrPoint(i3, i10);
    }

    public float GetAdapterZoomUnitsEx() {
        return this.f19072b.getAdapterZoomUnitsEx();
    }

    public int GetCacheSize(int i3) {
        return this.f19072b.getCacheSize(i3);
    }

    public String GetCityInfoByID(int i3) {
        return this.f19072b.getCityInfoByID(i3);
    }

    public Bundle GetDrawingMapStatus() {
        return this.f19072b.getDrawingMapStatus();
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return this.f19072b.getFZoomToBoundF(bundle, bundle2);
    }

    public String GetFocusedBaseIndoorMapInfo() {
        if (this.f19071a != 0) {
            return this.f19072b.getFocusedBaseIndoorMapInfo();
        }
        return null;
    }

    public long GetId() {
        return this.f19071a;
    }

    public int GetMapRenderType() {
        return this.f19072b.getMapRenderType();
    }

    public Bundle GetMapStatus(boolean z10) {
        return this.f19072b.getMapStatus(z10);
    }

    public String GetNearlyObjID(long j, int i3, int i10, int i11) {
        return this.f19072b.getNearlyObjID(j, i3, i10, i11);
    }

    public int GetVMPMapCityInfo(Bundle bundle) {
        return this.f19072b.getVMPMapCityInfo(bundle);
    }

    public float GetZoomToBound(Bundle bundle, int i3, int i10) {
        return this.f19072b.getZoomToBound(bundle, i3, i10);
    }

    public float GetZoomToBoundF(Bundle bundle) {
        return this.f19072b.getZoomToBoundF(bundle);
    }

    @Deprecated
    public boolean Init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11) {
        return this.f19071a != 0 && this.f19072b.init(str, str2, str3, str4, str5, str6, str7, i3, i10, i11, i12, i13, i14, i15, z10, z11);
    }

    public boolean IsBaseIndoorMapMode() {
        return this.f19071a != 0 && this.f19072b.isBaseIndoorMapMode();
    }

    public boolean IsPointInFocusBarBorder(double d10, double d11, double d12) {
        return this.f19071a != 0 && this.f19072b.isPointInFocusBarBorder(d10, d11, d12);
    }

    public boolean IsPointInFocusIDRBorder(double d10, double d11) {
        return this.f19071a != 0 && this.f19072b.isPointInFocusIDRBorder(d10, d11);
    }

    public boolean IsStreetArrowShown() {
        return this.f19072b.isStreetArrowShown();
    }

    public boolean IsStreetCustomMarkerShown() {
        return this.f19072b.isStreetCustomMarkerShown();
    }

    public boolean IsStreetPOIMarkerShown() {
        return this.f19071a != 0 && this.f19072b.isStreetPOIMarkerShown();
    }

    public boolean IsStreetRoadClickable() {
        return this.f19072b.isStreetRoadClickable();
    }

    public boolean LayersIsShow(long j) {
        return this.f19072b.layersIsShow(j);
    }

    public void MoveToScrPoint(int i3, int i10) {
        this.f19072b.moveToScrPoint(i3, i10);
    }

    public void OnBackground() {
        try {
            this.c.readLock().lock();
            if (this.f19071a != 0) {
                this.f19072b.onBackground();
            }
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void OnForeground() {
        try {
            this.c.readLock().lock();
            if (this.f19071a != 0) {
                this.f19072b.onForeground();
            }
        } finally {
            this.c.readLock().unlock();
        }
    }

    public String OnHotcityGet() {
        return this.f19072b.onHotcityGet();
    }

    public void OnPause() {
        try {
            this.c.readLock().lock();
            if (this.f19071a != 0) {
                this.f19072b.onPause();
            }
        } finally {
            this.c.readLock().unlock();
        }
    }

    public boolean OnRecordAdd(int i3) {
        return this.f19072b.onRecordAdd(i3);
    }

    public String OnRecordGetAll() {
        return this.f19072b.onRecordGetAll();
    }

    public String OnRecordGetAt(int i3) {
        return this.f19072b.onRecordGetAt(i3);
    }

    public boolean OnRecordImport(boolean z10, boolean z11) {
        return this.f19072b.onRecordImport(z10, z11);
    }

    public boolean OnRecordReload(int i3, boolean z10) {
        return this.f19072b.onRecordReload(i3, z10);
    }

    public boolean OnRecordRemove(int i3, boolean z10) {
        return this.f19072b.onRecordRemove(i3, z10);
    }

    public boolean OnRecordStart(int i3, boolean z10, int i10) {
        return this.f19072b.onRecordStart(i3, z10, i10);
    }

    public boolean OnRecordSuspend(int i3, boolean z10, int i10) {
        return this.f19072b.onRecordSuspend(i3, z10, i10);
    }

    public void OnResume() {
        try {
            this.c.readLock().lock();
            if (this.f19071a != 0) {
                this.f19072b.onResume();
            }
        } finally {
            this.c.readLock().unlock();
        }
    }

    public String OnSchcityGet(String str) {
        return this.f19072b.onSchcityGet(str);
    }

    public boolean OnUsrcityMsgInterval(int i3) {
        return this.f19072b.onUsrcityMsgInterval(i3);
    }

    public int OnWifiRecordAdd(int i3) {
        return this.f19072b.onWifiRecordAdd(i3);
    }

    public boolean Release() {
        ReadWriteLock readWriteLock;
        Lock lockWriteLock;
        try {
            this.c.writeLock().lock();
            long j = this.f19071a;
            if (j == 0) {
                return false;
            }
            BaseMapCallback.release(j);
            this.f19072b.dispose();
            this.f19071a = 0L;
            return true;
        } finally {
            this.c.writeLock().unlock();
        }
    }

    public boolean RemoveItemData(Bundle bundle) {
        return this.f19072b.removeItemData(bundle);
    }

    public void RemoveLayer(long j) {
        this.f19072b.removeLayer(j);
    }

    public void RemoveStreetAllCustomMarker() {
        this.f19072b.removeStreetAllCustomMarker();
    }

    public void RemoveStreetCustomMaker(String str) {
        this.f19072b.removeStreetCustomMaker(str);
    }

    public void ResetImageRes() {
        if (this.f19071a != 0) {
            this.f19072b.resetImageRes();
        }
    }

    public boolean ResumeCache() {
        return this.f19072b.resumeCache();
    }

    public boolean SaveCache() {
        try {
            return this.f19072b.saveCache();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void SaveScreenToLocal(String str, String str2) {
        this.f19072b.saveScreenToLocal(str, str2);
    }

    public String ScrPtToGeoPoint(int i3, int i10) {
        return this.f19072b.scrPtToGeoPoint(i3, i10);
    }

    public void SetAllStreetCustomMarkerVisibility(boolean z10) {
        if (this.f19071a != 0) {
            this.f19072b.setAllStreetCustomMarkerVisibility(z10);
        }
    }

    public boolean SetCallback(a aVar) {
        if (aVar == null) {
            return false;
        }
        long j = this.f19071a;
        return j != 0 && BaseMapCallback.setMapCallback(j, aVar);
    }

    public void SetFocus(long j, long j2, boolean z10, Bundle bundle) {
        this.f19072b.setFocus(j, j2, z10, bundle);
    }

    public boolean SetItsPreTime(int i3, int i10, int i11) {
        return this.f19072b.setItsPreTime(i3, i10, i11);
    }

    public boolean SetLayerSceneMode(long j, int i3) {
        return this.f19072b.setLayerSceneMode(j, i3);
    }

    public void SetLayersClickable(long j, boolean z10) {
        this.f19072b.setLayersClickable(j, z10);
    }

    public void SetLocationLayerData(Bundle bundle) {
        this.f19072b.setLocationLayerData(bundle);
    }

    public int SetMapControlMode(int i3) {
        return this.f19072b.setMapControlMode(i3);
    }

    public void SetMapStatus(Bundle bundle) {
        this.f19072b.setMapStatus(bundle);
    }

    public void SetNewMapStatus(Bundle bundle) {
        this.f19072b.setNewMapStatus(bundle);
    }

    public boolean SetSDKLayerCallback(com.baidu.mapsdkplatform.comjni.a.a.a aVar) {
        if (aVar == null) {
            return false;
        }
        long j = this.f19071a;
        return j != 0 && BaseMapCallback.setMapSDKCallback(j, aVar);
    }

    public void SetStreetArrowShow(boolean z10) {
        this.f19072b.setStreetArrowShow(z10);
    }

    public void SetStreetMarkerClickable(String str, boolean z10) {
        this.f19072b.setStreetMarkerClickable(str, z10);
    }

    public void SetStreetRoadClickable(boolean z10) {
        this.f19072b.setStreetRoadClickable(z10);
    }

    public void SetStyleMode(int i3) {
        this.f19072b.setStyleMode(i3);
    }

    public void SetTargetStreetCustomMarkerVisibility(boolean z10, String str) {
        if (this.f19071a != 0) {
            this.f19072b.setTargetStreetCustomMarkerVisibility(z10, str);
        }
    }

    public void ShowBaseIndoorMap(boolean z10) {
        this.f19072b.showBaseIndoorMap(z10);
    }

    public void ShowHotMap(boolean z10, int i3) {
        this.f19072b.showHotMap(z10, i3);
    }

    public void ShowLayers(long j, boolean z10) {
        if (this.f19071a != 0) {
            this.f19072b.showLayers(j, z10);
        }
    }

    public void ShowMistMap(boolean z10, String str) {
        this.f19072b.showMistMap(z10, str);
    }

    public void ShowSatelliteMap(boolean z10) {
        this.f19072b.showSatelliteMap(z10);
    }

    public void ShowStreetPOIMarker(boolean z10) {
        if (this.f19071a != 0) {
            this.f19072b.showStreetPOIMarker(z10);
        }
    }

    public void ShowStreetRoadMap(boolean z10) {
        this.f19072b.showStreetRoadMap(z10);
    }

    public void ShowTrafficMap(boolean z10) {
        this.f19072b.showTrafficMap(z10);
    }

    public void StartIndoorAnimation() {
        this.f19072b.startIndoorAnimation();
    }

    public boolean SwitchBaseIndoorMapFloor(String str, String str2) {
        return this.f19072b.switchBaseIndoorMapFloor(str, str2);
    }

    public boolean SwitchLayer(long j, long j2) {
        return this.f19072b.switchLayer(j, j2);
    }

    public void UpdateLayers(long j) {
        this.f19072b.updateLayers(j);
    }

    public boolean addBmLayerBelow(long j, long j2, int i3, int i10) {
        return this.f19072b.addBmLayerBelow(j, j2, i3, i10);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f19072b.addOneOverlayItem(bundle);
    }

    public void addOverlayItems(Bundle[] bundleArr, int i3) {
        this.f19072b.addOverlayItems(bundleArr, i3);
    }

    public boolean addSDKTileData(Bundle bundle) {
        return this.f19072b.nativeAddTileOverlay(this.f19071a, bundle);
    }

    public boolean cleanSDKTileDataCache(long j) {
        return this.f19072b.nativeCleanSDKTileDataCache(this.f19071a, j);
    }

    public void clearHeatMapLayerCache(long j) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHeatMapLayerCache(j);
    }

    public void clearUniversalLayer() {
        this.f19072b.clearUniversalLayer();
    }

    public void closeParticleEffect(String str) {
        this.f19072b.closeParticleEffect(str);
    }

    public void enablePOIAnimation(boolean z10) {
        try {
            this.c.readLock().lock();
            this.f19072b.enablePOIAnimation(z10);
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void entryFeedTopic(int i3, String str, String str2) {
        this.f19072b.entrySearchTopic(i3, str, str2);
    }

    public void entrySearchTopic(int i3) {
        this.f19072b.entrySearchTopic(i3, "", "");
    }

    public void exitSearchTopic() {
        this.f19072b.exitSearchTopic();
    }

    public void focusTrafficUGCLabel() {
        this.f19072b.focusTrafficUGCLabel();
    }

    public String geoPt3ToScrPoint(int i3, int i10, int i11) {
        return this.f19072b.geoPt3ToScrPoint(i3, i10, i11);
    }

    public boolean get3DModelEnable() {
        return this.f19072b.get3DModelEnable();
    }

    public boolean getDEMEnable() {
        return this.f19072b.getDEMEnable();
    }

    public boolean getDrawHouseHeightEnable() {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.getDrawHouseHeightEnable();
    }

    public int getFontSizeLevel() {
        return this.f19072b.getFontSizeLevel();
    }

    public long getLayerIDByTag(String str) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return 0L;
        }
        return nABaseMap.getLayerIDByTag(str);
    }

    public boolean getMapBarData(Bundle bundle) {
        return this.f19072b.getMapBarData(bundle);
    }

    public int getMapLanguage() {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return 0;
        }
        return nABaseMap.getMapLanguage();
    }

    public int getMapScene() {
        return this.f19072b.getMapScene();
    }

    public Bundle getMapStatusLimits() {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return null;
        }
        return nABaseMap.getMapStatusLimits();
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        return this.f19072b.getMapStatusLimitsLevel(iArr);
    }

    public int getMapTheme() {
        return this.f19072b.getMapTheme();
    }

    public boolean getPoiTagEnable(int i3) {
        return this.f19072b.getPoiTagEnable(i3);
    }

    public float[] getProjectionMatrix() {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getProjectMatrix(fArr);
        return fArr;
    }

    public String getProjectionPt(String str) {
        return this.f19072b.getProjectionPt(str);
    }

    public int getScaleLevel(int i3, int i10) {
        return this.f19072b.getScaleLevel(i3, i10);
    }

    public int getSkyboxStyle() {
        return this.f19072b.getSkyboxStyle();
    }

    public float[] getViewMatrix() {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getViewMatrix(fArr);
        return fArr;
    }

    public boolean importMapTheme(int i3) {
        return this.f19072b.importMapTheme(i3);
    }

    public boolean initCustomStyle(String str, String str2) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.initCustomStyle(str, str2);
    }

    public void initHeatMapData(long j, Bundle bundle) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.initHeatMapData(j, bundle);
    }

    public boolean initWithOptions(Bundle bundle, boolean z10) {
        return this.f19071a != 0 && this.f19072b.initWithOptions(bundle, z10);
    }

    public boolean isAnimationRunning() {
        return this.f19072b.isAnimationRunning();
    }

    public boolean isEnableIndoor3D() {
        return this.f19072b.isEnableIndoor3D();
    }

    public boolean isNaviMode() {
        return this.f19072b.isNaviMode();
    }

    public boolean moveLayerBelowTo(long j, int i3) {
        return this.f19072b.moveLayerBelowTo(j, i3);
    }

    public boolean performAction(String str) {
        return this.f19072b.performAction(str);
    }

    public void recycleMemory(int i3) {
        this.f19072b.recycleMemory(i3);
    }

    public boolean releaseFromOfflineMap() {
        ReadWriteLock readWriteLock;
        Lock lockWriteLock;
        try {
            this.c.writeLock().lock();
            if (this.f19071a == 0) {
                return false;
            }
            this.f19072b.dispose();
            this.f19071a = 0L;
            return true;
        } finally {
            this.c.writeLock().unlock();
        }
    }

    public void removeBmLayer(long j) {
        this.f19072b.removeBmLayer(j);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f19072b.removeOneOverlayItem(bundle);
    }

    public void removeOverlayItems(Bundle[] bundleArr) {
        this.f19072b.removeOneOverlayItems(bundleArr);
    }

    public void renderDone() {
        try {
            this.c.readLock().lock();
            this.f19072b.renderDone();
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void renderInit(int i3, int i10, Surface surface, int i11) {
        try {
            this.c.readLock().lock();
            this.f19072b.renderInit(i3, i10, surface, i11);
        } finally {
            this.c.readLock().unlock();
        }
    }

    public int renderRender() {
        try {
            this.c.readLock().lock();
            return this.f19072b.renderRender();
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void renderResize(int i3, int i10) {
        try {
            this.c.readLock().lock();
            this.f19072b.renderResize(i3, i10);
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void resize(int i3, int i10) {
        if (this.f19071a != 0) {
            this.f19072b.renderResize(i3, i10);
        }
    }

    public void set3DModelEnable(boolean z10) {
        this.f19072b.set3DModelEnable(z10);
    }

    public void setBackgroundColor(int i3) {
        this.f19072b.setBackgroundColor(i3);
    }

    public void setCustomStyleEnable(boolean z10) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setCustomStyleEnable(z10);
    }

    public void setDEMEnable(boolean z10) {
        this.f19072b.setDEMEnable(z10);
    }

    public void setDpiScale(float f10) {
        this.f19072b.setDpiScale(f10);
    }

    public void setDrawHouseHeightEnable(boolean z10) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setDrawHouseHeightEnable(z10);
    }

    public void setEnableIndoor3D(boolean z10) {
        this.f19072b.setEnableIndoor3D(z10);
    }

    public void setFontSizeLevel(int i3) {
        this.f19072b.setFontSizeLevel(i3);
    }

    public void setHeatMapFrameAnimationIndex(long j, int i3) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setHeatMapFrameAnimationIndex(j, i3);
    }

    public void setMapLanguage(int i3) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapLanguage(i3);
    }

    public void setMapScene(int i3) {
        this.f19072b.setMapScene(i3);
    }

    public void setMapStatusLimits(Bundle bundle) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapStatusLimits(bundle);
    }

    public boolean setMapStatusLimitsLevel(int i3, int i10) {
        return this.f19072b.setMapStatusLimitsLevel(i3, i10);
    }

    public boolean setMapTheme(int i3, Bundle bundle) {
        return this.f19072b.setMapTheme(i3, bundle);
    }

    public boolean setMapThemeScene(int i3, int i10, Bundle bundle) {
        return this.f19072b.setMapThemeScene(i3, i10, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMaxAndMinZoomLevel(bundle);
    }

    public void setPoiTagEnable(int i3, boolean z10) {
        this.f19072b.setPoiTagEnable(i3, z10);
    }

    public void setRecommendPOIScene(int i3) {
        this.f19072b.setRecommendPOIScene(i3);
    }

    public void setSkyboxStyle(int i3) {
        this.f19072b.setSkyboxStyle(i3);
    }

    public boolean setTestSwitch(boolean z10) {
        return this.f19072b.setTestSwitch(z10);
    }

    public void setTrafficUGCData(String str) {
        this.f19072b.setTrafficUGCData(str);
    }

    public void setUniversalFilter(String str) {
        this.f19072b.setUniversalFilter(str);
    }

    public void showFootMarkGrid(boolean z10, String str) {
        this.f19072b.showFootMarkGrid(z10, str);
    }

    public boolean showParticleEffect(int i3) {
        return this.f19072b.showParticleEffect(i3);
    }

    public boolean showParticleEffectByName(String str, boolean z10) {
        return this.f19072b.showParticleEffectByName(str, z10);
    }

    public boolean showParticleEffectByType(int i3) {
        return this.f19072b.showParticleEffectByType(i3);
    }

    public void showTrafficUGCMap(boolean z10) {
        this.f19072b.showTrafficUGCMap(z10);
    }

    public void showUniversalLayer(Bundle bundle) {
        this.f19072b.showUniversalLayer(bundle);
    }

    public void startHeatMapFrameAnimation(long j) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.startHeatMapFrameAnimation(j);
    }

    public void stopHeatMapFrameAnimation(long j) {
        NABaseMap nABaseMap = this.f19072b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.stopHeatMapFrameAnimation(j);
    }

    public void surfaceDestroyed(Surface surface) {
        try {
            this.c.readLock().lock();
            this.f19072b.surfaceDestroyed(surface);
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void unFocusTrafficUGCLabel() {
        this.f19072b.unFocusTrafficUGCLabel();
    }

    public void updateBaseLayers() {
        this.f19072b.updateBaseLayers();
    }

    public void updateDrawFPS() {
        this.f19072b.updateDrawFPS();
    }

    public void updateFootMarkGrid() {
        this.f19072b.updateFootMarkGrid();
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f19072b.updateOneOverlayItem(bundle);
    }

    public boolean updateSDKTile(Bundle bundle) {
        return this.f19072b.nativeUpdateSDKTile(this.f19071a, bundle);
    }

    public String worldPointToScreenPoint(float f10, float f11, float f12) {
        return this.f19072b.worldPointToScreenPoint(f10, f11, f12);
    }

    public void AddItemData(Bundle bundle, boolean z10) {
        this.f19072b.addItemData(bundle, z10);
    }

    public Bundle GetMapStatus() {
        return this.f19072b.getMapStatus(true);
    }

    public void ShowHotMap(boolean z10, int i3, String str) {
        this.f19072b.showHotMap(z10, i3, str);
    }

    public void Remo() {
    }
}
