package com.realsil.sdk.bbpro.core.transportlayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class TransportLayerCallback {
    @Deprecated
    public void onConnectionStateChanged(String str, boolean z10, int i3) {
    }

    public void onConnectionStateChanged(String str, int i3) {
        onConnectionStateChanged(str, true, i3);
    }

    public void onAckReceive(AckPacket ackPacket) {
    }

    public void onDataReceive(TransportLayerPacket transportLayerPacket) {
    }

    public void onError(int i3) {
    }
}
