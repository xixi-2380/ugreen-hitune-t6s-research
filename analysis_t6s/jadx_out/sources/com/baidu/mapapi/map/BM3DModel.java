package com.baidu.mapapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.DevFoundOutputParams;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.luck.picture.lib.config.CustomIntentKey;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class BM3DModel extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f17309b;
    LatLng c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f17312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f17313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f17314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17315i;
    float j;
    float k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f17310d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f17311e = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    BM3DModelOptions.BM3DModelType f17316l = BM3DModelOptions.BM3DModelType.BM3DModelTypeObj;

    public BM3DModel() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.BM3DModel;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        if (TextUtils.isEmpty(this.f17308a)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        bundle.putString("modelPath", this.f17308a);
        if (TextUtils.isEmpty(this.f17309b)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mModelName can not be null");
        }
        bundle.putString(DevFoundOutputParams.PARAMS_MODEL_NAME, this.f17309b);
        LatLng latLng = this.c;
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mPosition can not be null");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("modelType", this.f17316l.ordinal());
        bundle.putFloat("scale", this.f17310d);
        bundle.putInt("zoomFixed", this.f17311e ? 1 : 0);
        bundle.putFloat("rotateX", this.f17312f);
        bundle.putFloat("rotateY", this.f17313g);
        bundle.putFloat("rotateZ", this.f17314h);
        bundle.putFloat(CustomIntentKey.EXTRA_OFFSET_X, this.f17315i);
        bundle.putFloat(CustomIntentKey.EXTRA_OFFSET_Y, this.j);
        bundle.putFloat("offsetZ", this.k);
        return bundle;
    }

    public BM3DModelOptions.BM3DModelType getBM3DModelType() {
        return this.f17316l;
    }

    public String getModelName() {
        return this.f17309b;
    }

    public String getModelPath() {
        return this.f17308a;
    }

    public float getOffsetX() {
        return this.f17315i;
    }

    public float getOffsetY() {
        return this.j;
    }

    public float getOffsetZ() {
        return this.k;
    }

    public LatLng getPosition() {
        return this.c;
    }

    public float getRotateX() {
        return this.f17312f;
    }

    public float getRotateY() {
        return this.f17313g;
    }

    public float getRotateZ() {
        return this.f17314h;
    }

    public float getScale() {
        return this.f17310d;
    }

    public boolean isZoomFixed() {
        return this.f17311e;
    }

    public void setBM3DModelType(BM3DModelOptions.BM3DModelType bM3DModelType) {
        this.f17316l = bM3DModelType;
        this.listener.c(this);
    }

    public void setModelName(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelName can not be null");
        }
        this.f17309b = str;
        this.listener.c(this);
    }

    public void setModelPath(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        this.f17308a = str;
        this.listener.c(this);
    }

    public void setOffset(float f10, float f11, float f12) {
        this.f17315i = f10;
        this.j = f11;
        this.k = f12;
        this.listener.c(this);
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel position can not be null");
        }
        this.c = latLng;
        this.listener.c(this);
    }

    public void setRotate(float f10, float f11, float f12) {
        this.f17312f = f10;
        this.f17313g = f11;
        this.f17314h = f12;
        this.listener.c(this);
    }

    public void setScale(float f10) {
        this.f17310d = f10;
        this.listener.c(this);
    }

    public void setZoomFixed(boolean z10) {
        this.f17311e = z10;
        this.listener.c(this);
    }
}
