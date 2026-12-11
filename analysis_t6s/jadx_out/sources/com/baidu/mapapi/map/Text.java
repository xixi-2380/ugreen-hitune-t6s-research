package com.baidu.mapapi.map;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.yalantis.ucrop.view.CropImageView;
import vi.com.gdi.bgl.android.java.EnvDrawText;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Text extends Overlay {
    private static final String k = "Text";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LatLng f17740b;
    int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f17742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Typeface f17743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f17745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f17746i;
    int j;

    public Text() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.text;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        float f10;
        super.a(bundle);
        if (this.f17740b == null) {
            throw new IllegalStateException("BDMapSDKException: when you add a text overlay, you must provide text and the position info.");
        }
        bundle.putString("text", this.f17739a);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17740b);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        int i3 = this.f17741d;
        bundle.putInt("font_color", Color.argb(i3 >>> 24, i3 & 255, (i3 >> 8) & 255, (i3 >> 16) & 255));
        int i10 = this.c;
        bundle.putInt("bg_color", Color.argb(i10 >>> 24, i10 & 255, (i10 >> 8) & 255, (i10 >> 16) & 255));
        bundle.putInt("font_size", this.f17742e);
        Typeface typeface = this.f17743f;
        if (typeface != null) {
            EnvDrawText.registFontCache(typeface.hashCode(), this.f17743f);
            bundle.putInt("type_face", this.f17743f.hashCode());
        }
        int i11 = this.f17744g;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (i11 != 1) {
            f10 = i11 != 2 ? 0.5f : 1.0f;
        } else {
            f10 = 0.0f;
        }
        bundle.putFloat("align_x", f10);
        int i12 = this.f17745h;
        if (i12 != 8) {
            f11 = i12 != 16 ? 0.5f : 1.0f;
        }
        bundle.putFloat("align_y", f11);
        bundle.putFloat("rotate", this.f17746i);
        bundle.putInt("update", this.j);
        return bundle;
    }

    public float getAlignX() {
        return this.f17744g;
    }

    public float getAlignY() {
        return this.f17745h;
    }

    public int getBgColor() {
        return this.c;
    }

    public int getFontColor() {
        return this.f17741d;
    }

    public int getFontSize() {
        return this.f17742e;
    }

    public LatLng getPosition() {
        return this.f17740b;
    }

    public float getRotate() {
        return this.f17746i;
    }

    public String getText() {
        return this.f17739a;
    }

    public Typeface getTypeface() {
        return this.f17743f;
    }

    public void setAlign(int i3, int i10) {
        this.f17744g = i3;
        this.f17745h = i10;
        this.j = 1;
        this.listener.c(this);
    }

    public void setBgColor(int i3) {
        this.c = i3;
        this.j = 1;
        this.listener.c(this);
    }

    public void setFontColor(int i3) {
        this.f17741d = i3;
        this.j = 1;
        this.listener.c(this);
    }

    public void setFontSize(int i3) {
        this.f17742e = i3;
        this.j = 1;
        this.listener.c(this);
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f17740b = latLng;
        this.j = 1;
        this.listener.c(this);
    }

    public void setRotate(float f10) {
        this.f17746i = f10;
        this.j = 1;
        this.listener.c(this);
    }

    public void setText(String str) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("BDMapSDKException: text can not be null or empty");
        }
        this.f17739a = str;
        this.j = 1;
        this.listener.c(this);
    }

    public void setTypeface(Typeface typeface) {
        this.f17743f = typeface;
        this.j = 1;
        this.listener.c(this);
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a() {
        Typeface typeface = this.f17743f;
        if (typeface != null) {
            EnvDrawText.removeFontCache(typeface.hashCode());
        }
        return super.a();
    }
}
