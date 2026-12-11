package com.realsil.sdk.bbpro.core.transportlayer;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.ParcelUuid;
import com.realsil.sdk.bbpro.core.Utils;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import java.util.UUID;
import p262v6.a;
import p262v6.b;
import p262v6.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SppTransportLayer extends TransportLayer {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f25382u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public UUID f25383v;
    public final b w;

    public SppTransportLayer(Context context) {
        super(context);
        this.f25383v = SppTransportConnParams.RTK_VENDOR_SPP_UUID;
        this.w = new b() { // from class: com.realsil.sdk.bbpro.core.transportlayer.SppTransportLayer.1
            @Override // com.realsil.sdk.core.bluetooth.connection.c
            public void onConnectionStateChanged(BluetoothClient bluetoothClient, int i3, int i10) {
                if (i10 == 0) {
                    onConnectionStateChanged(bluetoothClient, true, i3);
                } else {
                    onConnectionStateChanged(bluetoothClient, false, i3);
                }
                if (i10 != 0 || i3 == 0) {
                    SppTransportLayer.this.b();
                }
                SppTransportLayer.this.dispatchConnectionStateChange(bluetoothClient.getDeviceAddress(), i3);
            }

            @Override // com.realsil.sdk.core.bluetooth.connection.c
            public void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr) {
                SppTransportLayer.this.appendRxData(bArr);
            }
        };
    }

    public final boolean a(String str, BluetoothSocket bluetoothSocket, UUID uuid, int i3) {
        if (str == null) {
            F6.b.i("address can not be null or empty");
            return false;
        }
        if (h().isConnected(str)) {
            this.w.onConnectionStateChanged(h(), 2, 0);
            return true;
        }
        initConnector();
        BluetoothDevice bluetoothDeviceA = a(str);
        if (TransportLayer.VDBG) {
            p289y3.a.w(bluetoothDeviceA);
        }
        ParcelUuid uuid2 = Utils.getUuid(bluetoothDeviceA.getUuids(), uuid, true);
        if (uuid2 != null) {
            F6.b.j("use pref spp: " + uuid, TransportLayer.f25385D);
        } else {
            if (i3 == 1) {
                F6.b.l("not find pref spp: " + uuid, TransportLayer.f25385D);
                return false;
            }
            uuid2 = SppTransportConnParams.WELL_KNOWN_SPP_UUID;
            F6.b.j("use well-known spp: " + uuid2.toString(), TransportLayer.f25385D);
        }
        this.f25383v = uuid2.getUuid();
        UUID uuid3 = c.f37948d;
        UUID uuid4 = uuid2.getUuid();
        if (uuid4 != null) {
            uuid3 = uuid4;
        }
        return h().h(new c(str, bluetoothSocket, uuid3));
    }

    @Deprecated
    public boolean connect(BluetoothDevice bluetoothDevice, BluetoothSocket bluetoothSocket) {
        return a(bluetoothDevice.getAddress(), bluetoothSocket, this.f25383v, 0);
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void destroy() {
        super.destroy();
        a aVar = this.f25382u;
        if (aVar != null) {
            aVar.destroy();
            this.f25382u = null;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public void disconnect() {
        super.disconnect();
        a aVar = this.f25382u;
        if (aVar != null) {
            aVar.v();
        }
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public int getConnectionState() {
        return h().getConnectionState();
    }

    public final a h() {
        if (this.f25382u == null) {
            this.f25382u = new a(this.w);
        }
        return this.f25382u;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isConnected() {
        a aVar = this.f25382u;
        if (aVar == null) {
            return false;
        }
        return aVar.isConnected();
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public boolean isDisConnected() {
        return this.f25382u != null && h().getConnectionState() == 0;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayer
    public synchronized boolean transmitCommand(Command command) {
        return h().w(command.encode(), command.isFlushEnabled());
    }

    @Deprecated
    public boolean connect(BluetoothDevice bluetoothDevice, BluetoothSocket bluetoothSocket, UUID uuid) {
        return a(bluetoothDevice.getAddress(), bluetoothSocket, uuid, 0);
    }

    public boolean connect(SppTransportConnParams sppTransportConnParams) {
        if (sppTransportConnParams == null) {
            F6.b.k("connParams can not be null");
            return false;
        }
        return a(sppTransportConnParams.getDeviceAddress(), sppTransportConnParams.getBluetoothSocket(), sppTransportConnParams.getUuid(), sppTransportConnParams.getTransport());
    }
}
