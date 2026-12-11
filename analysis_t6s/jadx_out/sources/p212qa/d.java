package p212qa;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface d {
    void k(BluetoothDevice bluetoothDevice, byte[] bArr);

    void onError(BluetoothDevice bluetoothDevice, BaseError baseError);
}
