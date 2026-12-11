package L5;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import com.jmesh.blebase.exception.BleException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends BluetoothGattCallback {
    public abstract void a(N5.b bVar, BleException bleException);

    public abstract void b(int i3, N5.b bVar, BluetoothGatt bluetoothGatt);

    public abstract void c(boolean z10, N5.b bVar, BluetoothGatt bluetoothGatt, int i3);

    public abstract void d();
}
