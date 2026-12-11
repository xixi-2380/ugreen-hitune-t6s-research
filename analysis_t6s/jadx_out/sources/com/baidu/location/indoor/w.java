package com.baidu.location.indoor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class w implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ v f17208a;

    public w(v vVar) {
        this.f17208a = vVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        String strA;
        int type = sensorEvent.sensor.getType();
        if (type != 1) {
            if (type != 11) {
                return;
            }
            SensorManager.getRotationMatrixFromVector(this.f17208a.f17202i, (float[]) sensorEvent.values.clone());
            SensorManager.getOrientation(this.f17208a.f17202i, this.f17208a.f17201h);
            float[] fArr = new float[3];
            double degrees = Math.toDegrees(this.f17208a.f17201h[0]);
            if (degrees < 0.0d) {
                fArr[2] = ((float) (degrees + 360.0d)) % 360.0f;
            } else {
                fArr[2] = (float) degrees;
            }
            this.f17208a.j = fArr[2];
            fArr[0] = (float) Math.toDegrees(this.f17208a.f17201h[1]);
            fArr[1] = (float) Math.toDegrees(this.f17208a.f17201h[2]);
            if (this.f17208a.f17200g && com.baidu.location.indoor.mapversion.a.c()) {
                com.baidu.location.indoor.mapversion.a.a(5, fArr, System.currentTimeMillis());
                return;
            }
            return;
        }
        float[] fArr2 = (float[]) sensorEvent.values.clone();
        this.f17208a.f17204m = System.currentTimeMillis();
        if (!this.f17208a.f17200g || !com.baidu.location.indoor.mapversion.a.c() || (strA = com.baidu.location.indoor.mapversion.a.a(1, fArr2, System.currentTimeMillis())) == null || strA.length() <= 1) {
            return;
        }
        float fD = com.baidu.location.indoor.mapversion.a.d();
        if (fD > 0.01f) {
            v.b(this.f17208a);
        }
        try {
            synchronized (this.f17208a.f17196b) {
                try {
                    Iterator it = this.f17208a.f17196b.iterator();
                    while (it.hasNext()) {
                        ((v.b) it.next()).a(fD, this.f17208a.j, this.f17208a.j, System.currentTimeMillis(), strA);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }
}
