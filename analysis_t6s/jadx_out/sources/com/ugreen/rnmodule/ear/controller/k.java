package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f29539b;

    public /* synthetic */ k(m mVar, int i3) {
        this.f29538a = i3;
        this.f29539b = mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        S9.a aVarY;
        BluetoothConnectionState bluetoothConnectionStateA;
        S9.a aVarY2;
        BluetoothConnectionState bluetoothConnectionStateA2;
        int i3 = 0;
        switch (this.f29538a) {
            case 0:
                m mVar = this.f29539b;
                String mac = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.h.g(mac, "mac");
                mVar.getClass();
                m.m("addBtStateListener mac: " + mac + ", state: " + iIntValue);
                S9.a aVarY3 = com.th3rdwave.safeareacontext.g.y();
                if ((aVarY3 != null && aVarY3.f4700l && iIntValue == 1) || (aVarY = com.th3rdwave.safeareacontext.g.y()) == null || (bluetoothConnectionStateA = aVarY.a(mac)) == null || iIntValue != bluetoothConnectionStateA.ordinal()) {
                    if (iIntValue == 1) {
                        String str = p128ja.k.f33531a;
                        Context context = mVar.f29542a;
                        if (context == null) {
                            kotlin.jvm.internal.h.n("appContext");
                            throw null;
                        }
                        if (p128ja.k.m(context, mac)) {
                            S9.a aVarY4 = com.th3rdwave.safeareacontext.g.y();
                            if (aVarY4 != null) {
                                aVarY4.b(mac, BluetoothConnectionState.CONNECTED);
                            }
                            if (p128ja.k.o(mVar.d())) {
                                mVar.g(mac, new i(mVar, mac, i3));
                            } else {
                                mVar.e(mac);
                            }
                            mVar.a(mac);
                        }
                    } else {
                        boolean zE = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").e(com.ugreen.common.g.f27625E, false);
                        S9.a aVarY5 = com.th3rdwave.safeareacontext.g.y();
                        if (aVarY5 == null || !aVarY5.f4700l || !zE) {
                            S9.a aVarY6 = com.th3rdwave.safeareacontext.g.y();
                            if (aVarY6 != null) {
                                aVarY6.b(mac, BluetoothConnectionState.DISCONNECTED);
                            }
                            mVar.j(mac);
                        }
                    }
                } else if (iIntValue == 0) {
                    S9.a aVarY7 = com.th3rdwave.safeareacontext.g.y();
                    if (aVarY7 != null) {
                        aVarY7.b(mac, BluetoothConnectionState.DISCONNECTED);
                    }
                    mVar.j(mac);
                } else if (iIntValue == 1 && (aVarY2 = com.th3rdwave.safeareacontext.g.y()) != null && (bluetoothConnectionStateA2 = aVarY2.a(mac)) != null && iIntValue == bluetoothConnectionStateA2.ordinal()) {
                    mVar.a(mac);
                }
                return kotlin.m.f33901a;
            case 1:
                m mVar2 = this.f29539b;
                String mac2 = (String) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                kotlin.jvm.internal.h.g(mac2, "mac");
                if (iIntValue2 == 0) {
                    mVar2.f(mac2);
                    mVar2.n(mac2, "8", false);
                } else if (iIntValue2 == 5) {
                    mVar2.getClass();
                    m.m("addBleStateListener state=" + iIntValue2 + "（App 侧 UgreenBle 链路）；RN 主耳已用 jmesh，不再 addBleNotify");
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar != null) {
                        String serviceUUID = mVar2.k;
                        String characteristicUUID = mVar2.f29550l;
                        kotlin.jvm.internal.h.g(serviceUUID, "serviceUUID");
                        kotlin.jvm.internal.h.g(characteristicUUID, "characteristicUUID");
                        com.ugreen.iot.utils.j jVar = aVar.f4695e;
                        if (jVar != null) {
                            jVar.invoke(mac2, serviceUUID, characteristicUUID);
                        }
                    }
                }
                return kotlin.m.f33901a;
            default:
                m mVar3 = this.f29539b;
                String mac3 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                kotlin.jvm.internal.h.g(mac3, "mac");
                mVar3.getClass();
                m.m("ble notify result: " + zBooleanValue);
                mVar3.f(mac3);
                mVar3.n(mac3, zBooleanValue ? "0" : "7", zBooleanValue);
                return kotlin.m.f33901a;
        }
    }
}
