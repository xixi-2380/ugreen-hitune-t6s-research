package com.realsil.sdk.bbpro.core.peripheral;

import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class PeripheralCallback {
    public void onAckReceive(Peripheral peripheral, AckPacket ackPacket) {
    }

    public void onConnectionStateChanged(Peripheral peripheral, int i3) {
    }

    public void onDataReceive(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
    }

    public void onHfpConnectionStateChanged(Peripheral peripheral, boolean z10) {
    }
}
