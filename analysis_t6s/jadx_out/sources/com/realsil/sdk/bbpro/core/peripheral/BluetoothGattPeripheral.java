package com.realsil.sdk.bbpro.core.peripheral;

import F6.b;
import android.content.Context;
import com.jieli.jl_bt_ota.impl.e;
import com.realsil.sdk.bbpro.core.gatt.GattTransportConnParams;
import com.realsil.sdk.bbpro.core.gatt.GattTransportLayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BluetoothGattPeripheral extends BluetoothPeripheral {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public GattTransportConnParams f25298n;

    public BluetoothGattPeripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        super(context, str, peripheralParameters);
    }

    public final boolean a(GattTransportConnParams gattTransportConnParams) {
        updateConnectionState(1);
        this.mDeviceAddress = gattTransportConnParams.getDeviceAddress();
        boolean zConnect = c().connect(gattTransportConnParams);
        if (!zConnect) {
            b.d("peripheral connect failed");
            updateConnectionState(0);
        }
        return zConnect;
    }

    public final /* synthetic */ void b(GattTransportConnParams gattTransportConnParams) {
        this.connectProcedureRunning = true;
        a(gattTransportConnParams);
        this.connectProcedureRunning = false;
    }

    public synchronized GattTransportLayer c() {
        try {
            if (this.mTransportLayer == null) {
                GattTransportLayer gattTransportLayer = new GattTransportLayer(this.mContext);
                this.mTransportLayer = gattTransportLayer;
                gattTransportLayer.register(this.mTransportCallback);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (GattTransportLayer) this.mTransportLayer;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int connect() {
        GattTransportConnParams gattTransportConnParams = this.f25298n;
        return gattTransportConnParams != null ? startConnect(gattTransportConnParams) : super.connect();
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int getChannelType() {
        return 0;
    }

    public int startConnect(GattTransportConnParams gattTransportConnParams) {
        if (this.connectProcedureRunning) {
            b.k("connectProcedureRunning is true");
            return gattTransportConnParams.getDeviceAddress().equals(this.mDeviceAddress) ? 0 : 1;
        }
        this.f25298n = gattTransportConnParams;
        this.mDeviceAddress = gattTransportConnParams.getDeviceAddress();
        a(new e(6, this, gattTransportConnParams));
        return 0;
    }
}
