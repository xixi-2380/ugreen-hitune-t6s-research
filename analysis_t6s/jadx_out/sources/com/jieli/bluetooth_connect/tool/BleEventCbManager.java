package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BleEventCbManager extends BaseCbManager<OnBtBleListener> {
    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBtBleListener onBtBleListener) {
        return super.addListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ void callbackEvent(BaseCbManager.CallbackImpl<OnBtBleListener> callbackImpl) {
        super.callbackEvent(callbackImpl);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    public void onBleBond(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 1));
    }

    public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new d(bluetoothDevice, i3, 0));
    }

    public void onBleDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        callbackEvent(new c(bluetoothDevice, uuid, uuid2, bArr, 0));
    }

    public void onBleMtuChanged(BluetoothDevice bluetoothDevice, int i3, int i10) {
        callbackEvent(new h(bluetoothDevice, i3, i10, 0));
    }

    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10) {
        callbackEvent(new k(bluetoothDevice, uuid, uuid2, z10, 0));
    }

    public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
        callbackEvent(new b(bluetoothDevice, uuid, uuid2, bArr, i3, 0));
    }

    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        callbackEvent(new F8.d(7, bluetoothGatt, bluetoothGattCharacteristic));
    }

    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        callbackEvent(new j(bluetoothGatt, bluetoothGattCharacteristic, i3, 1));
    }

    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        callbackEvent(new j(bluetoothGatt, bluetoothGattCharacteristic, i3, 0));
    }

    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i10) {
        callbackEvent(new i(bluetoothGatt, i3, i10, 0));
    }

    public void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i3, int i10, int i11, int i12) {
        callbackEvent(new l(bluetoothGatt, i3, i10, i11, i12, 0));
    }

    public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        callbackEvent(new f(bluetoothGatt, bluetoothGattDescriptor, i3, 0));
    }

    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        callbackEvent(new f(bluetoothGatt, bluetoothGattDescriptor, i3, 1));
    }

    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i10) {
        callbackEvent(new i(bluetoothGatt, i3, i10, 2));
    }

    public void onPhyRead(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
        callbackEvent(new g(bluetoothGatt, i3, i10, i11, 1));
    }

    public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
        callbackEvent(new g(bluetoothGatt, i3, i10, i11, 0));
    }

    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i3, int i10) {
        callbackEvent(new i(bluetoothGatt, i3, i10, 1));
    }

    public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i3) {
        callbackEvent(new e(bluetoothGatt, i3, 0));
    }

    public void onServiceChanged(BluetoothGatt bluetoothGatt) {
        callbackEvent(new D4.k(bluetoothGatt, 18));
    }

    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
        callbackEvent(new e(bluetoothGatt, i3, 1));
    }

    public void onSwitchBleDevice(BluetoothDevice bluetoothDevice) {
        callbackEvent(new a(0, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBtBleListener onBtBleListener) {
        return super.removeListener(onBtBleListener);
    }
}
