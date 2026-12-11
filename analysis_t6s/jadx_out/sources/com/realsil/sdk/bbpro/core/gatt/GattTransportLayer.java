package com.realsil.sdk.bbpro.core.gatt;

import android.content.Context;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayer;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.connection.le.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GattTransportLayer extends TransportLayer {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public GattLayer f25295u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f25296v;

    public GattTransportLayer(Context context) {
        super(context);
        this.f25295u = null;
        this.f25296v = new b() { // from class: com.realsil.sdk.bbpro.core.gatt.GattTransportLayer.1
            @Override // com.realsil.sdk.core.bluetooth.connection.c
            public void onConnectionStateChanged(BluetoothClient bluetoothClient, int i3, int i10) {
                if (i10 == 0) {
                    onConnectionStateChanged(bluetoothClient, true, i3);
                } else {
                    onConnectionStateChanged(bluetoothClient, false, i3);
                }
                if (i10 != 0 || i3 == 0) {
                    GattTransportLayer.this.b();
                }
                GattTransportLayer.this.dispatchConnectionStateChange(bluetoothClient.getDeviceAddress(), i3);
            }

            @Override // com.realsil.sdk.core.bluetooth.connection.c
            public void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr) {
                GattTransportLayer.this.appendRxData(bArr);
            }
        };
        F6.b.i("create GattTransportLayer");
        h();
    }

    public boolean connect(GattTransportConnParams gattTransportConnParams) {
        initConnector();
        return this.f25295u.connect(gattTransportConnParams);
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void destroy() {
        super.destroy();
        GattLayer gattLayer = this.f25295u;
        if (gattLayer != null) {
            gattLayer.destroy();
            this.f25295u = null;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void disconnect() {
        super.disconnect();
        GattLayer gattLayer = this.f25295u;
        if (gattLayer != null) {
            gattLayer.closeGatt();
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public int getConnectionState() {
        GattLayer gattLayer = this.f25295u;
        if (gattLayer != null) {
            return gattLayer.getConnectionState();
        }
        F6.b.l("GattLayer == null", TransportLayer.f25385D);
        return 0;
    }

    public final GattLayer h() {
        if (this.f25295u == null) {
            this.f25295u = new GattLayer(this.f25296v);
        }
        return this.f25295u;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isConnected() {
        GattLayer gattLayer = this.f25295u;
        if (gattLayer != null) {
            return gattLayer.getConnectionState() == 2;
        }
        F6.b.l("GattLayer == null", TransportLayer.f25385D);
        return false;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isDisConnected() {
        GattLayer gattLayer = this.f25295u;
        if (gattLayer != null) {
            return gattLayer.getConnectionState() == 0;
        }
        F6.b.l("GattLayer == null", TransportLayer.f25385D);
        return false;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public synchronized boolean sendData(byte[] bArr) {
        GattLayer gattLayer = this.f25295u;
        if (gattLayer == null) {
            return false;
        }
        return gattLayer.sendData(bArr);
    }
}
