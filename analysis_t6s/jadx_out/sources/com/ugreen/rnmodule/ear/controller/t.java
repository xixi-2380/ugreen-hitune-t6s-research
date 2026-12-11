package com.ugreen.rnmodule.ear.controller;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29569a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29570b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29571d;

    public /* synthetic */ t(Activity activity, String str, Function2 function2) {
        this.c = activity;
        this.f29570b = str;
        this.f29571d = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        V8.b bVar;
        He.d dVar;
        switch (this.f29569a) {
            case 0:
                return UGRNAIShareController$shareAudioWithText$1.AnonymousClass1.invokeSuspend$lambda$1((Activity) this.c, this.f29570b, (Function2) this.f29571d, (String) obj);
            default:
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) this.c;
                q qVar = (q) this.f29571d;
                int iIntValue = ((Integer) obj).intValue();
                if (this.f29570b.equals(com.ugreen.common.a.f27545f) && (bVar = J.c.f2842f) != null && (dVar = bVar.f5357b) != null) {
                    String address = ((BluetoothDevice) dVar.f2552a).getAddress();
                    kotlin.jvm.internal.h.f(address, "getAddress(...)");
                    J.c.s(address, (String) dVar.f2553b);
                }
                if (iIntValue != 1) {
                    p128ja.p.a();
                    rCTDeviceEventEmitter.emit("onOtaStateChanged", com.ugreen.rnmodule.communication.h.b(E.O(new Pair("status", Boolean.FALSE), new Pair("statusCode", -1))));
                } else {
                    rCTDeviceEventEmitter.emit("onOtaStateChanged", com.ugreen.rnmodule.communication.h.b(E.O(new Pair("status", Boolean.TRUE), new Pair("statusCode", 0))));
                }
                qVar.f29564f.n(com.ugreen.common.g.f27625E, false);
                return kotlin.m.f33901a;
        }
    }

    public /* synthetic */ t(String str, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, q qVar) {
        this.f29570b = str;
        this.c = rCTDeviceEventEmitter;
        this.f29571d = qVar;
    }
}
