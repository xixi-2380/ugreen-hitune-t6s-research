package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.quick.qt.analytics.pro.az;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: loaded from: classes.dex */
public class u implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f16395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SensorManager f16396b;
    private float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16399f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final u f16400a = new u();
    }

    private u() {
        this.f16397d = false;
        this.f16398e = false;
        this.f16399f = false;
    }

    public static u a() {
        return a.f16400a;
    }

    public synchronized void b() {
        Sensor defaultSensor;
        try {
            if (this.f16399f) {
                return;
            }
            if (this.f16397d) {
                if (this.f16396b == null) {
                    this.f16396b = (SensorManager) com.baidu.location.f.getServiceContext().getSystemService(az.ac);
                }
                SensorManager sensorManager = this.f16396b;
                if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(11)) != null && this.f16397d) {
                    this.f16396b.registerListener(this, defaultSensor, 3);
                }
                this.f16399f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c() {
        try {
            if (this.f16399f) {
                SensorManager sensorManager = this.f16396b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                    this.f16396b = null;
                }
                this.f16399f = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean d() {
        return this.f16397d;
    }

    public float e() {
        return this.c;
    }

    @Override // android.hardware.SensorEventListener
    @SuppressLint({"NewApi"})
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f16395a = fArr;
        float[] fArr2 = new float[9];
        try {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            float[] fArr3 = new float[3];
            SensorManager.getOrientation(fArr2, fArr3);
            float degrees = (float) Math.toDegrees(fArr3[0]);
            this.c = degrees;
            if (degrees < CropImageView.DEFAULT_ASPECT_RATIO) {
                degrees += 360.0f;
            }
            this.c = (float) Math.floor(degrees);
        } catch (Exception unused) {
            this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        }
    }

    public void a(boolean z10) {
        this.f16397d = z10;
    }

    public void b(boolean z10) {
        this.f16398e = z10;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }
}
