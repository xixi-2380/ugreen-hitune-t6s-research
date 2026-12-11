package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements p051dc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Promise f29612b;

    public /* synthetic */ s(Promise promise, int i3) {
        this.f29611a = i3;
        this.f29612b = promise;
    }

    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f29611a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                return UGRNBluetoothBridge.getConnectionStatus$lambda$11$lambda$10(this.f29612b, (BluetoothConnectionState) obj, (BluetoothConnectionState) obj2, zBooleanValue);
            default:
                return UGRNUniversalModule.getLocationInfo$lambda$1(this.f29612b, (String) obj, (String) obj2, (String) obj3);
        }
    }
}
