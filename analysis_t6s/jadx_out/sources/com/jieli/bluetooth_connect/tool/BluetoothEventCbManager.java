package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;
import com.facebook.imagepipeline.producers.C1092p;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BluetoothEventCbManager extends BaseCbManager<IBluetoothEventCallback> implements IBluetoothEventCallback {
    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(IBluetoothEventCallback iBluetoothEventCallback) {
        return super.addListener(iBluetoothEventCallback);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ void callbackEvent(BaseCbManager.CallbackImpl<IBluetoothEventCallback> callbackImpl) {
        super.callbackEvent(callbackImpl);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 6));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onAdapterStatus(boolean z10, boolean z11) {
        callbackEvent(new n(z10, z11, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 7));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i10) {
        callbackEvent(new h(bluetoothDevice, i3, i10, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        callbackEvent(new c(bluetoothDevice, uuid, uuid2, bArr, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10) {
        callbackEvent(new k(bluetoothDevice, uuid, uuid2, z10, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i3, List<BluetoothGattService> list) {
        callbackEvent(new C1092p(bluetoothDevice, i3, list));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
        callbackEvent(new b(bluetoothDevice, uuid, uuid2, bArr, i3, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 4));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onBtDeviceConnectStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 5));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 2));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i10, int i11, int i12) {
        callbackEvent(new l(bluetoothGatt, i3, i10, i11, i12, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onDeviceUuidsDiscovery(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        callbackEvent(new p(bluetoothDevice, parcelUuidArr, 0));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        callbackEvent(new o(bluetoothDevice, bleScanMessage, 0));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onDiscoveryStatus(boolean z10, boolean z11) {
        callbackEvent(new n(z10, z11, 0));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onError(ErrorInfo errorInfo) {
        callbackEvent(new q(errorInfo, 0));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 3));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onHistoryRecordChange(int i3, HistoryRecord historyRecord) {
        callbackEvent(new F8.i(i3, historyRecord));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        callbackEvent(new o(bluetoothDevice, bleScanMessage, 1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onSppDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
        callbackEvent(new m(bluetoothDevice, uuid, bArr, 0));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 8));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        callbackEvent(new a(1, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(IBluetoothEventCallback iBluetoothEventCallback) {
        return super.removeListener(iBluetoothEventCallback);
    }
}
