package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.modules.core.DeviceEventManagerModule;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f29536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeviceEventManagerModule.RCTDeviceEventEmitter f29537b;

    public /* synthetic */ j(m mVar, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter) {
        this.f29536a = mVar;
        this.f29537b = rCTDeviceEventEmitter;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String mac = (String) obj;
        int[] bleData = (int[]) obj2;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(bleData, "bleData");
        this.f29536a.getClass();
        m.m("addDataCallback ble 数据发送...");
        m.k(mac, bleData, this.f29537b);
        return kotlin.m.f33901a;
    }
}
