package p045d6;

import Ob.a;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.exceptions.BleCannotSetCharacteristicNotificationException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f30077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothGattCharacteristic f30078b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z10) {
        this.f30077a = bluetoothGatt;
        this.f30078b = bluetoothGattCharacteristic;
        this.c = z10;
    }

    @Override // Ob.a
    public final void run() {
        boolean z10 = this.c;
        BluetoothGatt bluetoothGatt = this.f30077a;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f30078b;
        if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z10)) {
            throw new BleCannotSetCharacteristicNotificationException(bluetoothGattCharacteristic, 1, null);
        }
    }
}
