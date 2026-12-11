package com.baidu.mapapi.map;

import android.text.TextUtils;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class BM3DModelOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17318b;
    private LatLng c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17324i;
    private float j;
    private float k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17319d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17320e = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17325l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private BM3DModelType f17326m = BM3DModelType.BM3DModelTypeObj;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum BM3DModelType {
        BM3DModelTypeObj,
        BM3DModelTypeglTF
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        BM3DModel bM3DModel = new BM3DModel();
        if (TextUtils.isEmpty(this.f17317a)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        bM3DModel.f17308a = this.f17317a;
        if (TextUtils.isEmpty(this.f17318b)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mModelName can not be null");
        }
        bM3DModel.f17309b = this.f17318b;
        LatLng latLng = this.c;
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mPosition can not be null");
        }
        bM3DModel.c = latLng;
        bM3DModel.f17310d = this.f17319d;
        bM3DModel.f17311e = this.f17320e;
        bM3DModel.f17312f = this.f17321f;
        bM3DModel.f17313g = this.f17322g;
        bM3DModel.f17314h = this.f17323h;
        bM3DModel.f17315i = this.f17324i;
        bM3DModel.j = this.j;
        bM3DModel.k = this.k;
        bM3DModel.f17648I = this.f17325l;
        bM3DModel.f17316l = this.f17326m;
        return bM3DModel;
    }

    public BM3DModelType getBM3DModelType() {
        return this.f17326m;
    }

    public String getModelName() {
        return this.f17318b;
    }

    public String getModelPath() {
        return this.f17317a;
    }

    public float getOffsetX() {
        return this.f17324i;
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
        return this.f17321f;
    }

    public float getRotateY() {
        return this.f17322g;
    }

    public float getRotateZ() {
        return this.f17323h;
    }

    public float getScale() {
        return this.f17319d;
    }

    public boolean isVisible() {
        return this.f17325l;
    }

    public boolean isZoomFixed() {
        return this.f17320e;
    }

    public BM3DModelOptions setBM3DModelType(BM3DModelType bM3DModelType) {
        this.f17326m = bM3DModelType;
        return this;
    }

    public BM3DModelOptions setModelName(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelName can not be null");
        }
        this.f17318b = str;
        return this;
    }

    public BM3DModelOptions setModelPath(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        this.f17317a = str;
        return this;
    }

    public BM3DModelOptions setOffset(float f10, float f11, float f12) {
        this.f17324i = f10;
        this.j = f11;
        this.k = f12;
        return this;
    }

    public BM3DModelOptions setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel position can not be null");
        }
        this.c = latLng;
        return this;
    }

    public BM3DModelOptions setRotate(float f10, float f11, float f12) {
        this.f17321f = f10;
        this.f17322g = f11;
        this.f17323h = f12;
        return this;
    }

    public BM3DModelOptions setScale(float f10) {
        this.f17319d = f10;
        return this;
    }

    public BM3DModelOptions setZoomFixed(boolean z10) {
        this.f17320e = z10;
        return this;
    }

    public BM3DModelOptions visible(boolean z10) {
        this.f17325l = z10;
        return this;
    }
}
