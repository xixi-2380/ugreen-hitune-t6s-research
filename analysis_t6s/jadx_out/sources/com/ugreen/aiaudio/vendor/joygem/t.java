package com.ugreen.aiaudio.vendor.joygem;

import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements p051dc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f27340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27341b;

    public /* synthetic */ t(w wVar, String str) {
        this.f27340a = wVar;
        this.f27341b = str;
    }

    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String serviceId = (String) obj;
        String characteristicId = (String) obj2;
        byte[] payload = (byte[]) obj3;
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
        kotlin.jvm.internal.h.g(payload, "payload");
        w wVar = this.f27340a;
        D.A(wVar.f27352i, null, null, new JoyGemSdkRuntime$installDeviceLink$writerResult$1$1(wVar, this.f27341b, serviceId, characteristicId, payload, null), 3);
        return kotlin.m.f33901a;
    }
}
