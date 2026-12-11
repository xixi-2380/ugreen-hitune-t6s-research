package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.tencent.mars.xlog.Log;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29556b;

    public /* synthetic */ n(Object obj, int i3) {
        this.f29555a = i3;
        this.f29556b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f29555a;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj = this.f29556b;
        switch (i3) {
            case 0:
                o oVar = (o) obj;
                oVar.getClass();
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("UGREENWhiteNoiseController", "sendAudioFocusLostNotify");
                ScheduledExecutorService scheduledExecutorService = com.ugreen.rnmodule.communication.h.f29430a;
                WritableMap writableMapB = com.ugreen.rnmodule.communication.h.b(E.J());
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = oVar.f29557a;
                if (rCTDeviceEventEmitter != null) {
                    rCTDeviceEventEmitter.emit("pauseWhiteNoisePlay", writableMapB);
                }
                return mVar;
            case 1:
                o oVar2 = (o) obj;
                oVar2.getClass();
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("UGREENWhiteNoiseController", "sendLogoutNotify");
                ScheduledExecutorService scheduledExecutorService2 = com.ugreen.rnmodule.communication.h.f29430a;
                WritableMap writableMapB2 = com.ugreen.rnmodule.communication.h.b(E.J());
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter2 = oVar2.f29557a;
                if (rCTDeviceEventEmitter2 != null) {
                    rCTDeviceEventEmitter2.emit("onUserLogOut", writableMapB2);
                }
                return mVar;
            default:
                return new com.ugreen.net.f(((q) obj).f29560a);
        }
    }
}
