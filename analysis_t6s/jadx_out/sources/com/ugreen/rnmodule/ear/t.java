package com.ugreen.rnmodule.ear;

import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothConnectionState f29614b;

    public /* synthetic */ t(BluetoothConnectionState bluetoothConnectionState, int i3) {
        this.f29613a = i3;
        this.f29614b = bluetoothConnectionState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f29613a;
        int iIntValue = ((Integer) obj).intValue();
        switch (i3) {
            case 0:
                return UGRNBluetoothBridge.getBtConnectionStatus$lambda$15$lambda$14$lambda$13(this.f29614b, iIntValue);
            default:
                return UGRNBluetoothBridge.getBleConnectionStatus$lambda$19$lambda$18$lambda$17(this.f29614b, iIntValue);
        }
    }
}
