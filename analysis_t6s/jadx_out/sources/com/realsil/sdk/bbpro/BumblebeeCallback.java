package com.realsil.sdk.bbpro;

import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.model.DeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BumblebeeCallback {
    @Deprecated
    public void onAckReceived(int i3, byte b10) {
    }

    public void onAckReceived(Peripheral peripheral, AckPacket ackPacket) {
    }

    public void onStateChanged(int i3) {
    }

    public void onConnectionStateChanged(Peripheral peripheral, int i3) {
    }

    public void onDataReceived(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
    }

    public void onDeviceInfoChanged(DeviceInfo deviceInfo, int i3) {
    }

    @Deprecated
    public void onEventReported(int i3, byte[] bArr) {
    }
}
