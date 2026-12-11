package p158m5;

import P5.h;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f35862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f35863b;

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Handler handler = this.f35863b;
        boolean z10 = false;
        float f10 = sensorEvent.values[0];
        if (f10 <= 45.0f) {
            handler.post(new N3.h((Object) this, true, 9));
        } else if (f10 >= 450.0f) {
            handler.post(new N3.h(this, z10, 9));
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i3) {
    }
}
