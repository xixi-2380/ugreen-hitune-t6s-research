package com.ugreen.iot.ui.fragment.home;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DevicesFragment f28749a;

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String mac = (String) obj2;
        String serviceUUID = (String) obj3;
        String characteristicUUID = (String) obj4;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(serviceUUID, "serviceUUID");
        kotlin.jvm.internal.h.g(characteristicUUID, "characteristicUUID");
        if (zBooleanValue) {
            DevicesFragment devicesFragment = this.f28749a;
            devicesFragment.I(devicesFragment.f28742t, mac, serviceUUID, characteristicUUID);
        }
        return kotlin.m.f33901a;
    }
}
