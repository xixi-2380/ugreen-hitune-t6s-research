package com.ugreen.qrcode.decoding;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.ugreen.qrcode.CaptureActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureActivity f29399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N9.d f29400b;
    public Sensor c;

    public a(CaptureActivity captureActivity) {
        this.f29399a = captureActivity;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float f10 = sensorEvent.values[0];
        N9.d dVar = this.f29400b;
        if (dVar != null) {
            if (f10 <= 45.0f) {
                dVar.f(true);
            } else if (f10 >= 450.0f) {
                dVar.f(false);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i3) {
    }
}
