package com.baidu.platform.comapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class InnerOverlay extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f18634b;
    protected Bundle c;
    public AppBaseMap mBaseMap;

    public InnerOverlay() {
        this.mBaseMap = null;
        this.f18634b = null;
        this.c = null;
        this.f18633a = true;
    }

    public boolean IsOverlayShow() {
        AppBaseMap appBaseMap;
        return (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0 || !this.mBaseMap.LayersIsShow(this.mLayerID)) ? false : true;
    }

    public void SetMapParam(long j, AppBaseMap appBaseMap) {
        this.mLayerID = j;
        this.mBaseMap = appBaseMap;
    }

    public void SetOverlayShow(boolean z10) {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = y.f19021a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.ShowLayers(this.mLayerID, z10);
        if (y.f19021a) {
            y.a("InnerOverlay", "ShowLayer:" + this.mLayerID + ":" + z10 + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public void UpdateOverlay() {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = y.f19021a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.UpdateLayers(this.mLayerID);
        if (y.f19021a) {
            y.a("InnerOverlay", "UpdateLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public boolean addedToMapView() {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap != null && appBaseMap.GetId() != 0) {
            long jCurrentTimeMillis = y.f19021a ? System.currentTimeMillis() : 0L;
            this.mLayerID = this.mBaseMap.AddLayer(getUpdateType(), getUpdateTimeInterval(), getLayerTag());
            if (y.f19021a) {
                y.a("InnerOverlay", "AddLayer:" + this.mLayerID + " type:" + this.mType + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
            }
            long j = this.mLayerID;
            if (j != 0) {
                this.mBaseMap.SetLayersClickable(j, this.f18633a);
                SetOverlayShow(getDefaultShowStatus());
                return true;
            }
        }
        return false;
    }

    public void clear() {
        long jCurrentTimeMillis = y.f19021a ? System.currentTimeMillis() : 0L;
        if (!TextUtils.isEmpty(this.f18634b)) {
            this.f18634b = null;
            AppBaseMap appBaseMap = this.mBaseMap;
            if (appBaseMap != null) {
                appBaseMap.ClearLayer(this.mLayerID);
            }
        }
        if (y.f19021a) {
            y.a("InnerOverlay", "ClearLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public String getData() {
        return this.f18634b;
    }

    public boolean getDefaultShowStatus() {
        return false;
    }

    public String getLayerTag() {
        return "default";
    }

    public Bundle getParam() {
        return this.c;
    }

    public int getType() {
        return this.mType;
    }

    public int getUpdateTimeInterval() {
        return 0;
    }

    public int getUpdateType() {
        return 0;
    }

    public void setClickAble(boolean z10) {
        this.f18633a = z10;
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        long j = this.mLayerID;
        if (j != 0) {
            this.mBaseMap.SetLayersClickable(j, z10);
        }
    }

    public void setData(String str) {
        if (str != null) {
            this.f18634b = str;
        }
    }

    public void setFocus(int i3, boolean z10, String str) {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("uid", str);
        }
        this.mBaseMap.SetFocus(this.mLayerID, i3, z10, bundle);
    }

    public void setParam(Bundle bundle) {
        this.c = bundle;
    }

    public void setType(int i3) {
        this.mType = i3;
    }

    public InnerOverlay(int i3) {
        this.mBaseMap = null;
        this.f18634b = null;
        this.c = null;
        this.f18633a = true;
        setType(i3);
    }

    public void setFocus(int i3, boolean z10) {
        setFocus(i3, z10, null);
    }

    public InnerOverlay(int i3, AppBaseMap appBaseMap) {
        this.mBaseMap = null;
        this.f18634b = null;
        this.c = null;
        this.f18633a = true;
        setType(i3);
        this.mBaseMap = appBaseMap;
    }
}
