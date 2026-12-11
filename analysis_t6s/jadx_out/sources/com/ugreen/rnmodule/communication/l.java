package com.ugreen.rnmodule.communication;

import android.util.Log;
import android.widget.TextView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29433b;
    public RCTEventEmitter c;

    public final WritableMap a() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("deviceId", this.f29432a);
        writableMapCreateMap.putString("status", this.f29433b);
        writableMapCreateMap.putString("timestamp", String.valueOf(System.currentTimeMillis()));
        return writableMapCreateMap;
    }

    public final void b() {
        setText("Device: " + this.f29432a + "\nStatus: " + this.f29433b);
    }

    public final void setConnectionState(boolean z10) {
        String str = z10 ? "connected" : "disconnected";
        if (str.equals(this.f29433b)) {
            return;
        }
        Log.d("UgreenNativeView", "Status changed for device: " + this.f29432a + ", new status: " + str);
        WritableMap writableMapA = a();
        writableMapA.putString("newStatus", str);
        writableMapA.putString("oldStatus", this.f29433b);
        RCTEventEmitter rCTEventEmitter = this.c;
        if (rCTEventEmitter != null) {
            rCTEventEmitter.receiveEvent(getId(), "onStatusChange", writableMapA);
        }
        this.f29433b = str;
        b();
    }

    public final void setDeviceId(String deviceId) {
        kotlin.jvm.internal.h.g(deviceId, "deviceId");
        this.f29432a = deviceId;
        b();
    }

    public final void setDeviceStatus(String status) {
        kotlin.jvm.internal.h.g(status, "status");
        this.f29433b = status;
        b();
    }

    public final void setEventEmitter(RCTEventEmitter rCTEventEmitter) {
        this.c = rCTEventEmitter;
    }

    public final void setFontSize(float f10) {
        setTextSize(f10);
    }
}
