package com.baidu.vi;

import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class VCompass {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f19175e = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f19177b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SensorManager f19176a = null;
    private float c = 2.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19178d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SensorEventListener f19179f = new d(this);

    private float a(float f10, float f11, float f12) {
        float f13 = f10 - f11;
        if (f13 > 180.0f || f13 < -180.0f) {
            return f11;
        }
        return (f13 < (-f12) || f12 < f13) ? (f10 + f11) / 2.0f : f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void updateCompass(int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public float a(float f10) {
        float fA = a(this.f19177b, f10, this.c);
        this.f19177b = fA;
        return fA;
    }
}
