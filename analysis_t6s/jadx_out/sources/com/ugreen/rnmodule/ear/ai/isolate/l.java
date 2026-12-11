package com.ugreen.rnmodule.ear.ai.isolate;

import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.common.aiutils.PunctuationProcessor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements p051dc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29486b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(int i3, Object obj, Object obj2) {
        this.f29485a = i3;
        this.f29486b = obj;
        this.c = obj2;
    }

    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f29485a) {
            case 0:
                n nVar = (n) this.f29486b;
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) this.c;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int iIntValue = ((Integer) obj2).intValue();
                String message = (String) obj3;
                kotlin.jvm.internal.h.g(message, "message");
                nVar.getClass();
                if (zBooleanValue) {
                    iIntValue = 0;
                } else if (iIntValue != 517 && iIntValue != 518 && iIntValue != 519) {
                    iIntValue = 501;
                }
                n.l(iIntValue, message, rCTDeviceEventEmitter);
                return kotlin.m.f33901a;
            default:
                return PunctuationProcessor.processType2$lambda$1((PunctuationProcessor) this.f29486b, (p051dc.o) this.c, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
        }
    }
}
