package com.realsil.sdk.bbpro.core.peripheral;

import F6.b;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import androidx.media3.common.d;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.Utils;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p289y3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PeripheralManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f25328d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f25329e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static PeripheralParameters f25330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile PeripheralManager f25331g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BluetoothPeripheral f25333b;
    public final PeripheralCallback c = new PeripheralCallback() { // from class: com.realsil.sdk.bbpro.core.peripheral.PeripheralManager.1
        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onConnectionStateChanged(Peripheral peripheral, int i3) {
            super.onConnectionStateChanged(peripheral, i3);
            if (i3 == 2 && peripheral.getPeripheralParameters().isConnectA2dp() && (peripheral instanceof BluetoothPeripheral)) {
                ((BluetoothPeripheral) peripheral).autoConnectA2dp();
            }
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onHfpConnectionStateChanged(Peripheral peripheral, boolean z10) {
            super.onHfpConnectionStateChanged(peripheral, z10);
            if (!z10) {
                if (peripheral.getPeripheralParameters().isBindHfpDisconnection() && peripheral.isConnected()) {
                    b.e("auto disconnect spp when hfp disconnected", PeripheralManager.f25328d);
                    peripheral.disconnect();
                    return;
                }
                return;
            }
            if (peripheral.getPeripheralParameters().isListenHfp()) {
                if (!peripheral.connectProcedureRunning && peripheral.isDisConnected()) {
                    b.j("auto establish connect when hfp connected", PeripheralManager.f25329e);
                    PeripheralManager.this.connect((BluetoothPeripheral) peripheral);
                } else if (PeripheralManager.f25329e) {
                    b.i(String.format("ignore when spp is not in disconnected state: 0x%04X", Integer.valueOf(peripheral.getConnectState())));
                }
            }
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f25332a = new ConcurrentHashMap();

    public static List<BluetoothDevice> getConnectedDevices(int i3, int i10, UUID uuid) {
        ArrayList arrayList = new ArrayList();
        ArrayList<BluetoothDevice> arrayList2 = new ArrayList();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            if (defaultAdapter.getProfileConnectionState(i3) == 2) {
                for (BluetoothDevice bluetoothDevice : defaultAdapter.getBondedDevices()) {
                    if (a.F(bluetoothDevice)) {
                        b.i("connected: " + p058e3.a.j(bluetoothDevice.getAddress()));
                        arrayList2.add(bluetoothDevice);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (arrayList2.isEmpty()) {
            b.j("no connected device exist.", f25329e);
            return arrayList;
        }
        for (BluetoothDevice bluetoothDevice2 : arrayList2) {
            if (a.F(bluetoothDevice2)) {
                if (f25329e) {
                    a.w(bluetoothDevice2);
                }
                if (Utils.getUuid(bluetoothDevice2.getUuids(), uuid, true) != null) {
                    arrayList.add(bluetoothDevice2);
                } else if (i10 == 0 && Utils.getUuid(bluetoothDevice2.getUuids(), ConnectionParameters.WELL_KNOWN_SPP_UUID, true) != null) {
                    arrayList.add(bluetoothDevice2);
                }
            }
        }
        return arrayList;
    }

    public static synchronized PeripheralManager getInstance() {
        try {
            if (f25331g == null) {
                synchronized (PeripheralManager.class) {
                    try {
                        if (f25331g == null) {
                            f25331g = new PeripheralManager();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f25331g;
    }

    public static PeripheralParameters getPeripheralParameters() {
        if (f25330f == null) {
            f25330f = new PeripheralParameters.Builder().build();
        }
        return f25330f;
    }

    public final boolean a(int i3, String str) {
        BluetoothPeripheral peripheral = getPeripheral(str);
        if (peripheral == null) {
            return false;
        }
        if (peripheral.getChannelType() != i3) {
            Locale locale = Locale.US;
            StringBuilder sbL = d.l(i3, peripheral.getChannelType(), "channelType(", ") conflict with exist peripheral(", "):");
            sbL.append(str);
            b.k(sbL.toString());
            return false;
        }
        Locale locale2 = Locale.US;
        b.i("peripheral(" + i3 + "):" + str + " already registered");
        return true;
    }

    public BluetoothPeripheral changePeripheral(String str) {
        BluetoothPeripheral peripheral = getPeripheral(str);
        if (peripheral == null) {
            return this.f25333b;
        }
        b.i("change peripheral to " + str);
        this.f25333b = peripheral;
        return peripheral;
    }

    public BeeError connect(BluetoothPeripheral bluetoothPeripheral) {
        if (!bluetoothPeripheral.isConnected()) {
            return new BeeError(bluetoothPeripheral.connect());
        }
        b.d("already connected");
        return new BeeError(0);
    }

    public void destroy() {
        Iterator it = this.f25332a.values().iterator();
        while (it.hasNext()) {
            ((BluetoothPeripheral) it.next()).destroy();
        }
        this.f25332a.clear();
    }

    public BluetoothPeripheral getPeripheral(String str) {
        return (BluetoothPeripheral) this.f25332a.get(str);
    }

    public boolean matchPeripheral(Peripheral peripheral) {
        BluetoothPeripheral bluetoothPeripheral;
        if (peripheral == null || (bluetoothPeripheral = this.f25333b) == null) {
            return false;
        }
        return !bluetoothPeripheral.equals(peripheral);
    }

    public BluetoothPeripheral registerPeripheral(Context context, int i3, String str, PeripheralCallback peripheralCallback) {
        return registerPeripheral(context, i3, str, getPeripheralParameters(), peripheralCallback);
    }

    public void registerPeripheralCallback(String str, PeripheralCallback peripheralCallback) {
        if (peripheralCallback == null) {
            b.k("callback should not be null");
            return;
        }
        BluetoothPeripheral peripheral = getPeripheral(str);
        if (peripheral != null) {
            peripheral.registerPeripheralCallback(peripheralCallback);
        }
    }

    @Deprecated
    public BeeError sendCommand(Command command) {
        BluetoothPeripheral bluetoothPeripheral = this.f25333b;
        return bluetoothPeripheral == null ? new BeeError(17) : bluetoothPeripheral.sendVendorCommand(command);
    }

    public void setupPeripheralParameters(PeripheralParameters peripheralParameters) {
        f25330f = peripheralParameters;
    }

    public void unregisterPeripheral(String str) {
        BluetoothPeripheral bluetoothPeripheral = (BluetoothPeripheral) this.f25332a.get(str);
        if (bluetoothPeripheral != null) {
            bluetoothPeripheral.unregisterPeripheralCallback(this.c);
            bluetoothPeripheral.destroy();
        }
        this.f25332a.remove(str);
    }

    public BluetoothPeripheral registerPeripheral(Context context, int i3, String str, PeripheralParameters peripheralParameters, PeripheralCallback peripheralCallback) {
        if (a(i3, str)) {
            registerPeripheralCallback(str, peripheralCallback);
            changePeripheral(str);
            return this.f25333b;
        }
        unregisterPeripheral(str);
        Locale locale = Locale.US;
        b.i("register new peripheral(" + i3 + "):" + p058e3.a.j(str) + " ");
        BluetoothPeripheral bluetoothSppPeripheral = i3 == 1 ? new BluetoothSppPeripheral(context, str, peripheralParameters) : new BluetoothGattPeripheral(context, str, peripheralParameters);
        this.f25332a.put(str, bluetoothSppPeripheral);
        this.f25333b = bluetoothSppPeripheral;
        registerPeripheralCallback(str, peripheralCallback);
        bluetoothSppPeripheral.registerPeripheralCallback(this.c);
        return bluetoothSppPeripheral;
    }

    @Deprecated
    public BluetoothPeripheral registerPeripheral(String str, BluetoothPeripheral bluetoothPeripheral, PeripheralCallback peripheralCallback) {
        if (!a(bluetoothPeripheral.getChannelType(), str)) {
            unregisterPeripheral(str);
            b.i("register new peripheral: ".concat(p058e3.a.j(str)));
            this.f25332a.put(str, bluetoothPeripheral);
            this.f25333b = bluetoothPeripheral;
            registerPeripheralCallback(str, peripheralCallback);
            bluetoothPeripheral.registerPeripheralCallback(this.c);
            return bluetoothPeripheral;
        }
        registerPeripheralCallback(str, peripheralCallback);
        return changePeripheral(str);
    }
}
