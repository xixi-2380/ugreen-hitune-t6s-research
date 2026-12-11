package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements p051dc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f29535b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i(m mVar, Object obj, int i3) {
        this.f29534a = i3;
        this.f29535b = mVar;
        this.c = obj;
    }

    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f29534a) {
            case 0:
                String str = (String) this.c;
                BluetoothConnectionState btState = (BluetoothConnectionState) obj;
                BluetoothConnectionState bleState = (BluetoothConnectionState) obj2;
                ((Boolean) obj3).getClass();
                kotlin.jvm.internal.h.g(btState, "btState");
                kotlin.jvm.internal.h.g(bleState, "bleState");
                we.d dVarB = we.d.b();
                BluetoothConnectionState bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                dVarB.e(new com.ugreen.common.e(str, btState == bluetoothConnectionState, bleState == bluetoothConnectionState));
                m mVar = this.f29535b;
                i iVar = mVar.f29543b;
                if (iVar != null) {
                    iVar.invoke(str, btState, bleState);
                }
                Context context = mVar.f29542a;
                if (context == null) {
                    kotlin.jvm.internal.h.n("appContext");
                    throw null;
                }
                com.ugreen.track.d.o(context, str, btState == bluetoothConnectionState, new com.ugreen.track.b(null, 7));
                break;
                break;
            case 1:
                String str2 = (String) this.c;
                BluetoothConnectionState btState2 = (BluetoothConnectionState) obj;
                BluetoothConnectionState bleState2 = (BluetoothConnectionState) obj2;
                ((Boolean) obj3).getClass();
                kotlin.jvm.internal.h.g(btState2, "btState");
                kotlin.jvm.internal.h.g(bleState2, "bleState");
                we.d dVarB2 = we.d.b();
                BluetoothConnectionState bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                dVarB2.e(new com.ugreen.common.e(str2, btState2 == bluetoothConnectionState2, bleState2 == bluetoothConnectionState2));
                i iVar2 = this.f29535b.f29543b;
                if (iVar2 != null) {
                    iVar2.invoke(str2, btState2, bleState2);
                }
                return kotlin.m.f33901a;
            default:
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) this.c;
                String mac = (String) obj;
                BluetoothConnectionState btState3 = (BluetoothConnectionState) obj2;
                BluetoothConnectionState bleState3 = (BluetoothConnectionState) obj3;
                kotlin.jvm.internal.h.g(mac, "mac");
                kotlin.jvm.internal.h.g(btState3, "btState");
                kotlin.jvm.internal.h.g(bleState3, "bleState");
                if (btState3.ordinal() == BluetoothConnectionState.DISCONNECTED.ordinal()) {
                    p128ja.p.a();
                }
                this.f29535b.getClass();
                StringBuilder sbL = androidx.media3.common.d.l(bleState3.ordinal(), btState3.ordinal(), "sendConnectionState bleConnectState: ", ", btConnectState: ", ", deviceUniqueCode: ");
                sbL.append(mac);
                m.m(sbL.toString());
                rCTDeviceEventEmitter.emit("onBluetoothConnectionStateChanged", com.ugreen.rnmodule.communication.h.b(E.O(new Pair("bleConnectState", Integer.valueOf(bleState3.ordinal())), new Pair("btConnectState", Integer.valueOf(btState3.ordinal())), new Pair("deviceUniqueCode", mac), new Pair(AUserTrack.UTKEY_ERROR_CODE, ""))));
                break;
        }
        return kotlin.m.f33901a;
    }
}
