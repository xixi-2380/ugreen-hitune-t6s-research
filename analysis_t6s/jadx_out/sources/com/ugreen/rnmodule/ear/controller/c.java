package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.swmansion.rnscreens.Y;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29526b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i3, Object obj, Object obj2) {
        this.f29525a = i3;
        this.f29526b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        i iVar;
        switch (this.f29525a) {
            case 0:
                Qd.m mVar = (Qd.m) this.f29526b;
                String str = (String) this.c;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Qd.m.i("notify result: " + zBooleanValue);
                mVar.f4348b = zBooleanValue;
                if (mVar.f4347a) {
                    I5.i.d(str, zBooleanValue);
                }
                Y y6 = (Y) mVar.c;
                if (y6 != null) {
                    y6.g(str, zBooleanValue);
                }
                return kotlin.m.f33901a;
            case 1:
                m mVar2 = (m) this.f29526b;
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) this.c;
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    Context context = mVar2.f29542a;
                    if (context == null) {
                        kotlin.jvm.internal.h.n("appContext");
                        throw null;
                    }
                    com.ugreen.track.d.m(context);
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    String str2 = aVar != null ? aVar.f4692a : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (str2.length() > 0 && (iVar = mVar2.f29543b) != null) {
                        BluetoothConnectionState bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                        iVar.invoke(str2, bluetoothConnectionState, bluetoothConnectionState);
                    }
                }
                rCTDeviceEventEmitter.emit("onBluetoothEnableStateChanged", com.ugreen.rnmodule.communication.h.b(E.N(new Pair("phoneBluetoothEnable", bool))));
                break;
            case 2:
                m mVar3 = (m) this.f29526b;
                String str3 = (String) this.c;
                int[] sppData = (int[]) obj;
                kotlin.jvm.internal.h.g(sppData, "sppData");
                m.m("sendSppData spp 数据发送...");
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter2 = mVar3.c;
                kotlin.jvm.internal.h.d(rCTDeviceEventEmitter2);
                m.k(str3, sppData, rCTDeviceEventEmitter2);
                break;
            default:
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter3 = (DeviceEventManagerModule.RCTDeviceEventEmitter) this.f29526b;
                q qVar = (q) this.c;
                Integer num = (Integer) obj;
                if (num.intValue() >= 0) {
                    rCTDeviceEventEmitter3.emit("onOtaProgress", com.ugreen.rnmodule.communication.h.b(E.N(new Pair(ReactProgressBarViewManager.PROP_PROGRESS, num))));
                } else {
                    rCTDeviceEventEmitter3.emit("onOtaStateChanged", com.ugreen.rnmodule.communication.h.b(E.O(new Pair("status", Boolean.FALSE), new Pair("statusCode", -1))));
                    qVar.f29564f.n(com.ugreen.common.g.f27625E, false);
                }
                return kotlin.m.f33901a;
        }
        return kotlin.m.f33901a;
    }
}
