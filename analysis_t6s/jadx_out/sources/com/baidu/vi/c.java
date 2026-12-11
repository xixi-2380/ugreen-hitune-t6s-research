package com.baidu.vi;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import com.quick.qt.analytics.pro.az;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class c extends Handler {
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        VCompass vCompass = (VCompass) message.obj;
        if (vCompass == null) {
            return;
        }
        int i3 = message.what;
        if (i3 != 1) {
            if (i3 != 2) {
                return;
            }
            vCompass.f19176a.unregisterListener(vCompass.f19179f);
            return;
        }
        Context context = VIContext.getContext();
        if (vCompass.f19176a == null) {
            vCompass.f19176a = (SensorManager) context.getSystemService(az.ac);
        }
        List<Sensor> sensorList = vCompass.f19176a.getSensorList(3);
        if (sensorList.size() > 0) {
            vCompass.f19176a.registerListener(vCompass.f19179f, sensorList.get(0), 1);
        }
    }
}
