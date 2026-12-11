package com.realsil.sdk.bbpro.core.peripheral;

import D4.t;
import F6.b;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.realsil.sdk.bbpro.core.Utils;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import com.realsil.sdk.bbpro.core.transportlayer.SppTransportLayer;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BluetoothSppPeripheral extends BluetoothPeripheral {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SppTransportConnParams f25306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f25307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InnerBroadcastReceiver f25308p;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class InnerBroadcastReceiver extends BroadcastReceiver {
        public InnerBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.UUID".equals(intent.getAction())) {
                if (BluetoothSppPeripheral.this.isDeviceChanged((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"))) {
                    return;
                }
                b.j("uuid update.", Peripheral.DBG);
                synchronized (BluetoothSppPeripheral.this.f25307o) {
                    BluetoothSppPeripheral.this.f25307o.notifyAll();
                }
            }
        }
    }

    public BluetoothSppPeripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        super(context, str, peripheralParameters);
        this.f25307o = new Object();
        d();
    }

    public synchronized SppTransportLayer c() {
        try {
            if (this.mTransportLayer == null) {
                b.e("create SppTransportLayer", Peripheral.DBG);
                SppTransportLayer sppTransportLayer = new SppTransportLayer(this.mContext);
                this.mTransportLayer = sppTransportLayer;
                sppTransportLayer.register(this.mTransportCallback);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (SppTransportLayer) this.mTransportLayer;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int connect() {
        SppTransportConnParams sppTransportConnParams = this.f25306n;
        return sppTransportConnParams != null ? startConnect(sppTransportConnParams) : super.connect();
    }

    public final boolean d(BluetoothDevice bluetoothDevice) {
        if (!bluetoothDevice.fetchUuidsWithSdp()) {
            b.d("fetchUuidsWithSdp failed");
            return false;
        }
        try {
            synchronized (this.f25307o) {
                try {
                    this.f25307o.wait(5000L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (InterruptedException e10) {
            b.k(e10.getMessage());
            return true;
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral, com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void destroy() {
        super.destroy();
        e();
    }

    public final void e() {
        try {
            this.mContext.unregisterReceiver(this.f25308p);
        } catch (Exception e10) {
            b.k(e10.getMessage());
        }
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public int getChannelType() {
        return 1;
    }

    public int startConnect(SppTransportConnParams sppTransportConnParams) {
        b.j(sppTransportConnParams.toString(), Peripheral.VDBG);
        this.f25306n = sppTransportConnParams;
        BluetoothDevice bluetoothDeviceA = a(sppTransportConnParams.getDeviceAddress());
        if (bluetoothDeviceA == null) {
            return 48;
        }
        if (isActiveDevice(bluetoothDeviceA)) {
            if (isConnected()) {
                if (Peripheral.DBG) {
                    b.d("device " + a.j(bluetoothDeviceA.getAddress()) + " already connected");
                }
                updateConnectionState(2);
                return 0;
            }
            if (this.f25323b == 1) {
                if (Peripheral.DBG) {
                    b.d("device " + a.j(bluetoothDeviceA.getAddress()) + " is already in connecting");
                }
                return 0;
            }
        } else if (this.f25323b == 1) {
            if (Peripheral.DBG) {
                b.d("old device " + a.j(bluetoothDeviceA.getAddress()) + " is already in connecting");
            }
            disconnect();
            return 1;
        }
        a(new t(15, this, bluetoothDeviceA, sppTransportConnParams));
        return 0;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.Peripheral
    public void updateConnectionState(int i3) {
        super.updateConnectionState(i3);
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, SppTransportConnParams sppTransportConnParams) {
        if (!b(bluetoothDevice) && sppTransportConnParams.isCreateBondBeforeConnection()) {
            a(bluetoothDevice, sppTransportConnParams.getCreateBondTransport());
        }
        a(bluetoothDevice);
        if (!b(bluetoothDevice) && !sppTransportConnParams.isCreateConnectionIgnoreBondResult()) {
            updateConnectionState(2);
            return;
        }
        if (!Utils.checkUuid(bluetoothDevice.getUuids(), sppTransportConnParams.getUuid(), true) && sppTransportConnParams.isFreshUuid()) {
            d(bluetoothDevice);
        }
        a(sppTransportConnParams);
    }

    public final void d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.UUID");
        InnerBroadcastReceiver innerBroadcastReceiver = new InnerBroadcastReceiver();
        this.f25308p = innerBroadcastReceiver;
        A6.a.i(this.mContext, innerBroadcastReceiver, intentFilter);
    }

    public final boolean a(SppTransportConnParams sppTransportConnParams) {
        updateConnectionState(1);
        this.mDeviceAddress = sppTransportConnParams.getDeviceAddress();
        boolean zConnect = c().connect(sppTransportConnParams);
        if (!zConnect) {
            b.e("peripheral connect failed", Peripheral.DBG);
            updateConnectionState(0);
        }
        return zConnect;
    }
}
