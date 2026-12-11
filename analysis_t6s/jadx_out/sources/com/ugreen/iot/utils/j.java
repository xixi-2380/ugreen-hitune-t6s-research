package com.ugreen.iot.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements p051dc.o {
    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String mac = (String) obj;
        String serviceId = (String) obj2;
        String characteristicId = (String) obj3;
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
        k.f29084a.a(mac, serviceId, characteristicId);
        return kotlin.m.f33901a;
    }
}
