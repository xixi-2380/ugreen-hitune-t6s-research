package p150la;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends BluetoothOTAManager {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final D1.e f35673W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, D1.e otaCallBack) {
        super(context);
        h.g(context, "context");
        h.g(otaCallBack, "otaCallBack");
        this.f35673W = otaCallBack;
        BluetoothOTAConfigure bluetoothOTAConfigure = new BluetoothOTAConfigure();
        bluetoothOTAConfigure.setPriority(1);
        bluetoothOTAConfigure.setUseReconnect(false);
        bluetoothOTAConfigure.setUseAuthDevice(false);
        bluetoothOTAConfigure.setMtu(506);
        bluetoothOTAConfigure.setUseJLServer(false);
        configure(bluetoothOTAConfigure);
        onBtDeviceConnection((BluetoothDevice) otaCallBack.f801b, 1);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public final void disconnectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        this.f35673W.getClass();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public final /* bridge */ /* synthetic */ BluetoothGatt getConnectedBluetoothGatt() {
        return null;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public final BluetoothDevice getConnectedDevice() {
        return (BluetoothDevice) this.f35673W.f801b;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public final synchronized boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bytes) {
        boolean zO;
        h.g(bytes, "bytes");
        zO = this.f35673W.O(bytes);
        Thread.sleep(30L);
        return zO;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public final void connectBluetoothDevice(BluetoothDevice bluetoothDevice) {
    }
}
