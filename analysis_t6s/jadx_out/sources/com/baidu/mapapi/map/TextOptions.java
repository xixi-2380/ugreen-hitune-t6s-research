package com.baidu.mapapi.map;

import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class TextOptions extends OverlayOptions {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17747a;
    Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLng f17750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17751f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Typeface f17754i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f17755l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17752g = -16777216;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17753h = 12;
    private int j = 4;
    private int k = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17748b = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Text text = new Text();
        text.f17648I = this.f17748b;
        text.f17647H = this.f17747a;
        text.f17649J = this.c;
        text.f17739a = this.f17749d;
        text.f17740b = this.f17750e;
        text.c = this.f17751f;
        text.f17741d = this.f17752g;
        text.f17742e = this.f17753h;
        text.f17743f = this.f17754i;
        text.f17744g = this.j;
        text.f17745h = this.k;
        text.f17746i = this.f17755l;
        return text;
    }

    public TextOptions align(int i3, int i10) {
        this.j = i3;
        this.k = i10;
        return this;
    }

    public TextOptions bgColor(int i3) {
        this.f17751f = i3;
        return this;
    }

    public TextOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public TextOptions fontColor(int i3) {
        this.f17752g = i3;
        return this;
    }

    public TextOptions fontSize(int i3) {
        this.f17753h = i3;
        return this;
    }

    public float getAlignX() {
        return this.j;
    }

    public float getAlignY() {
        return this.k;
    }

    public int getBgColor() {
        return this.f17751f;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public int getFontColor() {
        return this.f17752g;
    }

    public int getFontSize() {
        return this.f17753h;
    }

    public LatLng getPosition() {
        return this.f17750e;
    }

    public float getRotate() {
        return this.f17755l;
    }

    public String getText() {
        return this.f17749d;
    }

    public Typeface getTypeface() {
        return this.f17754i;
    }

    public int getZIndex() {
        return this.f17747a;
    }

    public boolean isVisible() {
        return this.f17748b;
    }

    public TextOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: position can not be null");
        }
        this.f17750e = latLng;
        return this;
    }

    public TextOptions rotate(float f10) {
        this.f17755l = f10;
        return this;
    }

    public TextOptions text(String str) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("BDMapSDKException: text can not be null or empty");
        }
        this.f17749d = str;
        return this;
    }

    public TextOptions typeface(Typeface typeface) {
        this.f17754i = typeface;
        return this;
    }

    public TextOptions visible(boolean z10) {
        this.f17748b = z10;
        return this;
    }

    public TextOptions zIndex(int i3) {
        this.f17747a = i3;
        return this;
    }
}
