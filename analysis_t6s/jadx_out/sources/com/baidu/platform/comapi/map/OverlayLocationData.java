package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OverlayLocationData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f18771b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18773e;

    public Bitmap getImage() {
        return this.f18771b;
    }

    public int getImgHeight() {
        return this.f18772d;
    }

    public String getImgName() {
        return this.f18770a;
    }

    public int getImgWidth() {
        return this.c;
    }

    public int isRotation() {
        return this.f18773e;
    }

    public void setImage(Bitmap bitmap) {
        this.f18771b = bitmap;
    }

    public void setImgHeight(int i3) {
        this.f18772d = i3;
    }

    public void setImgName(String str) {
        this.f18770a = str;
    }

    public void setImgWidth(int i3) {
        this.c = i3;
    }

    public void setRotation(int i3) {
        this.f18773e = i3;
    }
}
